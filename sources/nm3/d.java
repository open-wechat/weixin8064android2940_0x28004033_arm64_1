package nm3;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;
import kotlin.jvm.internal.o;
import nm3.c;
import nm3.d;
import wk5.i0;

/* loaded from: classes10.dex */
public final class d implements a, g {

    /* renamed from: a */
    public final Context f312742a;

    /* renamed from: b */
    public final BluetoothAdapter f312743b;

    /* renamed from: c */
    public j f312744c;

    /* renamed from: d */
    public String f312745d;

    /* renamed from: e */
    public k f312746e;

    /* renamed from: f */
    public long f312747f;

    /* renamed from: g */
    public final c f312748g;

    /* renamed from: h */
    public boolean f312749h;

    /* renamed from: i */
    public boolean f312750i;

    /* renamed from: j */
    public final b f312751j;

    /* renamed from: k */
    public BroadcastReceiver f312752k;

    public d(Context mContext) {
        o.g(mContext, "mContext");
        this.f312742a = mContext;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        o.f(defaultAdapter, "getDefaultAdapter(...)");
        this.f312743b = defaultAdapter;
        this.f312745d = "";
        this.f312748g = new c(this);
        this.f312751j = new b();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        if (this.f312752k == null) {
            BroadcastReceiver broadcastReceiver = new BroadcastReceiver(this) { // from class: com.tencent.mm.plugin.rtos.bluetooth.RtosBCChannel$RtosBCReceiver

                /* renamed from: a, reason: collision with root package name */
                public final WeakReference f149247a;

                {
                    o.g(this, "rtosBCChannel");
                    this.f149247a = new WeakReference(this);
                }

                /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    String action = intent != null ? intent.getAction() : null;
                    d dVar = (d) this.f149247a.get();
                    if (dVar == null || action == null) {
                        return;
                    }
                    int iHashCode = action.hashCode();
                    c cVar = dVar.f312748g;
                    switch (iHashCode) {
                        case -1530327060:
                            if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                                int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", 10);
                                int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.PREVIOUS_STATE", 10);
                                m2.j("MicroMsg.Rtos.RtosBCChannel", "------ACTION_STATE_CHANGED------ from " + intExtra2 + " -> " + intExtra, null);
                                if (intExtra2 == 11 && intExtra == 12) {
                                    cVar.sendMessage(cVar.obtainMessage(7));
                                }
                                if (intExtra2 == 13 && intExtra == 10) {
                                    cVar.sendMessage(cVar.obtainMessage(8));
                                    break;
                                }
                            }
                            break;
                        case -301431627:
                            if (action.equals("android.bluetooth.device.action.ACL_CONNECTED")) {
                                BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                                o.d(bluetoothDevice);
                                String address = bluetoothDevice.getAddress();
                                m2.j("MicroMsg.Rtos.RtosBCChannel", "------ACTION_ACL_CONNECTED------ device name = " + bluetoothDevice.getName() + ", device Mac = " + address, null);
                                if (i0.n(dVar.f312745d, address, true) && !dVar.f312750i && !dVar.f312749h && dVar.g()) {
                                    dVar.f312751j.a();
                                    dVar.d();
                                    break;
                                }
                            }
                            break;
                        case 1821585647:
                            if (action.equals("android.bluetooth.device.action.ACL_DISCONNECTED")) {
                                BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                                o.d(bluetoothDevice2);
                                m2.j("MicroMsg.Rtos.RtosBCChannel", "------ACTION_ACL_DISCONNECTED------ device name = " + bluetoothDevice2.getName() + ", device Mac = " + bluetoothDevice2.getAddress(), null);
                                break;
                            }
                            break;
                        case 2116862345:
                            if (action.equals("android.bluetooth.device.action.BOND_STATE_CHANGED")) {
                                BluetoothDevice bluetoothDevice3 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                                o.d(bluetoothDevice3);
                                String address2 = bluetoothDevice3.getAddress();
                                int intExtra3 = intent.getIntExtra("android.bluetooth.device.extra.PREVIOUS_BOND_STATE", 10);
                                int intExtra4 = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", 10);
                                m2.j("MicroMsg.Rtos.RtosBCChannel", "------ACTION_BOND_STATE_CHANGED------ device name = " + bluetoothDevice3.getName() + ", device Mac = " + address2 + ", from " + intExtra3 + " -> " + intExtra4, null);
                                if (i0.n(dVar.f312745d, address2, true) && intExtra3 == 12 && intExtra4 == 10 && cVar != null) {
                                    cVar.sendMessage(cVar != null ? cVar.obtainMessage(3) : null);
                                    break;
                                }
                            }
                            break;
                    }
                }
            };
            this.f312752k = broadcastReceiver;
            mContext.registerReceiver(broadcastReceiver, intentFilter);
        }
    }

    public boolean a(String mac) {
        o.g(mac, "mac");
        m2.j("MicroMsg.Rtos.RtosBCChannel", "checkDeviceBonded ".concat(mac), null);
        if (mac.length() == 0) {
            m2.j("MicroMsg.Rtos.RtosBCChannel", "checkDeviceBonded mac is empty", null);
            return false;
        }
        if (Build.VERSION.SDK_INT < 31 || u3.j.a(this.f312742a, "android.permission.BLUETOOTH_CONNECT") == 0) {
            Set<BluetoothDevice> bondedDevices = this.f312743b.getBondedDevices();
            if (bondedDevices != null) {
                for (BluetoothDevice bluetoothDevice : bondedDevices) {
                    o.d(bluetoothDevice);
                    if (i0.n(bluetoothDevice.getAddress(), mac, true)) {
                        m2.j("MicroMsg.Rtos.RtosBCChannel", "device " + mac + " was bonded!", null);
                        return true;
                    }
                }
            } else {
                m2.s("MicroMsg.Rtos.RtosBCChannel", "bondedDevices is null", null);
            }
        }
        m2.s("MicroMsg.Rtos.RtosBCChannel", "no bondedDevices", null);
        return false;
    }

    public void b() {
        m2.j("MicroMsg.Rtos.RtosBCChannel", "clear", null);
        this.f312745d = "";
        this.f312746e = null;
        c cVar = this.f312748g;
        cVar.removeMessages(1);
        cVar.removeMessages(2);
        this.f312751j.a();
    }

    public String c(String str) {
        Set<BluetoothDevice> bondedDevices;
        m2.j("MicroMsg.Rtos.RtosBCChannel", "convertMac " + str, null);
        if (str == null) {
            return "";
        }
        if (str.length() == 0) {
            m2.j("MicroMsg.Rtos.RtosBCChannel", "sha256 is empty", null);
            return "";
        }
        Pattern patternCompile = Pattern.compile("(?i)(([a-f0-9]{2}:){5})[a-f0-9]{2}");
        o.f(patternCompile, "compile(...)");
        if (patternCompile.matcher(str).find()) {
            m2.j("MicroMsg.Rtos.RtosBCChannel", str + " ---> " + str, null);
            return str;
        }
        if ((Build.VERSION.SDK_INT >= 31 && u3.j.a(this.f312742a, "android.permission.BLUETOOTH_CONNECT") != 0) || (bondedDevices = this.f312743b.getBondedDevices()) == null) {
            return str;
        }
        for (BluetoothDevice bluetoothDevice : bondedDevices) {
            String address = bluetoothDevice.getAddress();
            o.f(address, "getAddress(...)");
            Locale locale = Locale.getDefault();
            o.f(locale, "getDefault(...)");
            String upperCase = address.toUpperCase(locale);
            o.f(upperCase, "toUpperCase(...)");
            int length = str.length();
            l lVar = m.f312774a;
            if (length == 32) {
                String strSubstring = lVar.a(upperCase).substring(32);
                o.f(strSubstring, "substring(...)");
                if (i0.n(strSubstring, str, true)) {
                    m2.j("MicroMsg.Rtos.RtosBCChannel", str + " ---> " + bluetoothDevice.getAddress(), null);
                    String address2 = bluetoothDevice.getAddress();
                    o.f(address2, "getAddress(...)");
                    return address2;
                }
            } else {
                String address3 = bluetoothDevice.getAddress();
                o.f(address3, "getAddress(...)");
                Locale locale2 = Locale.getDefault();
                o.f(locale2, "getDefault(...)");
                String upperCase2 = address3.toUpperCase(locale2);
                o.f(upperCase2, "toUpperCase(...)");
                if (i0.n(lVar.a(upperCase2), str, true)) {
                    m2.j("MicroMsg.Rtos.RtosBCChannel", str + " ---> " + bluetoothDevice.getAddress(), null);
                    String address4 = bluetoothDevice.getAddress();
                    o.f(address4, "getAddress(...)");
                    return address4;
                }
            }
        }
        return str;
    }

    public void d() {
        if (this.f312745d.length() == 0) {
            m2.s("MicroMsg.Rtos.RtosBCChannel", "device mac is empty", null);
            return;
        }
        if (this.f312749h || this.f312750i) {
            m2.s("MicroMsg.Rtos.RtosBCChannel", "Remoto device is aready connect or connecting, just leave", null);
            return;
        }
        m2.j("MicroMsg.Rtos.RtosBCChannel", "begin establish socket", null);
        this.f312750i = true;
        c cVar = this.f312748g;
        cVar.removeMessages(1);
        cVar.removeMessages(2);
        if (Build.VERSION.SDK_INT < 31 || u3.j.a(this.f312742a, "android.permission.BLUETOOTH_SCAN") == 0) {
            this.f312743b.cancelDiscovery();
        }
        if (this.f312745d.length() > 0) {
            BluetoothDevice remoteDevice = BluetoothAdapter.getDefaultAdapter().getRemoteDevice(this.f312745d);
            o.f(remoteDevice, "getRemoteDevice(...)");
            j jVar = this.f312744c;
            if (jVar != null) {
                f fVar = jVar.f312771b;
                if (fVar != null) {
                    fVar.a();
                }
                jVar.f312771b = null;
                f fVar2 = new f(jVar, remoteDevice);
                jVar.f312771b = fVar2;
                m2.j("MicroMsg.Rtos.RtosBluetoothThreads", "------connect------", null);
                q3 q3Var = fVar2.f312757d;
                if (!q3Var.sendMessage(q3Var.obtainMessage(0))) {
                    m2.e("MicroMsg.Rtos.RtosBluetoothThreads", "sendMessage = %d failed!!!", 0);
                    ((d) fVar2.f312754a.f312770a).i();
                }
            }
            b bVar = this.f312751j;
            if (bVar.f312740c > 0) {
                cVar.sendMessageDelayed(cVar.obtainMessage(1), bVar.f312740c);
            }
        }
    }

    public String e() {
        Set<BluetoothDevice> bondedDevices;
        if (this.f312745d.length() == 0) {
            m2.j("MicroMsg.Rtos.RtosBCChannel", "getDeviceName mac is empty", null);
            return "";
        }
        if ((Build.VERSION.SDK_INT < 31 || u3.j.a(this.f312742a, "android.permission.BLUETOOTH_CONNECT") == 0) && (bondedDevices = this.f312743b.getBondedDevices()) != null) {
            Iterator<BluetoothDevice> it = bondedDevices.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                BluetoothDevice next = it.next();
                if (i0.n(next.getAddress(), this.f312745d, true)) {
                    if (next.getName() != null) {
                        m2.j("MicroMsg.Rtos.RtosBCChannel", "device " + this.f312745d + " name is " + next.getName(), null);
                        String name = next.getName();
                        o.f(name, "getName(...)");
                        return name;
                    }
                }
            }
        }
        return "";
    }

    public boolean f(String mac) {
        o.g(mac, "mac");
        if (this.f312745d.length() > 0) {
            m2.s("MicroMsg.Rtos.RtosBCChannel", "try init mac but not null", null);
            return true;
        }
        String upperCase = mac.toUpperCase(Locale.ROOT);
        o.f(upperCase, "toUpperCase(...)");
        this.f312745d = upperCase;
        m2.j("MicroMsg.Rtos.RtosBCChannel", "BC channel init with mac " + this.f312745d, null);
        this.f312751j.a();
        this.f312744c = new j(this.f312745d, this);
        this.f312747f = ew1.i.h(this.f312745d);
        m2.j("MicroMsg.Rtos.RtosBCChannel", "channel is " + this.f312747f, null);
        return this.f312747f != 0;
    }

    public boolean g() {
        return a(this.f312745d);
    }

    public void h() {
        m2.j("MicroMsg.Rtos.RtosBCChannel", "onConnecting", null);
        this.f312750i = true;
        this.f312749h = false;
    }

    public void i() {
        m2.j("MicroMsg.Rtos.RtosBCChannel", "onDisconnected", null);
        boolean z16 = false;
        this.f312750i = false;
        this.f312749h = false;
        c cVar = this.f312748g;
        cVar.sendMessage(cVar.obtainMessage(6));
        if (!g() || cVar.hasMessages(2)) {
            return;
        }
        Message messageObtainMessage = cVar.obtainMessage(2);
        b bVar = this.f312751j;
        long j16 = bVar.f312738a + bVar.f312739b;
        bVar.f312738a = j16;
        long j17 = 30000;
        if (11000 <= j16 && j16 < 30000) {
            z16 = true;
        }
        if (z16) {
            bVar.f312739b = 3000L;
            bVar.f312740c = 8000L;
        }
        if (j16 >= 30000) {
            m2.j("MicroMsg.Rtos.RtosBCChannel", "enter long delay reconnect strategy", null);
            bVar.f312738a = 30000L;
            bVar.f312739b = 0L;
        } else {
            m2.j("MicroMsg.Rtos.RtosBCChannel", "reconnect delay " + bVar.f312738a, null);
            j17 = bVar.f312738a;
        }
        cVar.sendMessageDelayed(messageObtainMessage, j17);
    }

    public void j(String str) {
        m2.j("MicroMsg.Rtos.RtosBCChannel", "channel onError, " + str, null);
    }

    public void k(boolean z16, int i16) {
        m2.j("MicroMsg.Rtos.RtosBCChannel", "--------send, data size = " + i16 + ", result = " + z16, null);
    }
}

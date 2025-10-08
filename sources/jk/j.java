package jk;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothClass;
import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import android.content.res.Resources;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.service.v4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Set;
import jt.r0;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class j extends a {

    /* renamed from: c, reason: collision with root package name */
    public boolean f280465c;

    /* renamed from: d, reason: collision with root package name */
    public o f280466d;

    /* renamed from: e, reason: collision with root package name */
    public BluetoothDevice f280467e;

    @Override // jk.p
    public boolean a() {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        boolean zIsWiredHeadsetOn = audioManager.isWiredHeadsetOn();
        if (zIsWiredHeadsetOn || !eo.h.c(23)) {
            return zIsWiredHeadsetOn;
        }
        if (eo.h.c(23)) {
            AudioDeviceInfo[] devices = audioManager.getDevices(2);
            kotlin.jvm.internal.o.d(devices);
            for (AudioDeviceInfo audioDeviceInfo : devices) {
                m2.j("MicroMsg.ClassicalAudioProfile", "isWireHeadsetPluggedNew, deviceInfo type: %s", Integer.valueOf(audioDeviceInfo.getType()));
                if (audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3 || audioDeviceInfo.getType() == 11) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // jk.a, jk.p
    public void b() {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        ((AudioManager) systemService).setSpeakerphoneOn(false);
    }

    @Override // jk.p
    public Object c(Continuation continuation) {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        if (this.f280465c) {
            this.f280465c = false;
            if (eo.h.a(31)) {
                audioManager.setBluetoothScoOn(false);
            }
            ie0.a.c(audioManager, "com/tencent/mm/audio/manager/ClassicalAudioProfile", "routeToSpeaker", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/media/AudioManager_EXEC_", "stopBluetoothSco", "()V");
            audioManager.stopBluetoothSco();
            ie0.a.f(audioManager, "com/tencent/mm/audio/manager/ClassicalAudioProfile", "routeToSpeaker", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/media/AudioManager_EXEC_", "stopBluetoothSco", "()V");
        }
        audioManager.setSpeakerphoneOn(true);
        m2.j("MicroMsg.ClassicalAudioProfile", "routeToSpeaker succ", null);
        return new r0(1, null, 1, 2, null);
    }

    @Override // jk.p
    public void d(o listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f280466d = listener;
    }

    @Override // jk.p
    public Object e(Continuation continuation) {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        audioManager.setSpeakerphoneOn(false);
        if (this.f280465c) {
            this.f280465c = false;
            if (eo.h.a(31)) {
                audioManager.setBluetoothScoOn(false);
            }
            ie0.a.c(audioManager, "com/tencent/mm/audio/manager/ClassicalAudioProfile", "routeToEarPiece", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/media/AudioManager_EXEC_", "stopBluetoothSco", "()V");
            audioManager.stopBluetoothSco();
            ie0.a.f(audioManager, "com/tencent/mm/audio/manager/ClassicalAudioProfile", "routeToEarPiece", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/media/AudioManager_EXEC_", "stopBluetoothSco", "()V");
        }
        m2.j("MicroMsg.ClassicalAudioProfile", "routeToEarPiece succ", null);
        return new r0(2, null, 1, 2, null);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // jk.p
    public void f(Intent intent) throws Resources.NotFoundException {
        String str;
        kotlin.jvm.internal.o.g(intent, "intent");
        String action = intent.getAction();
        if (action != null) {
            switch (action.hashCode()) {
                case -1676458352:
                    if (action.equals("android.intent.action.HEADSET_PLUG")) {
                        try {
                            int intExtra = intent.getIntExtra("state", -1);
                            try {
                                String stringExtra = intent.getStringExtra(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                                try {
                                    m2.j("MicroMsg.ClassicalAudioProfile", "currentState " + intExtra + " and " + stringExtra + " and " + intent.getIntExtra("microphone", -1), null);
                                    if (intExtra != 0) {
                                        if (stringExtra == null) {
                                            String string = a3.f181960a.getResources().getString(R.string.a6o);
                                            kotlin.jvm.internal.o.f(string, "getString(...)");
                                            str = string;
                                        } else {
                                            str = stringExtra;
                                        }
                                        this.f280432a = new r0(3, str, 0, 4, null);
                                        o oVar = this.f280466d;
                                        if (oVar != null) {
                                            if (stringExtra == null) {
                                                stringExtra = a3.f181960a.getResources().getString(R.string.a6o);
                                                kotlin.jvm.internal.o.f(stringExtra, "getString(...)");
                                            }
                                            ((g) oVar).Sa(3, stringExtra);
                                            break;
                                        }
                                    } else {
                                        this.f280432a = null;
                                        String str2 = stringExtra != null ? stringExtra : "";
                                        o oVar2 = this.f280466d;
                                        if (oVar2 != null) {
                                            ((g) oVar2).Ta(3, str2);
                                            break;
                                        }
                                    }
                                } catch (Exception e16) {
                                    boolean z16 = x8.f182599a;
                                    m2.e("MicroMsg.ClassicalAudioProfile", "%s", c4.c(e16));
                                    return;
                                }
                            } catch (Exception e17) {
                                boolean z17 = x8.f182599a;
                                m2.e("MicroMsg.ClassicalAudioProfile", "%s", c4.c(e17));
                                return;
                            }
                        } catch (Exception e18) {
                            boolean z18 = x8.f182599a;
                            m2.e("MicroMsg.ClassicalAudioProfile", "%s", c4.c(e18));
                            return;
                        }
                    }
                    break;
                case -1530327060:
                    if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                        try {
                            int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1);
                            try {
                                int intExtra3 = intent.getIntExtra("android.bluetooth.adapter.extra.PREVIOUS_STATE", -1);
                                if (intExtra2 == 10) {
                                    m2.j("MicroMsg.ClassicalAudioProfile", "response  ACTION_STATE_CHANGED off", null);
                                    this.f280467e = null;
                                    this.f280465c = false;
                                    o oVar3 = this.f280466d;
                                    if (oVar3 != null) {
                                        ((g) oVar3).Ta(4, null);
                                    }
                                }
                                m2.j("MicroMsg.ClassicalAudioProfile", "ACTION_STATE_CHANGED  prev state = " + intExtra3 + " and now state = " + intExtra2, null);
                                break;
                            } catch (Exception e19) {
                                boolean z19 = x8.f182599a;
                                m2.e("MicroMsg.ClassicalAudioProfile", "%s", c4.c(e19));
                                return;
                            }
                        } catch (Exception e26) {
                            boolean z26 = x8.f182599a;
                            m2.e("MicroMsg.ClassicalAudioProfile", "%s", c4.c(e26));
                            return;
                        }
                    }
                    break;
                case -1435586571:
                    if (action.equals("android.bluetooth.headset.profile.action.AUDIO_STATE_CHANGED")) {
                        try {
                            int intExtra4 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                            try {
                                int intExtra5 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -1);
                                try {
                                    BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                                    if (n(bluetoothDevice) && !m()) {
                                        m2.j("MicroMsg.ClassicalAudioProfile", bluetoothDevice + " is normal watch ,must be led recycle calling switch to bt", null);
                                        break;
                                    } else {
                                        if (intExtra4 == 12) {
                                            m2.j("MicroMsg.ClassicalAudioProfile", "response " + bluetoothDevice + " AUDIO_STATE_CHANGED connect", null);
                                            this.f280467e = bluetoothDevice;
                                            String name = bluetoothDevice != null ? bluetoothDevice.getName() : null;
                                            if (name == null) {
                                                name = a3.f181960a.getResources().getString(R.string.a6m);
                                                kotlin.jvm.internal.o.f(name, "getString(...)");
                                            }
                                            r0 r0Var = new r0(4, name, 0, 4, null);
                                            String address = bluetoothDevice != null ? bluetoothDevice.getAddress() : null;
                                            if (address == null) {
                                                address = "";
                                            }
                                            r0Var.f284107d = address;
                                            this.f280433b = r0Var;
                                            o oVar4 = this.f280466d;
                                            if (oVar4 != null) {
                                                ((g) oVar4).Ra(4, bluetoothDevice != null ? bluetoothDevice.getName() : null, bluetoothDevice != null ? bluetoothDevice.getAddress() : null);
                                            }
                                            o oVar5 = this.f280466d;
                                            if (oVar5 != null) {
                                                String name2 = bluetoothDevice != null ? bluetoothDevice.getName() : null;
                                                ((g) oVar5).Pa(4, name2 != null ? name2 : "");
                                            }
                                        } else if (intExtra4 == 10 && kotlin.jvm.internal.o.b(this.f280467e, bluetoothDevice)) {
                                            m2.j("MicroMsg.ClassicalAudioProfile", "response " + bluetoothDevice + " AUDIO_STATE_CHANGED disconnect", null);
                                            this.f280467e = null;
                                            if (this.f280465c) {
                                                String name3 = bluetoothDevice != null ? bluetoothDevice.getName() : null;
                                                o oVar6 = this.f280466d;
                                                if (oVar6 != null) {
                                                    ((g) oVar6).Ta(4, name3);
                                                }
                                                this.f280465c = false;
                                            }
                                        }
                                        m2.j("MicroMsg.ClassicalAudioProfile", "AUDIO_STATE_CHANGED prev state = " + intExtra5 + " and now state = " + intExtra4 + " and device=" + bluetoothDevice, null);
                                        break;
                                    }
                                } catch (Exception e27) {
                                    boolean z27 = x8.f182599a;
                                    m2.e("MicroMsg.ClassicalAudioProfile", "%s", c4.c(e27));
                                    return;
                                }
                            } catch (Exception e28) {
                                boolean z28 = x8.f182599a;
                                m2.e("MicroMsg.ClassicalAudioProfile", "%s", c4.c(e28));
                                return;
                            }
                        } catch (Exception e29) {
                            boolean z29 = x8.f182599a;
                            m2.e("MicroMsg.ClassicalAudioProfile", "%s", c4.c(e29));
                            return;
                        }
                    }
                    break;
                case 17117692:
                    if (action.equals("android.bluetooth.headset.profile.action.ACTIVE_DEVICE_CHANGED")) {
                        try {
                            BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                            if (bluetoothDevice2 != null) {
                                m2.j("MicroMsg.ClassicalAudioProfile", bluetoothDevice2 + " ACTIVE_DEVICE_CHANGED", null);
                                if (n(bluetoothDevice2) && !m()) {
                                    m2.j("MicroMsg.ClassicalAudioProfile", bluetoothDevice2 + " is normal watch ,must be led recycle calling switch to bt", null);
                                    break;
                                } else {
                                    this.f280467e = bluetoothDevice2;
                                    String name4 = bluetoothDevice2.getName();
                                    if (name4 == null) {
                                        name4 = a3.f181960a.getResources().getString(R.string.a6m);
                                        kotlin.jvm.internal.o.f(name4, "getString(...)");
                                    }
                                    r0 r0Var2 = new r0(4, name4, 0, 4, null);
                                    String address2 = bluetoothDevice2.getAddress();
                                    kotlin.jvm.internal.o.f(address2, "getAddress(...)");
                                    r0Var2.f284107d = address2;
                                    this.f280433b = r0Var2;
                                    o oVar7 = this.f280466d;
                                    if (oVar7 != null) {
                                        String name5 = bluetoothDevice2.getName();
                                        if (name5 == null) {
                                            name5 = a3.f181960a.getResources().getString(R.string.a6m);
                                            kotlin.jvm.internal.o.f(name5, "getString(...)");
                                        }
                                        ((g) oVar7).Sa(4, name5);
                                        break;
                                    }
                                }
                            }
                        } catch (Exception e36) {
                            boolean z36 = x8.f182599a;
                            m2.e("MicroMsg.ClassicalAudioProfile", "%s", c4.c(e36));
                            return;
                        }
                    }
                    break;
                case 545516589:
                    if (action.equals("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED")) {
                        try {
                            int intExtra6 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                            try {
                                int intExtra7 = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", -1);
                                try {
                                    BluetoothDevice bluetoothDevice3 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                                    if (n(bluetoothDevice3) && !m()) {
                                        m2.j("MicroMsg.ClassicalAudioProfile", bluetoothDevice3 + " is normal watch ,must be led recycle calling switch to bt", null);
                                        break;
                                    } else {
                                        if (intExtra6 == 0 && kotlin.jvm.internal.o.b(this.f280467e, bluetoothDevice3)) {
                                            m2.j("MicroMsg.ClassicalAudioProfile", "response " + bluetoothDevice3 + " ACTION_CONNECTION_STATE_CHANGED disconnect", null);
                                            this.f280467e = null;
                                            if (this.f280465c) {
                                                this.f280465c = false;
                                                String name6 = bluetoothDevice3 != null ? bluetoothDevice3.getName() : null;
                                                o oVar8 = this.f280466d;
                                                if (oVar8 != null) {
                                                    ((g) oVar8).Ta(4, name6);
                                                }
                                            }
                                        } else if (intExtra6 == 2) {
                                            m2.j("MicroMsg.ClassicalAudioProfile", "response " + bluetoothDevice3 + " ACTION_CONNECTION_STATE_CHANGED", null);
                                            this.f280467e = bluetoothDevice3;
                                            String name7 = bluetoothDevice3 != null ? bluetoothDevice3.getName() : null;
                                            if (name7 == null) {
                                                name7 = a3.f181960a.getResources().getString(R.string.a6m);
                                                kotlin.jvm.internal.o.f(name7, "getString(...)");
                                            }
                                            r0 r0Var3 = new r0(4, name7, 0, 4, null);
                                            String address3 = bluetoothDevice3 != null ? bluetoothDevice3.getAddress() : null;
                                            if (address3 == null) {
                                                address3 = "";
                                            }
                                            r0Var3.f284107d = address3;
                                            this.f280433b = r0Var3;
                                            o oVar9 = this.f280466d;
                                            if (oVar9 != null) {
                                                String name8 = bluetoothDevice3 != null ? bluetoothDevice3.getName() : null;
                                                ((g) oVar9).Sa(4, name8 != null ? name8 : "");
                                            }
                                        }
                                        m2.j("MicroMsg.ClassicalAudioProfile", "ACTION_CONNECTION_STATE_CHANGED " + bluetoothDevice3 + " prev state = " + intExtra7 + " and now state = " + intExtra6, null);
                                        break;
                                    }
                                } catch (Exception e37) {
                                    boolean z37 = x8.f182599a;
                                    m2.e("MicroMsg.ClassicalAudioProfile", "%s", c4.c(e37));
                                    return;
                                }
                            } catch (Exception e38) {
                                boolean z38 = x8.f182599a;
                                m2.e("MicroMsg.ClassicalAudioProfile", "%s", c4.c(e38));
                                return;
                            }
                        } catch (Exception e39) {
                            boolean z39 = x8.f182599a;
                            m2.e("MicroMsg.ClassicalAudioProfile", "%s", c4.c(e39));
                            return;
                        }
                    }
                    break;
                case 1821585647:
                    if (action.equals("android.bluetooth.device.action.ACL_DISCONNECTED")) {
                        try {
                            BluetoothDevice bluetoothDevice4 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                            m2.j("MicroMsg.ClassicalAudioProfile", "ACTION_ACL_DISCONNECTED acl " + bluetoothDevice4, null);
                            if (kotlin.jvm.internal.o.b(bluetoothDevice4, this.f280467e)) {
                                this.f280467e = null;
                                if (this.f280465c) {
                                    String name9 = bluetoothDevice4 != null ? bluetoothDevice4.getName() : null;
                                    o oVar10 = this.f280466d;
                                    if (oVar10 != null) {
                                        ((g) oVar10).Ta(4, name9);
                                    }
                                    this.f280465c = false;
                                }
                                m2.j("MicroMsg.ClassicalAudioProfile", "response ACTION_ACL_DISCONNECTED acl " + bluetoothDevice4, null);
                                break;
                            }
                        } catch (Exception e46) {
                            boolean z46 = x8.f182599a;
                            m2.e("MicroMsg.ClassicalAudioProfile", "%s", c4.c(e46));
                        }
                    }
                    break;
            }
        }
    }

    @Override // jk.p
    public Object g(Continuation continuation) {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        ie0.a.c(audioManager, "com/tencent/mm/audio/manager/ClassicalAudioProfile", "routeToBluetooth", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/media/AudioManager_EXEC_", "startBluetoothSco", "()V");
        audioManager.startBluetoothSco();
        ie0.a.f(audioManager, "com/tencent/mm/audio/manager/ClassicalAudioProfile", "routeToBluetooth", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/media/AudioManager_EXEC_", "startBluetoothSco", "()V");
        if (eo.h.a(31)) {
            audioManager.setBluetoothScoOn(true);
        }
        this.f280465c = true;
        m2.j("MicroMsg.ClassicalAudioProfile", "routeToBluetooth succ", null);
        BluetoothDevice bluetoothDevice = this.f280467e;
        r0 r0Var = new r0(4, bluetoothDevice != null ? bluetoothDevice.getName() : null, 1);
        BluetoothDevice bluetoothDevice2 = this.f280467e;
        String address = bluetoothDevice2 != null ? bluetoothDevice2.getAddress() : null;
        if (address == null) {
            address = "";
        }
        r0Var.f284107d = address;
        return r0Var;
    }

    @Override // jk.p
    public void h(int i16, String str) {
    }

    @Override // jk.p
    public Object i(Continuation continuation) {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        if (this.f280465c) {
            this.f280465c = false;
            if (eo.h.a(31)) {
                audioManager.setBluetoothScoOn(false);
            }
            ie0.a.c(audioManager, "com/tencent/mm/audio/manager/ClassicalAudioProfile", "routeToHeadset", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/media/AudioManager_EXEC_", "stopBluetoothSco", "()V");
            audioManager.stopBluetoothSco();
            ie0.a.f(audioManager, "com/tencent/mm/audio/manager/ClassicalAudioProfile", "routeToHeadset", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "android/media/AudioManager_EXEC_", "stopBluetoothSco", "()V");
        }
        audioManager.setSpeakerphoneOn(false);
        m2.j("MicroMsg.ClassicalAudioProfile", "routeToHeadset succ", null);
        r0 r0Var = this.f280432a;
        return new r0(3, r0Var != null ? r0Var.f284105b : null, 1);
    }

    @Override // jk.p
    public boolean j() {
        Object systemService = a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        return cf1.g.a((AudioManager) systemService);
    }

    @Override // jk.p
    public boolean k() {
        try {
            Object systemService = a3.f181960a.getSystemService("audio");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            if (!((AudioManager) systemService).isBluetoothScoAvailableOffCall() && !m()) {
                m2.j("MicroMsg.ClassicalAudioProfile", "isBluetoothScoAvailableOffCall false", null);
                return false;
            }
            BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
            if (l() && defaultAdapter != null && defaultAdapter.isEnabled()) {
                if (defaultAdapter.getBondedDevices() != null && !defaultAdapter.getBondedDevices().isEmpty()) {
                    Set<BluetoothDevice> bondedDevices = defaultAdapter.getBondedDevices();
                    kotlin.jvm.internal.o.f(bondedDevices, "getBondedDevices(...)");
                    for (BluetoothDevice bluetoothDevice : bondedDevices) {
                        if (bluetoothDevice.getBondState() == 12 && !n(bluetoothDevice)) {
                            m2.j("MicroMsg.ClassicalAudioProfile", "current bluetooth adapter can working", null);
                            return true;
                        }
                    }
                    m2.j("MicroMsg.ClassicalAudioProfile", "current bluetooth can not use", null);
                }
                return false;
            }
            m2.j("MicroMsg.ClassicalAudioProfile", "bluetooth state " + l() + " and " + defaultAdapter + " and " + defaultAdapter.isEnabled(), null);
            return false;
        } catch (Exception e16) {
            m2.n("MicroMsg.ClassicalAudioProfile", e16, null, new Object[0]);
            return false;
        }
    }

    public final boolean l() {
        try {
            int profileConnectionState = BluetoothAdapter.getDefaultAdapter().getProfileConnectionState(1);
            m2.j("MicroMsg.ClassicalAudioProfile", "isConnectHeadset getProfileConnectionState: %s", Integer.valueOf(profileConnectionState));
            return profileConnectionState == 2;
        } catch (Exception unused) {
            m2.e("MicroMsg.ClassicalAudioProfile", "exception in isConnectDevice()", null);
            return false;
        }
    }

    public final boolean m() {
        return ((ArrayList) ((com.tencent.mm.modelsimple.t) ((v4) n0.c(v4.class))).aa()).contains(13);
    }

    public final boolean n(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        BluetoothClass bluetoothClass = bluetoothDevice.getBluetoothClass();
        return (bluetoothClass != null ? bluetoothClass.getDeviceClass() : 7936) == 1796;
    }

    @Override // jk.p
    public void release() {
        if (this.f280465c) {
            Object systemService = a3.f181960a.getSystemService("audio");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
            AudioManager audioManager = (AudioManager) systemService;
            if (eo.h.a(31)) {
                audioManager.setBluetoothScoOn(false);
            }
            ie0.a.c(audioManager, "com/tencent/mm/audio/manager/ClassicalAudioProfile", "release", "()V", "android/media/AudioManager_EXEC_", "stopBluetoothSco", "()V");
            audioManager.stopBluetoothSco();
            ie0.a.f(audioManager, "com/tencent/mm/audio/manager/ClassicalAudioProfile", "release", "()V", "android/media/AudioManager_EXEC_", "stopBluetoothSco", "()V");
            this.f280465c = false;
        }
    }
}

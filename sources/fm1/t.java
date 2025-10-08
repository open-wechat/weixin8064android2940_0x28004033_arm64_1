package fm1;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.os.Build;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes10.dex */
public class t {

    /* renamed from: b, reason: collision with root package name */
    public BluetoothAdapter f231741b;

    /* renamed from: e, reason: collision with root package name */
    public BroadcastReceiver f231744e;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f231748i;

    /* renamed from: a, reason: collision with root package name */
    public volatile boolean f231740a = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f231742c = false;

    /* renamed from: d, reason: collision with root package name */
    public final Map f231743d = new ConcurrentHashMap();

    /* renamed from: f, reason: collision with root package name */
    public final long f231745f = 3000;

    /* renamed from: g, reason: collision with root package name */
    public final Runnable f231746g = new u(this);

    /* renamed from: h, reason: collision with root package name */
    public final BluetoothAdapter.LeScanCallback f231747h = new w(this);

    public t(p pVar, q qVar) {
        this.f231748i = pVar;
    }

    public x a() {
        x xVar = new x("", -100, "", null);
        Map map = this.f231743d;
        if (((ConcurrentHashMap) map).size() <= 0) {
            return xVar;
        }
        for (x xVar2 : ((ConcurrentHashMap) map).values()) {
            if (xVar.f231759b < xVar2.f231759b) {
                xVar = xVar2;
            }
        }
        return xVar;
    }

    public void b() {
        int i16 = Build.VERSION.SDK_INT;
        if (this.f231740a) {
            m2.j("MicroMsg.CardLbsOrBluetooth", "already start", null);
            return;
        }
        ((ConcurrentHashMap) this.f231743d).clear();
        BluetoothManager bluetoothManager = (BluetoothManager) a3.f181960a.getSystemService("bluetooth");
        if (bluetoothManager == null) {
            this.f231742c = false;
            m2.e("MicroMsg.CardLbsOrBluetooth", "bluetoothManager is null", null);
            return;
        }
        this.f231742c = true;
        BluetoothAdapter adapter = bluetoothManager.getAdapter();
        this.f231741b = adapter;
        if (adapter == null || !adapter.isEnabled()) {
            this.f231742c = false;
            m2.e("MicroMsg.CardLbsOrBluetooth", "bluetoothAdapter is null or bluetoothAdapter is disable", null);
            return;
        }
        p pVar = this.f231748i;
        final t$$a t__a = new t$$a(this);
        pVar.getClass();
        if (i16 < 31) {
            t__a.a(true);
            return;
        }
        if (((h70.j) bv4.n0.c(h70.j.class)) == null) {
            t__a.a(false);
            return;
        }
        MMActivity mMActivity = pVar.f231715d;
        if (mMActivity == null) {
            t__a.a(false);
            return;
        }
        final String[] strArr = {"android.permission.BLUETOOTH_CONNECT", "android.permission.BLUETOOTH_SCAN"};
        if (pp4.u.h(mMActivity, strArr)) {
            t__a.a(true);
        } else {
            pp4.u.j(mMActivity, 144, new pp4.b0() { // from class: fm1.p$$a
                @Override // pp4.b0
                public final void onRequestPermissionsResult(int i17, String[] strArr2, int[] iArr) {
                    m2.j("MicroMsg.CardLbsOrBluetooth", "onRequestPermissionsResult, requestCode: %d, requestPermissions: %s, grantResults: %s", Integer.valueOf(i17), Arrays.toString(strArr2), Arrays.toString(iArr));
                    if (144 != i17) {
                        return;
                    }
                    y yVar = t__a;
                    if (strArr2 == null) {
                        ((t$$a) yVar).a(false);
                        return;
                    }
                    List listAsList = Arrays.asList(strArr2);
                    for (String str : strArr) {
                        int iIndexOf = listAsList.indexOf(str);
                        if (-1 == iIndexOf || iArr[iIndexOf] != 0) {
                            ((t$$a) yVar).a(false);
                            return;
                        }
                    }
                    ((t$$a) yVar).a(true);
                }
            }, strArr, "", "");
        }
    }

    public void c() {
        if (!this.f231740a) {
            m2.j("MicroMsg.CardLbsOrBluetooth", "not start", null);
            return;
        }
        BluetoothAdapter bluetoothAdapter = this.f231741b;
        if (bluetoothAdapter == null || !bluetoothAdapter.isEnabled()) {
            this.f231742c = false;
            m2.e("MicroMsg.CardLbsOrBluetooth", "bluetoothAdapter is null or bluetoothAdapter is disable", null);
        } else {
            this.f231742c = true;
            this.f231741b.stopLeScan(this.f231747h);
            m2.j("MicroMsg.CardLbsOrBluetooth", "stopLeScan", null);
            this.f231740a = false;
        }
    }
}

package aj1;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes10.dex */
public class a0 {

    /* renamed from: a, reason: collision with root package name */
    public final n f3854a;

    /* renamed from: b, reason: collision with root package name */
    public final z f3855b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f3856c;

    /* renamed from: e, reason: collision with root package name */
    public final q3 f3858e;

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f3859f;

    /* renamed from: d, reason: collision with root package name */
    public final ReentrantLock f3857d = new ReentrantLock();

    /* renamed from: g, reason: collision with root package name */
    public final m f3860g = new u(this);

    /* renamed from: h, reason: collision with root package name */
    public final HashSet f3861h = new HashSet();

    /* renamed from: i, reason: collision with root package name */
    public final HashMap f3862i = new HashMap();

    /* renamed from: j, reason: collision with root package name */
    public final HashMap f3863j = new HashMap();

    /* renamed from: k, reason: collision with root package name */
    public final f0 f3864k = new w(this);

    public a0(z zVar) {
        this.f3856c = null;
        this.f3858e = null;
        this.f3859f = null;
        Context context = a3.f181960a;
        this.f3856c = context;
        this.f3855b = zVar;
        n nVar = n.f3940i;
        if (nVar == null) {
            nVar = new n(context);
            n.f3940i = nVar;
        }
        this.f3854a = nVar;
        this.f3859f = new x(this);
        this.f3858e = new q3("BluetoothLESimpleManagerThread");
    }

    public final boolean a() {
        return this.f3856c.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
    }
}

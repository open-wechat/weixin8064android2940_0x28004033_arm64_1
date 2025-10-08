package ce0;

import android.app.ActivityManager;
import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class c implements b {

    /* renamed from: a, reason: collision with root package name */
    public final Context f23146a;

    /* renamed from: d, reason: collision with root package name */
    public double f23149d;

    /* renamed from: b, reason: collision with root package name */
    public final List f23147b = new ArrayList(100);

    /* renamed from: c, reason: collision with root package name */
    public int f23148c = 0;

    /* renamed from: e, reason: collision with root package name */
    public double f23150e = 0.0d;

    /* renamed from: f, reason: collision with root package name */
    public double f23151f = 2.147483647E9d;

    /* renamed from: g, reason: collision with root package name */
    public double f23152g = 0.0d;

    /* renamed from: h, reason: collision with root package name */
    public double f23153h = 0.0d;

    public c(Context context) {
        this.f23149d = 0.0d;
        this.f23146a = context;
        ((ActivityManager) context.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getMemoryInfo(new ActivityManager.MemoryInfo());
        this.f23149d = ((r0.totalMem - r0.availMem) / 1024.0d) / 1024.0d;
    }

    public void a() {
        List list = this.f23147b;
        int size = ((ArrayList) list).size();
        this.f23148c = size;
        if (size == 0) {
            m2.s("MicroMsg.MemoryRecord", "hy: check frames 0!", null);
            return;
        }
        Double dValueOf = Double.valueOf(0.0d);
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            Double d16 = (Double) it.next();
            dValueOf = Double.valueOf(dValueOf.doubleValue() + d16.doubleValue());
            this.f23150e = Math.max(this.f23150e, d16.doubleValue());
            this.f23151f = Math.min(this.f23151f, d16.doubleValue());
        }
        Double dValueOf2 = Double.valueOf(dValueOf.doubleValue() / this.f23148c);
        double dDoubleValue = dValueOf2.doubleValue();
        double d17 = this.f23149d;
        this.f23153h = dDoubleValue - d17;
        this.f23150e -= d17;
        this.f23151f -= d17;
        Iterator it5 = ((ArrayList) list).iterator();
        long jPow = 0;
        while (it5.hasNext()) {
            jPow = (long) (jPow + Math.pow(((Double) it5.next()).doubleValue() - dValueOf2.doubleValue(), 2.0d));
        }
        this.f23152g = Math.sqrt(jPow / this.f23148c);
    }
}

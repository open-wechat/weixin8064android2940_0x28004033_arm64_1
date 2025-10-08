package a90;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class k0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1721d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p0 f1722e;

    public k0(p0 p0Var, int i16) {
        this.f1722e = p0Var;
        this.f1721d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            ArrayList arrayListGb = xc3.r.INSTANCE.Gb();
            if (arrayListGb != null && arrayListGb.size() != 0) {
                this.f1722e.T2(1, arrayListGb, this.f1721d);
            }
        } catch (Throwable th6) {
            m2.n("MicroMsg.SecInfoReporterImpl", th6, "[sre] unexpected exception was thrown.", new Object[0]);
        }
    }
}

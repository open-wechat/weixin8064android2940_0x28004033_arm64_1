package wm4;

import java.util.ArrayList;

/* loaded from: classes13.dex */
public abstract class g1 implements v0 {

    /* renamed from: a */
    public boolean f393764a;

    /* renamed from: b */
    public lc0.y f393765b;

    /* renamed from: c */
    public long f393766c;

    /* renamed from: d */
    public int f393767d;

    /* renamed from: e */
    public final ArrayList f393768e = new ArrayList();

    /* renamed from: f */
    public long f393769f;

    @Override // wm4.e2
    public void a(lc0.y yVar) {
        if (this.f393764a && yVar != null && ((k4) yVar).f393821f != this.f393766c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MakeUpSuitEffect", "Cannot attach twice!", null);
            return;
        }
        lc0.y yVar2 = this.f393765b;
        if (yVar2 != null) {
            ((k4) yVar2).v(this);
        }
        this.f393765b = yVar;
        if (yVar != null) {
            ((k4) yVar).f(this);
        }
        if (yVar == null) {
            c("", "");
            this.f393766c = 0L;
            this.f393764a = false;
        } else {
            long j16 = ((k4) yVar).f393821f;
            this.f393766c = j16;
            if (j16 == 0) {
                return;
            }
            this.f393764a = true;
        }
    }

    @Override // wm4.e2
    public int b() {
        return this.f393767d;
    }

    public abstract void c(String str, String str2);
}

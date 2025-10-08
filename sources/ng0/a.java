package ng0;

import com.tencent.mm.kara.localfewshotlearning.xgb.XGBoost;
import mg0.c;

/* loaded from: classes6.dex */
public abstract class a extends c {

    /* renamed from: b, reason: collision with root package name */
    public final kg0.a f311040b;

    /* renamed from: c, reason: collision with root package name */
    public jg0.a f311041c;

    public a(kg0.a aVar) {
        this.f311040b = aVar;
    }

    @Override // mg0.c
    public void d() {
        synchronized (this) {
            jg0.a aVar = this.f311041c;
            if (aVar != null) {
                long j16 = ((jg0.b) aVar).f279783b;
                if (j16 > 0) {
                    XGBoost.destoryModel(j16);
                }
            }
        }
    }
}

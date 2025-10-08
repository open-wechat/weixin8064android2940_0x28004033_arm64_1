package d1;

import di5.l;
import j1.d5;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes12.dex */
public final class e extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f207400d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d5 f207401e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(boolean z16, d5 d5Var) {
        super(1);
        this.f207400d = z16;
        this.f207401e = d5Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long j16 = ((z1.e) obj).f441011a;
        if (this.f207400d) {
            ((di5.a) this.f207401e.getValue()).invoke();
        }
        return f0.f319900a;
    }
}

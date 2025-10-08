package ri0;

import com.tencent.mm.xeffect.IWeJsonMessageCallback;
import wm4.k4;

/* loaded from: classes3.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f346103d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IWeJsonMessageCallback f346104e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(j0 j0Var, IWeJsonMessageCallback iWeJsonMessageCallback) {
        super(0);
        this.f346103d = j0Var;
        this.f346104e = iWeJsonMessageCallback;
    }

    @Override // di5.a
    public Object invoke() {
        lc0.y yVar;
        j1 j1Var = this.f346103d.f346182p;
        if (j1Var != null) {
            IWeJsonMessageCallback iWeJsonMessageCallback = this.f346104e;
            j1Var.H = iWeJsonMessageCallback;
            x1 x1Var = j1Var.I;
            if (x1Var != null) {
                x1Var.f346277i = iWeJsonMessageCallback;
                c cVar = x1Var.f346271c;
                if (cVar != null && (yVar = cVar.f346130f) != null) {
                    ((k4) yVar).F(iWeJsonMessageCallback);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}

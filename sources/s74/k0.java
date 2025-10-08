package s74;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes9.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qa0.z f353617d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f353618e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f353619f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(qa0.z zVar, View view, m0 m0Var) {
        super(0);
        this.f353617d = zVar;
        this.f353618e = view;
        this.f353619f = m0Var;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f353618e;
        qa0.z zVar = this.f353617d;
        if (zVar != null) {
            boolean zC = oj.C();
            int i16 = zVar.f334043b;
            if (zC) {
                if (view != null) {
                    view.setBackgroundColor(x3.b.c(i16, -16777216, 0.5f));
                }
            } else if (view != null) {
                view.setBackgroundColor(i16);
            }
        } else if (view != null) {
            this.f353619f.getClass();
            view.setBackgroundColor(R.color.a8u);
        }
        return oh5.f0.f319900a;
    }
}

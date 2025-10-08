package ta0;

import android.view.View;
import oh5.f0;
import wq4.th4;

/* loaded from: classes4.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ View f362786d;

    /* renamed from: e */
    public final /* synthetic */ th4 f362787e;

    /* renamed from: f */
    public final /* synthetic */ w f362788f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(View view, th4 th4Var, w wVar) {
        super(0);
        this.f362786d = view;
        this.f362787e = th4Var;
        this.f362788f = wVar;
    }

    @Override // di5.a
    public Object invoke() {
        View view = this.f362786d;
        if (view != null) {
            boolean z16 = this.f362787e.f410766p;
            w wVar = this.f362788f;
            if (z16) {
                view.setBackgroundColor(view.getContext().getResources().getColor(((Number) ((oh5.n) wVar.f362800e).getValue()).intValue()));
            } else {
                view.setBackgroundColor(view.getContext().getResources().getColor(((Number) ((oh5.n) wVar.f362799d).getValue()).intValue()));
            }
        }
        return f0.f319900a;
    }
}

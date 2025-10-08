package pk0;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class a0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f327856d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f327857e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(View view, c0 c0Var) {
        super(0);
        this.f327856d = view;
        this.f327857e = c0Var;
    }

    @Override // di5.a
    public Object invoke() {
        c0 c0Var = this.f327857e;
        View view = this.f327856d;
        try {
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            if (viewGroup == null || viewGroup.indexOfChild(view) == -1) {
                m2.j(c0Var.f327863y, "removeSelfFromParent view parent is null", null);
            } else {
                m2.j(c0Var.f327863y, "removeSelfFromParent view parent is not null", null);
                viewGroup.removeView(view);
            }
        } catch (Exception e16) {
            m2.n(c0Var.f327863y, e16, "removeSelfFromParent exception", new Object[0]);
            bv4.m mVarC = bv4.n0.c(y33.i.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            y33.i.J7((y33.i) mVarC, "MagicRemoveFromSelfException", 1, null, 0.001f, 4, null);
        }
        return oh5.f0.f319900a;
    }
}

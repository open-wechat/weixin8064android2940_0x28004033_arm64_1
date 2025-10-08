package fe2;

import android.content.res.Resources;
import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.plugin.vf;
import java.util.List;

/* loaded from: classes3.dex */
public final class k5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228136d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k5(l5 l5Var) {
        super(0);
        this.f228136d = l5Var;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        l5 l5Var = this.f228136d;
        ((r62.l) l5Var.c(r62.l.class)).B3();
        vf vfVar = l5Var.f228196r;
        if (vfVar != null) {
            vfVar.K0(0);
        }
        vf vfVar2 = l5Var.f228196r;
        if (vfVar2 != null) {
            List list = ((zd2.t4) l5Var.c(zd2.t4.class)).f444085f;
            kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
            ViewGroup viewGroup = vfVar2.f3734d;
            viewGroup.getVisibility();
            viewGroup.getAlpha();
            viewGroup.isShown();
            vfVar2.B1().getVisibility();
            vfVar2.B1().isShown();
            list.size();
            vfVar2.F.getItemCount();
            vfVar2.B1().getChildCount();
            vfVar2.O1(list, false, false, Boolean.FALSE);
        }
        return oh5.f0.f319900a;
    }
}

package o62;

import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.plugin.finder.live.plugin.xb;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.List;
import yc2.p0;

/* loaded from: classes3.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f316881d;

    public z(c0 c0Var) {
        this.f316881d = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        List arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(view);
        Object[] array = arrayList2.toArray();
        arrayList2.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/comment/BoxCommentViewCallback$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c0 c0Var = this.f316881d;
        Object value = ((oh5.n) c0Var.f316813c).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ((ViewGroup) value).setVisibility(8);
        try {
            int i16 = ((zd2.e0) c0Var.a(zd2.e0.class)).f443739r;
            xb xbVar = c0Var.f316811a;
            if (i16 > 0) {
                int i17 = ((zd2.e0) c0Var.a(zd2.e0.class)).f443736o;
                int iT1 = xbVar.t1() - 1;
                int i18 = i17 + 1;
                int i19 = ((zd2.e0) c0Var.a(zd2.e0.class)).f443739r;
                if (i18 <= i19 && i19 <= iT1) {
                    xbVar.u1().d(((zd2.e0) c0Var.a(zd2.e0.class)).f443739r, Boolean.TRUE);
                    WxRecyclerAdapter wxRecyclerAdapter = xbVar.f108977w;
                    if (wxRecyclerAdapter == null || (arrayList = wxRecyclerAdapter.getData()) == null) {
                        arrayList = new ArrayList();
                    }
                    yd2.c cVar = (yd2.c) arrayList.get(((zd2.e0) c0Var.a(zd2.e0.class)).f443739r);
                    ((p0) n0.c(p0.class)).Ze(cVar.c(), 1, cVar.a());
                } else {
                    xbVar.u1().c(Boolean.FALSE);
                }
                ((zd2.e0) c0Var.a(zd2.e0.class)).K3(0);
            } else {
                xbVar.u1().c(Boolean.FALSE);
            }
        } catch (Exception e16) {
            j42.c.a(e16, c0Var.f316812b + "-newTipGroupClick");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/comment/BoxCommentViewCallback$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

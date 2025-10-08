package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class y7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f109102d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y7(z7 z7Var) {
        super(0);
        this.f109102d = z7Var;
    }

    @Override // di5.a
    public Object invoke() {
        z7 z7Var = this.f109102d;
        int i16 = ((zd2.d4) z7Var.P0(zd2.d4.class)).C;
        WeImageView weImageView = z7Var.f109231x;
        if (i16 == 1) {
            View view = z7Var.f109230w;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkMicStatePlugin$updateLinkStateUI$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkMicStatePlugin$updateLinkStateUI$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = z7Var.f109226s;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkMicStatePlugin$updateLinkStateUI$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkMicStatePlugin$updateLinkStateUI$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView.s(R.raw.icons_filled_call, R.color.f36366ab0);
        } else if (i16 == 2) {
            View view3 = z7Var.f109230w;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkMicStatePlugin$updateLinkStateUI$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkMicStatePlugin$updateLinkStateUI$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = z7Var.f109226s;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkMicStatePlugin$updateLinkStateUI$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkMicStatePlugin$updateLinkStateUI$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView.s(R.raw.icons_filled_video_call, R.color.f36366ab0);
        } else if (i16 == 3) {
            View view5 = z7Var.f109230w;
            ArrayList arrayList5 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkMicStatePlugin$updateLinkStateUI$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkMicStatePlugin$updateLinkStateUI$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = z7Var.f109226s;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkMicStatePlugin$updateLinkStateUI$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkMicStatePlugin$updateLinkStateUI$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            xd2.p pVarV3 = ((zd2.d4) z7Var.P0(zd2.d4.class)).V3();
            if (pVarV3 != null) {
                bv4.m mVarC = bv4.n0.c(dz0.pa.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                dz0.pa paVar = (dz0.pa) mVarC;
                TextView textView = z7Var.f109227t;
                Context context = textView.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                TextPaint paint = textView.getPaint();
                kotlin.jvm.internal.o.f(paint, "getPaint(...)");
                textView.setText(dz0.pa.Ub(paVar, context, paint, md2.j4.f304079a.p(pVarV3.f422721c, pVarV3.f422722d, false), 0, 8, null));
                z7Var.f109229v.g();
                View view7 = z7Var.f109228u;
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(0);
                Collections.reverse(arrayList7);
                ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkMicStatePlugin", "fillLinkMicUserInfo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLinkMicStatePlugin", "fillLinkMicUserInfo", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            com.tencent.mm.sdk.platformtools.m2.j(z7Var.f109224q, "curlinkedUser:" + pVarV3, null);
        }
        return oh5.f0.f319900a;
    }
}

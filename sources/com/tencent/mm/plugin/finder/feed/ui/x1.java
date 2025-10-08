package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.ArrayList;
import java.util.Collections;
import wq4.q04;

/* loaded from: classes2.dex */
public final class x1 extends tn2.n {
    public final /* synthetic */ boolean F;
    public final /* synthetic */ FinderItem G;
    public final /* synthetic */ long H;
    public final /* synthetic */ int I;

    /* renamed from: J */
    public final /* synthetic */ FinderCommentUI f104873J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(boolean z16, FinderItem finderItem, long j16, int i16, FinderCommentUI finderCommentUI, com.tencent.mm.plugin.finder.feed.b7 b7Var) {
        super(b7Var);
        this.F = z16;
        this.G = finderItem;
        this.H = j16;
        this.I = i16;
        this.f104873J = finderCommentUI;
    }

    @Override // tn2.n, com.tencent.mm.plugin.finder.view.t4
    public void g(Context context, FrameLayout headerLayout, boolean z16) {
        CharSequence charSequenceI;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(headerLayout, "headerLayout");
        super.g(context, headerLayout, z16);
        if (!this.F) {
            View viewFindViewById = headerLayout.findViewById(R.id.ggz);
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderCommentUI$initBuilder$1", "onBuildDrawerHeader", "(Landroid/content/Context;Landroid/widget/FrameLayout;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/feed/ui/FinderCommentUI$initBuilder$1", "onBuildDrawerHeader", "(Landroid/content/Context;Landroid/widget/FrameLayout;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewFindViewById2 = headerLayout.findViewById(R.id.ggz);
        if (viewFindViewById2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderCommentUI$initBuilder$1", "onBuildDrawerHeader", "(Landroid/content/Context;Landroid/widget/FrameLayout;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/feed/ui/FinderCommentUI$initBuilder$1", "onBuildDrawerHeader", "(Landroid/content/Context;Landroid/widget/FrameLayout;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setOnClickListener(new w1(this.G, this.H, this.I, this.f104873J, context));
        ImageView imageView = (ImageView) headerLayout.findViewById(R.id.gh1);
        FinderItem finderItem = this.G;
        q04 q04Var = (q04) ph5.n0.X(finderItem.getMediaList());
        if (q04Var != null) {
            int integer = q04Var.getInteger(2);
            oe2.p1 p1Var = oe2.p1.f319052a;
            if (integer == 4) {
                oe2.l1 l1Var = new oe2.l1(q04Var, f40.f119622f, null, null, 12, null);
                fj0.d dVarE = p1Var.e();
                kotlin.jvm.internal.o.d(imageView);
                dVarE.c(l1Var, imageView, p1Var.h(oe2.o1.f319025d));
            } else {
                fj0.d dVarE2 = p1Var.e();
                oe2.l1 l1Var2 = new oe2.l1(q04Var, f40.f119622f, null, null, 12, null);
                kotlin.jvm.internal.o.d(imageView);
                dVarE2.c(l1Var2, imageView, p1Var.h(oe2.o1.f319025d));
            }
        }
        TextView textView = (TextView) headerLayout.findViewById(R.id.gh2);
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        String string = context.getString(R.string.cwa, finderItem.getNickName());
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string));
        TextView textView2 = (TextView) headerLayout.findViewById(R.id.gh0);
        if (com.tencent.mm.sdk.platformtools.x8.K0(finderItem.getDescription())) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            if (com.tencent.mm.sdk.platformtools.x8.K0(finderItem.getDescription())) {
                charSequenceI = "";
            } else {
                x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                String description = finderItem.getDescription();
                ((w90.e) xVar2).getClass();
                charSequenceI = com.tencent.mm.pluginsdk.ui.span.a0.i(context2, description);
            }
            textView2.setText(charSequenceI);
        }
        k().k(viewFindViewById2);
    }
}

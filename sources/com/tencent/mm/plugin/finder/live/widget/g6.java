package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class g6 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v6 f111880d;

    /* renamed from: e */
    public final /* synthetic */ View f111881e;

    public g6(v6 v6Var, View view) {
        this.f111880d = v6Var;
        this.f111881e = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicSingSongContentWidget$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v6 v6Var = this.f111880d;
        MMSwitchBtn mMSwitchBtn = v6Var.P;
        boolean z16 = (mMSwitchBtn == null || mMSwitchBtn.f197967x) ? false : true;
        View view2 = this.f111881e;
        if (z16) {
            if (mMSwitchBtn != null) {
                mMSwitchBtn.setCheck(true);
            }
            k72.f fVar = v6Var.I;
            fVar.Q3(true);
            fVar.O3(true, new o6(v6Var, true, view2));
        } else {
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(view2.getContext(), 1, true);
            Context context = view2.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.by3, (ViewGroup) null);
            TextView textView = (TextView) viewInflate.findViewById(R.id.odb);
            textView.setGravity(17);
            if (((zd2.v0) v6Var.H.a(zd2.v0.class)).W4()) {
                textView.setText(context.getResources().getString(R.string.ef7));
            } else {
                textView.setText(context.getResources().getString(R.string.ef6));
            }
            textView.setTextColor(context.getResources().getColor(R.color.FG_2));
            textView.setTextSize(1, 14.0f);
            i1Var.r(viewInflate, false);
            i1Var.f198461i = new e6(v6Var, view2);
            i1Var.f198469q = new f6(v6Var, view2);
            i1Var.u();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveAnchorMusicSingSongContentWidget$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

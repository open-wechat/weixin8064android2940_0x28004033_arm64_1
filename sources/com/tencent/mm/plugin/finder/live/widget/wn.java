package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class wn implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ao f113552d;

    public wn(ao aoVar) {
        this.f113552d = aoVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveMicVoiceRoomLbsRequestPanel$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ao aoVar = this.f113552d;
        aoVar.a0(2, 2, new vn(aoVar));
        CheckBox checkBox = aoVar.R;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("checkBox");
            throw null;
        }
        if (!checkBox.isChecked()) {
            ((xn) ((oh5.n) aoVar.U).getValue()).b();
        } else {
            if (!com.tencent.mm.sdk.platformtools.l2.a()) {
                int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                Context context = aoVar.f111497e;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
                b4Var.f198353c = context.getString(R.string.mlf);
                b4Var.c();
                com.tencent.mm.sdk.platformtools.m2.j(aoVar.Q, "isGpsEnable false", null);
                ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveMicVoiceRoomLbsRequestPanel$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            if (!aoVar.W()) {
                aoVar.K = false;
                d0.h(aoVar, false, 1, null);
            }
            aoVar.T(true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveMicVoiceRoomLbsRequestPanel$initContentView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

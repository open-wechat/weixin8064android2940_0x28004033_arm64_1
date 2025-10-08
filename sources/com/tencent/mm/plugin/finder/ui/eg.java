package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.g95;

/* loaded from: classes.dex */
public final class eg implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSettingPersonalizedUI f121428d;

    public eg(FinderSettingPersonalizedUI finderSettingPersonalizedUI) {
        this.f121428d = finderSettingPersonalizedUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FinderJumpInfo finderJumpInfo;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderSettingPersonalizedUI$getBottomView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderSettingPersonalizedUI finderSettingPersonalizedUI = this.f121428d;
        g95 g95Var = finderSettingPersonalizedUI.f121101i;
        if (g95Var != null && (finderJumpInfo = (FinderJumpInfo) g95Var.getCustom(3)) != null) {
            y42.t2 t2Var = y42.t2.f429717a;
            AppCompatActivity context = finderSettingPersonalizedUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            y42.t2.g(t2Var, context, new y42.l0(finderJumpInfo), 0, null, 12, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderSettingPersonalizedUI$getBottomView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import wq4.di1;

/* loaded from: classes.dex */
public final class x7 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ di1 f104879d;

    /* renamed from: e */
    public final /* synthetic */ FinderLiveAnchorSettingUI f104880e;

    public x7(di1 di1Var, FinderLiveAnchorSettingUI finderLiveAnchorSettingUI) {
        this.f104879d = di1Var;
        this.f104880e = finderLiveAnchorSettingUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveAnchorSettingUI$buildSettingLayout$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di1 di1Var = this.f104879d;
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) di1Var.getCustom(0);
        if (finderJumpInfo != null) {
            com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
            FinderLiveAnchorSettingUI finderLiveAnchorSettingUI = this.f104880e;
            AppCompatActivity context = finderLiveAnchorSettingUI.getContext();
            MMFinderUI mMFinderUI = context instanceof MMFinderUI ? (MMFinderUI) context : null;
            if (mMFinderUI == null || (string = Integer.valueOf(mMFinderUI.getA()).toString()) == null) {
                string = "";
            }
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            String strC = fx1.b.c();
            yc2.r1 r1Var = yc2.r1.f434423e;
            z3Var.b(string, strC, "person_page_ext_entrance", "{\"entrance_id\":\"" + di1Var.getInteger(2) + "\"}");
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            AppCompatActivity context2 = finderLiveAnchorSettingUI.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            y42.t2 t2Var = y42.t2.f429717a;
            y42.l0 l0Var = new y42.l0(finderJumpInfo);
            l0Var.f429624n = 0;
            y42.t2.g(t2Var, context2, l0Var, 0, null, 8, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveAnchorSettingUI$buildSettingLayout$1$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

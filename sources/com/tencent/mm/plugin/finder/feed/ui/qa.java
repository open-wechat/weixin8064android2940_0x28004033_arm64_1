package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class qa implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLiveMentionsUI f104657d;

    public qa(FinderLiveMentionsUI finderLiveMentionsUI) {
        this.f104657d = finderLiveMentionsUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveMentionsUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        FinderLiveMentionsUI finderLiveMentionsUI = this.f104657d;
        intent.setClass(finderLiveMentionsUI.getContext(), FinderLiveMentionSettingUI.class);
        AppCompatActivity context = finderLiveMentionsUI.getContext();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveMentionsUI$initView$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveMentionsUI$initView$2", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
        finderLiveMentionsUI.getClass();
        String strValueOf = String.valueOf(v2helper.VOIP_ENC_HEIGHT_LV1);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        z3Var.b(strValueOf, fx1.b.c(), "person_page_message_page_more", "");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveMentionsUI$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

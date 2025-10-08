package com.tencent.mm.plugin.emoji.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class z3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final z3 f93040d = new z3();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmotionRecommendPrivacyPolicyDialog$Companion$show$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmotionRecommendPrivacyPolicyDialog$Companion$show$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

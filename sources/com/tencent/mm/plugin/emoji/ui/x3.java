package com.tencent.mm.plugin.emoji.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class x3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f93028d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f93029e;

    public x3(com.tencent.mm.ui.widget.dialog.o3 o3Var, di5.a aVar) {
        this.f93028d = o3Var;
        this.f93029e = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmotionRecommendPrivacyPolicyDialog$Companion$show$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f93028d.z();
        this.f93029e.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmotionRecommendPrivacyPolicyDialog$Companion$show$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package com.tencent.mm.plugin.emoji.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class v3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.r2 f92898d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f92899e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.a f92900f;

    public v3(com.tencent.mm.storage.r2 r2Var, com.tencent.mm.ui.widget.dialog.o3 o3Var, di5.a aVar) {
        this.f92898d = r2Var;
        this.f92899e = o3Var;
        this.f92900f = aVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmotionRecognitionGuideDialog$Companion$show$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f92898d.x(com.tencent.mm.storage.y2.USERINFO_EMOTION_RECOGNITION_GUIDE_BOOLEAN_SYNC, Boolean.TRUE);
        com.tencent.mm.storage.d4.f183316j.h(true);
        this.f92899e.z();
        this.f92900f.invoke();
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmotionRecognitionGuideDialog$Companion$show$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

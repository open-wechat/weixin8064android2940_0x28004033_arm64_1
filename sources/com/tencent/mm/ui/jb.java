package com.tencent.mm.ui;

import android.app.Activity;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class jb extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f195833d;

    public jb(Activity activity) {
        this.f195833d = activity;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/MMAppMgr$8", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.x8.b1(this.f195833d, com.tencent.mm.sdk.platformtools.s9.e(com.tencent.mm.sdk.platformtools.a3.f181964e.getString(R.string.gbc, com.tencent.mm.sdk.platformtools.k2.f(this.f195833d), com.tencent.mm.sdk.platformtools.k2.e(), "setting", 0, 0)));
        ie0.a.h(this, "com/tencent/mm/ui/MMAppMgr$8", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.f195833d.getResources().getColor(R.color.f36137vo));
    }
}

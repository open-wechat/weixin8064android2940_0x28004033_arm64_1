package com.tencent.mm.plugin.exdevice.ui;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class j extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceAddDataSourceUI f93977d;

    public j(ExdeviceAddDataSourceUI exdeviceAddDataSourceUI) {
        this.f93977d = exdeviceAddDataSourceUI;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/exdevice/ui/ExdeviceAddDataSourceUI$3", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.exdevice.model.q0.c(this.f93977d.getContext(), "https://" + w9.a(R.string.f48126fy1) + "/steprank/step/connect-help.html");
        ie0.a.h(this, "com/tencent/mm/plugin/exdevice/ui/ExdeviceAddDataSourceUI$3", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(textPaint.linkColor);
        textPaint.setUnderlineText(false);
    }
}

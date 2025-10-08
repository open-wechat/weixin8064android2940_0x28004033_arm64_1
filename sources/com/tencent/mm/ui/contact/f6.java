package com.tencent.mm.ui.contact;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class f6 extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final String f193773d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ModRemarkNameUI f193774e;

    public f6(ModRemarkNameUI modRemarkNameUI, String str) {
        this.f193774e = modRemarkNameUI;
        this.f193773d = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/ModRemarkNameUI$WriteRemarkSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        ModRemarkNameUI modRemarkNameUI = this.f193774e;
        MMLimitedClearEditText mMLimitedClearEditText = modRemarkNameUI.f193543e;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String str = this.f193773d;
        if (str == null) {
            str = "";
        }
        float textSize = modRemarkNameUI.f193543e.getTextSize();
        ((w90.e) xVar).getClass();
        mMLimitedClearEditText.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(modRemarkNameUI, str, textSize));
        MMLimitedClearEditText mMLimitedClearEditText2 = modRemarkNameUI.f193543e;
        mMLimitedClearEditText2.setSelection(mMLimitedClearEditText2.getText().length());
        View view2 = modRemarkNameUI.f193564x;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/contact/ModRemarkNameUI$WriteRemarkSpan", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/contact/ModRemarkNameUI$WriteRemarkSpan", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.h(this, "com/tencent/mm/ui/contact/ModRemarkNameUI$WriteRemarkSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.f193774e.getResources().getColor(R.color.f35562ff));
        textPaint.setUnderlineText(false);
    }
}

package com.tencent.mm.ui.contact;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class x2 extends ClickableSpan {

    /* renamed from: d */
    public final String f194293d;

    /* renamed from: e */
    public final /* synthetic */ ContactRemarkInfoModUI f194294e;

    public x2(ContactRemarkInfoModUI contactRemarkInfoModUI, String str) {
        this.f194294e = contactRemarkInfoModUI;
        this.f194293d = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/contact/ContactRemarkInfoModUI$WriteRemarkSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "oncreate WriteRemarkSpan", null);
        ContactRemarkInfoModUI contactRemarkInfoModUI = this.f194294e;
        MMLimitedClearEditText mMLimitedClearEditText = contactRemarkInfoModUI.f193439e;
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String str = this.f194293d;
        if (str == null) {
            str = "";
        }
        float textSize = contactRemarkInfoModUI.f193439e.getTextSize();
        ((w90.e) xVar).getClass();
        mMLimitedClearEditText.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(contactRemarkInfoModUI, str, textSize));
        MMLimitedClearEditText mMLimitedClearEditText2 = contactRemarkInfoModUI.f193439e;
        mMLimitedClearEditText2.setSelection(mMLimitedClearEditText2.getText().length());
        View view2 = contactRemarkInfoModUI.f193453r;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/contact/ContactRemarkInfoModUI$WriteRemarkSpan", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/contact/ContactRemarkInfoModUI$WriteRemarkSpan", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.h(this, "com/tencent/mm/ui/contact/ContactRemarkInfoModUI$WriteRemarkSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.f194294e.getResources().getColor(R.color.ff));
        textPaint.setUnderlineText(false);
    }
}

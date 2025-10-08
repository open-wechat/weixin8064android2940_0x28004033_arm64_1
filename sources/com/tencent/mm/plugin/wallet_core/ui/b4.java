package com.tencent.mm.plugin.wallet_core.ui;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class b4 extends ClickableSpan {

    /* renamed from: d */
    public a4 f170114d = null;

    /* renamed from: e */
    public int f170115e;

    /* renamed from: f */
    public final int f170116f;

    public b4(Context context) {
        this.f170115e = -1;
        this.f170116f = -1;
        this.f170115e = context.getResources().getColor(R.color.a_w);
        this.f170116f = context.getResources().getColor(R.color.a9e);
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet_core/ui/WalletClickableSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        a4 a4Var = this.f170114d;
        if (a4Var != null) {
            a4Var.onClick(view);
            com.tencent.mm.wallet_core.ui.b0.e(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/wallet_core/ui/WalletClickableSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setFakeBoldText(false);
        textPaint.setColor(this.f170115e);
        textPaint.setUnderlineText(false);
        textPaint.bgColor = this.f170116f;
    }
}

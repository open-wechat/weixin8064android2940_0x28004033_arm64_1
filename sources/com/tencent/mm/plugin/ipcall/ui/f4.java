package com.tencent.mm.plugin.ipcall.ui;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class f4 extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f134352d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IPCallShareCouponCardUI f134353e;

    public f4(IPCallShareCouponCardUI iPCallShareCouponCardUI, String str) {
        this.f134353e = iPCallShareCouponCardUI;
        this.f134352d = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponCardUI$14", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        IPCallShareCouponCardUI iPCallShareCouponCardUI = this.f134353e;
        ((TextView) view).setHighlightColor(iPCallShareCouponCardUI.getResources().getColor(R.color.a9e));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13340, -1, -1, -1, -1, 1);
        tw4.e1.E(iPCallShareCouponCardUI.getContext(), this.f134352d, iPCallShareCouponCardUI.getString(R.string.g6d), true).w(R.string.g3i, new e4(this));
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponCardUI$14", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.f134353e.getResources().getColor(R.color.f36137vo));
        textPaint.setUnderlineText(false);
    }
}

package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class v4 extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ IPCallShareCouponUI f134568d;

    public v4(IPCallShareCouponUI iPCallShareCouponUI) {
        this.f134568d = iPCallShareCouponUI;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponUI$13", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        IPCallShareCouponUI iPCallShareCouponUI = this.f134568d;
        ((TextView) view).setHighlightColor(iPCallShareCouponUI.getResources().getColor(R.color.a9e));
        String str = "https://" + w9.a(R.string.fyn) + "/cgi-bin/mmsupport-bin/readtemplate?t=weixin_phone/notice";
        String strF = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        if (!x8.K0(strF)) {
            str = str + "&wechat_real_lang=" + strF;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", false);
        oq4.l.j(iPCallShareCouponUI, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/ipcall/ui/IPCallShareCouponUI$13", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(this.f134568d.getResources().getColor(R.color.vo));
        textPaint.setUnderlineText(false);
    }
}

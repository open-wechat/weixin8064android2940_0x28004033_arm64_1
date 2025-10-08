package qe2;

import android.content.Context;
import android.content.Intent;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class m3 extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f336218d;

    public m3(WeakReference rContext) {
        kotlin.jvm.internal.o.g(rContext, "rContext");
        this.f336218d = rContext;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/ProductGiftLicenseSpanClick", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        Context context = (Context) this.f336218d.get();
        if (context == null) {
            int i16 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.e("ProductGiftLicenseSpanClick", "on click but rContext is null!", null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/ProductGiftLicenseSpanClick", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
        } else {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", "https://store.weixin.qq.com/chengzhang/webdoc/wiki/7524/b6abad60f28e8c63/service_account_doc");
            intent.putExtra("convertActivityFromTranslucent", true);
            oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/ProductGiftLicenseSpanClick", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.Link_100));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}

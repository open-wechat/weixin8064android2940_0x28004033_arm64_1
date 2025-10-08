package te2;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g3 extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f363941d;

    public g3(WeakReference rActivity) {
        kotlin.jvm.internal.o.g(rActivity, "rActivity");
        this.f363941d = rActivity;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/lottery/create/LotteryCreateLicenseSpanClick", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        Activity activity = (Activity) this.f363941d.get();
        if (activity == null) {
            int i16 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.e("LotteryCreateLicenseSpanClick", "on click but activity is null!", null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/LotteryCreateLicenseSpanClick", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
        } else {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", "https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/3qn8dN8csoj0w1d2");
            oq4.l.j(activity, "webview", ".ui.tools.WebViewUI", intent, null);
            ie0.a.h(this, "com/tencent/mm/plugin/finder/lottery/create/LotteryCreateLicenseSpanClick", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
        }
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(Color.parseColor("#7D90A9"));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}

package y31;

import android.content.Intent;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class a extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final String f428941d;

    /* renamed from: e, reason: collision with root package name */
    public final int f428942e = a3.f181960a.getResources().getColor(R.color.f35365a5);

    public a(String str) {
        this.f428941d = str;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/jsapi/autofill/ExposeSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        String str = this.f428941d;
        if (x8.K0(str)) {
            m2.e("MicroMsg.ExposeSpan", "exposeUrl is null, return", null);
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/autofill/ExposeSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("forceHideShare", true);
        oq4.l.j(view.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/jsapi/autofill/ExposeSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setColor(this.f428942e);
        textPaint.setUnderlineText(false);
    }
}

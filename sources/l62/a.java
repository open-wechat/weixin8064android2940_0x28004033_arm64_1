package l62;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.b0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import tw4.u7;

/* loaded from: classes.dex */
public final class a extends ClickableSpan {
    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/charge/ChargeUtil$SpanClick", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        o.g(widget, "widget");
        m2.j("setWhiteListSetterText", "copy https://channels.weixin.qq.com", null);
        b0.e("https://channels.weixin.qq.com");
        Context context = a3.f181960a;
        u7.h(context, context.getResources().getString(R.string.st));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/charge/ChargeUtil$SpanClick", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        o.g(ds5, "ds");
        ds5.setColor(a3.f181960a.getResources().getColor(R.color.vo));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}

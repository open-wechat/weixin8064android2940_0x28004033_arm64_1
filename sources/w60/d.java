package w60;

import android.content.Context;
import android.content.Intent;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import oq4.l;

/* loaded from: classes.dex */
public final class d extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ Context f389115d;

    public d(Context context) {
        this.f389115d = context;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/openmsg/ui/OpenMsgFunctionTipHelper$showFunctionTips$cs$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        o.g(widget, "widget");
        e eVar = e.f389116a;
        Context context = this.f389115d;
        o.g(context, "context");
        Intent intent = new Intent();
        intent.putExtra("rawUrl", "https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/5ovo5GKYRLqp7KJZ");
        l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        m2.j("MicroMsg.OpenMsgFunctionTipHelper", "showFunctionTips onClick", null);
        ie0.a.h(this, "com/tencent/mm/feature/openmsg/ui/OpenMsgFunctionTipHelper$showFunctionTips$cs$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        o.g(ds5, "ds");
        super.updateDrawState(ds5);
        ds5.setColor(this.f389115d.getColor(R.color.Link_100));
        ds5.setUnderlineText(false);
    }
}

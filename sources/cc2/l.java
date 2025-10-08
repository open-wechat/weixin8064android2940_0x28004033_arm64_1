package cc2;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class l extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ m f22395d;

    /* renamed from: e */
    public final /* synthetic */ Context f22396e;

    public l(m mVar, Context context) {
        this.f22395d = mVar;
        this.f22396e = context;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/moreaction/AnchorAskProductionOption$initSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        com.tencent.mm.sdk.platformtools.m2.j(this.f22395d.f22434h, "click link", null);
        bv4.m mVarC = bv4.n0.c(yb0.q2.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((com.tencent.mm.plugin.webview.ui.tools.widget.m1) yb0.q2.Sc((yb0.q2) mVarC, this.f22396e, "https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/ADF5pXCh5YWMlSlo", null, new com.tencent.mm.plugin.webview.ui.tools.widget.n1(0.0f, 0.0f, null, false, false, 0, false, false, 0, false, false, 0, false, false, false, null, false, 0, false, 0, false, 2097135, null), 4, null)).show();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/moreaction/AnchorAskProductionOption$initSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f22396e.getResources().getColor(R.color.vo));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}

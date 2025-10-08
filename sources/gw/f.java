package gw;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class f extends ClickableSpan implements fw.c {

    /* renamed from: d, reason: collision with root package name */
    public final int f256438d;

    /* renamed from: e, reason: collision with root package name */
    public final int f256439e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f256440f;

    /* renamed from: g, reason: collision with root package name */
    public final View.OnClickListener f256441g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f256442h;

    public f(int i16, int i17, boolean z16, View.OnClickListener onClick) {
        o.g(onClick, "onClick");
        this.f256438d = i16;
        this.f256439e = i17;
        this.f256440f = z16;
        this.f256441g = onClick;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/feature/chatbot/widget/ColoredClickableSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        o.g(widget, "widget");
        this.f256441g.onClick(widget);
        ie0.a.h(this, "com/tencent/mm/feature/chatbot/widget/ColoredClickableSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        o.g(ds5, "ds");
        ds5.setColor(this.f256438d);
        ds5.setUnderlineText(this.f256440f);
        ds5.bgColor = this.f256442h ? this.f256439e : 0;
    }
}

package com.tencent.mm.plugin.finder.view;

import android.text.TextPaint;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public class rj extends com.tencent.mm.pluginsdk.ui.span.x0 {

    /* renamed from: p, reason: collision with root package name */
    public static final int f124934p = com.tencent.mm.sdk.platformtools.a3.f181964e.getColor(R.color.f36072tu);

    /* renamed from: d, reason: collision with root package name */
    public final String f124935d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f124936e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f124937f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.l f124938g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f124939h;

    /* renamed from: i, reason: collision with root package name */
    public float f124940i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f124941m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f124942n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f124943o;

    public /* synthetic */ rj(String str, int i16, int i17, boolean z16, boolean z17, di5.l lVar, int i18, kotlin.jvm.internal.i iVar) {
        this(str, i16, i17, (i18 & 8) != 0 ? false : z16, (i18 & 16) != 0 ? false : z17, lVar);
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderTextClickSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        if (this.f124939h) {
            this.f124938g.invoke(this.f124935d);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderTextClickSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0
    public void setColor(int i16, int i17) {
        super.setColor(i16, i17);
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        super.updateDrawState(ds5);
        if (this.f124936e) {
            com.tencent.mm.ui.oj.o0(ds5, 0.8f);
        }
        float f16 = this.f124940i;
        if (f16 > 0.0f) {
            ds5.setShadowLayer(f16, 0.0f, 0.0f, f124934p);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rj(String text, int i16, int i17, boolean z16, boolean z17, di5.l onClick) {
        super(i16, i17);
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(onClick, "onClick");
        this.f124935d = text;
        this.f124936e = z16;
        this.f124937f = z17;
        this.f124938g = onClick;
        this.f124939h = true;
    }
}

package com.tencent.mm.plugin.profile.half_screen;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.tools.o3;
import com.tencent.mm.ui.tools.q3;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final Context f144682d;

    /* renamed from: e, reason: collision with root package name */
    public final String f144683e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.a f144684f;

    /* renamed from: g, reason: collision with root package name */
    public final i80.p f144685g;

    public g(Context context, String remark, di5.a currentDescOnClick, i80.p callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(remark, "remark");
        kotlin.jvm.internal.o.g(currentDescOnClick, "currentDescOnClick");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f144682d = context;
        this.f144683e = remark;
        this.f144684f = currentDescOnClick;
        this.f144685g = callback;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/half_screen/ModDescriptionUI$WriteRemarkSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        ok3.a.a(widget.getContext(), new i80.v(this.f144683e, q3.e(((CharSequence) this.f144684f.invoke()).toString(), o3.MODE_CHINESE_AS_2), 400, this.f144685g));
        ie0.a.h(this, "com/tencent/mm/plugin/profile/half_screen/ModDescriptionUI$WriteRemarkSpan", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        super.updateDrawState(ds5);
        ds5.setColor(this.f144682d.getColor(R.color.f35562ff));
        ds5.setUnderlineText(false);
    }
}

package com.tencent.mm.plugin.profile;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.storage.d3;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class d1 extends com.tencent.mm.pluginsdk.ui.span.x0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f144596d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d3 f144597e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f144598f;

    public d1(Intent intent, d3 d3Var, String str) {
        this.f144596d = intent;
        this.f144597e = d3Var;
        this.f144598f = str;
        setColor(is4.a.d(a3.f181960a, R.color.f35365a5), is4.a.d(a3.f181960a, R.color.agr));
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ProfileUtilsKt$getPhoneSpan$1$clickableSpan$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        l1.fa(this.f144596d, 17, 1, this.f144597e.h1());
        Context context = widget.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(context, false, 1);
        i1Var.f198461i = new h1(context);
        i1Var.f198469q = new i1(this.f144598f, context);
        i1Var.u();
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ProfileUtilsKt$getPhoneSpan$1$clickableSpan$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }
}

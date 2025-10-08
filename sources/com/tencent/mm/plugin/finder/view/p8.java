package com.tencent.mm.plugin.finder.view;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class p8 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderExtendReadingView f124788d;

    /* renamed from: e */
    public final /* synthetic */ String f124789e;

    /* renamed from: f */
    public final /* synthetic */ String f124790f;

    /* renamed from: g */
    public final /* synthetic */ Integer f124791g;

    /* renamed from: h */
    public final /* synthetic */ Integer f124792h;

    public p8(FinderExtendReadingView finderExtendReadingView, String str, String str2, Integer num, Integer num2) {
        this.f124788d = finderExtendReadingView;
        this.f124789e = str;
        this.f124790f = str2;
        this.f124791g = num;
        this.f124792h = num2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/FinderExtendReadingView$updateVerifiedTips$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.r rVar = this.f124788d.f123261f;
        if (rVar != null) {
            String str = this.f124789e;
            kotlin.jvm.internal.o.d(str);
            String str2 = this.f124790f;
            kotlin.jvm.internal.o.d(str2);
            Integer num = this.f124791g;
            kotlin.jvm.internal.o.d(num);
            Integer num2 = this.f124792h;
            kotlin.jvm.internal.o.d(num2);
            rVar.E(str, str2, num, num2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/FinderExtendReadingView$updateVerifiedTips$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

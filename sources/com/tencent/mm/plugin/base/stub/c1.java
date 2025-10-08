package com.tencent.mm.plugin.base.stub;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class c1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXEntryActivity f88305d;

    public c1(WXEntryActivity wXEntryActivity) {
        this.f88305d = wXEntryActivity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/base/stub/WXEntryActivity$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = WXEntryActivity.f88266z;
        WXEntryActivity wXEntryActivity = this.f88305d;
        wXEntryActivity.W6();
        wXEntryActivity.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/base/stub/WXEntryActivity$9", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

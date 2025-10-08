package com.tencent.mm.plugin.textstatus.convert.dowhat;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a64.d f163336d;

    /* renamed from: e */
    public final /* synthetic */ m f163337e;

    public l(a64.d dVar, m mVar) {
        this.f163336d = dVar;
        this.f163337e = mVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/dowhat/DoWhatItemConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = this.f163336d.f1453e;
        if (str != null) {
            u uVar = this.f163337e.f163338e;
            kotlin.jvm.internal.o.d(view);
            uVar.a(view, str);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/convert/dowhat/DoWhatItemConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package com.tencent.mm.plugin.textstatus.convert.dowhat;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class n implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a64.d f163339d;

    /* renamed from: e */
    public final /* synthetic */ o f163340e;

    public n(a64.d dVar, o oVar) {
        this.f163339d = dVar;
        this.f163340e = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/dowhat/DoWhatItemConvertV2$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = this.f163339d.f1453e;
        if (str != null) {
            u uVar = this.f163340e.f163341e;
            kotlin.jvm.internal.o.d(view);
            uVar.a(view, str);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/convert/dowhat/DoWhatItemConvertV2$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

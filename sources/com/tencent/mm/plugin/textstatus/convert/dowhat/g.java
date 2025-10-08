package com.tencent.mm.plugin.textstatus.convert.dowhat;

import android.view.View;
import com.tencent.mm.plugin.textstatus.ui.v6;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class g implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f163329d;

    public g(i iVar) {
        this.f163329d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/dowhat/DoWhatCustomStatusConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i iVar = this.f163329d;
        iVar.getClass();
        m2.j("MicroMsg.TextStatus.DoWhatCustomStatusConvert", "cancel: ", null);
        ((v6) iVar.f163331f).a("ACTION_ENTER");
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/convert/dowhat/DoWhatCustomStatusConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

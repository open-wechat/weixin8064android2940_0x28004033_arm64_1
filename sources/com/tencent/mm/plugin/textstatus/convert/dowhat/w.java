package com.tencent.mm.plugin.textstatus.convert.dowhat;

import android.view.View;
import com.tencent.mm.plugin.textstatus.ui.TextStatusDoWhatActivityV2;
import com.tencent.mm.plugin.textstatus.ui.l5;
import com.tencent.mm.plugin.textstatus.ui.x6;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f163346d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t54.k f163347e;

    public w(x xVar, t54.k kVar) {
        this.f163346d = xVar;
        this.f163347e = kVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/dowhat/RecentUseStatusConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v vVar = this.f163346d.f163348e;
        if (vVar != null) {
            kotlin.jvm.internal.o.d(view);
            t54.k kVar = this.f163347e;
            String iconId = kVar.f361645d;
            String str = kVar.f361646e;
            if (str == null) {
                str = "";
            }
            x6 x6Var = (x6) vVar;
            kotlin.jvm.internal.o.g(iconId, "iconId");
            l5 l5Var = TextStatusDoWhatActivityV2.f163595w1;
            TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = x6Var.f164438a;
            if (!textStatusDoWhatActivityV2.S6().isExpand) {
                textStatusDoWhatActivityV2.f163603m = str;
                TextStatusDoWhatActivityV2.O6(x6Var.f164438a, iconId, true, false, 4, null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/convert/dowhat/RecentUseStatusConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

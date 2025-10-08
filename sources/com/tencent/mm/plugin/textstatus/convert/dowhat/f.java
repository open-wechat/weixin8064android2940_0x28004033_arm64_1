package com.tencent.mm.plugin.textstatus.convert.dowhat;

import android.text.Editable;
import android.view.View;
import com.tencent.mm.plugin.textstatus.ui.TextStatusDoWhatActivityV2;
import com.tencent.mm.plugin.textstatus.ui.u6;
import com.tencent.mm.plugin.textstatus.ui.v6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import wk5.n0;

/* loaded from: classes7.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ i f163328d;

    public f(i iVar) {
        this.f163328d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        Editable text;
        String string2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/convert/dowhat/DoWhatCustomStatusConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i iVar = this.f163328d;
        MMEditText mMEditText = iVar.f163334i;
        if (mMEditText == null || (text = mMEditText.getText()) == null || (string2 = text.toString()) == null || (string = n0.q0(string2).toString()) == null) {
            string = "";
        }
        StringBuilder sb6 = new StringBuilder("ok: ");
        sb6.append(string);
        sb6.append(' ');
        String iconId = iVar.f163335m;
        sb6.append(iconId);
        m2.j("MicroMsg.TextStatus.DoWhatCustomStatusConvert", sb6.toString(), null);
        u6 u6Var = (u6) iVar.f163330e;
        u6Var.getClass();
        kotlin.jvm.internal.o.g(iconId, "iconId");
        m2.j("MicroMsg.TextStatus.TextStatusDoWhatActivityV2", "onCustomStatusConfirm onItemClick() called with: iconId = " + iconId + ", customStatusWord = " + string, null);
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = u6Var.f164378a;
        textStatusDoWhatActivityV2.getClass();
        textStatusDoWhatActivityV2.f163603m = string;
        TextStatusDoWhatActivityV2.O6(u6Var.f164378a, iconId, false, false, 6, null);
        ((v6) iVar.f163331f).a("ACTION_EXIT");
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/convert/dowhat/DoWhatCustomStatusConvert$onBindViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

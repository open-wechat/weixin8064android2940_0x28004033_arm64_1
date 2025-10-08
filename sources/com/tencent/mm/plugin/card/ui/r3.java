package com.tencent.mm.plugin.card.ui;

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class r3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ gm1.i f89770d;

    /* renamed from: e */
    public final /* synthetic */ s3 f89771e;

    public r3(s3 s3Var, gm1.i iVar) {
        this.f89771e = s3Var;
        this.f89770d = iVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardNewMsgUI$CardMsgAdaper$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        gm1.i iVar = this.f89770d;
        if (TextUtils.isEmpty(iVar.f254429d)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardNewMsgUI", "card msg button url is empty", null);
        } else {
            um1.d.j(this.f89771e.f89782q, iVar.f254429d, 2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardNewMsgUI$CardMsgAdaper$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

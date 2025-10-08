package com.tencent.mm.ui.chatting.viewitems;

import android.content.DialogInterface;
import com.tencent.mm.R;
import java.util.LinkedList;
import wq4.bo6;

/* loaded from: classes7.dex */
public class ur implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ vr f192837d;

    public ur(vr vrVar) {
        this.f192837d = vrVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.modelbase.s1 s1VarE = nt0.n8.e();
        vr vrVar = this.f192837d;
        wr wrVar = vrVar.f192915f;
        sr srVar = new sr(this);
        wrVar.f193000t = srVar;
        s1VarE.a(331, srVar);
        LinkedList linkedList = new LinkedList();
        bo6 bo6Var = new bo6();
        bo6Var.f395795d = vrVar.f192914e.f332710b;
        linkedList.add(bo6Var);
        q24.e eVar = new q24.e(1, linkedList, linkedList.size());
        nt0.n8.e().g(eVar);
        wr wrVar2 = vrVar.f192915f;
        wrVar2.f193001u = tw4.e1.P(wrVar2.f192999s.g(), vrVar.f192915f.f192999s.q().getString(R.string.yv), vrVar.f192915f.f192999s.q().getString(R.string.b3g), true, true, new tr(this, eVar));
    }
}

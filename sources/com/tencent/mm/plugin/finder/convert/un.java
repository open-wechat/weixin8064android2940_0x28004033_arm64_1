package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.presenter.contract.FinderMsgContract;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class un implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wn f99021d;

    /* renamed from: e */
    public final /* synthetic */ sf2.j3 f99022e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f99023f;

    public un(wn wnVar, sf2.j3 j3Var, c75.s0 s0Var) {
        this.f99021d = wnVar;
        this.f99022e = j3Var;
        this.f99023f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String username;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderMsgCommentNewConvert$bindOperateLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        wn wnVar = this.f99021d;
        di5.l lVar = wnVar.f99194i;
        sf2.j3 j3Var = this.f99022e;
        lVar.invoke(j3Var);
        long j16 = wnVar.f99193h.f99265a == 2 ? 15L : 14L;
        FinderMsgContract finderMsgContract = FinderMsgContract.f115902a;
        c75.s0 s0Var = this.f99023f;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        int i16 = wnVar.f99193h.f99265a;
        FinderContact finderContact = j3Var.f355358d.field_contact;
        if (finderContact == null || (username = finderContact.getUsername()) == null) {
            username = "";
        }
        String strJ = FinderMsgContract.j(finderMsgContract, context, i16, false, username, j3Var.f355358d, false, false, true, false, 356, null);
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        fk2.f3.Mc((fk2.f3) mVarC, context2, j16, 1L, false, wnVar.f99193h.f99265a, 5, strJ, 8, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderMsgCommentNewConvert$bindOperateLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

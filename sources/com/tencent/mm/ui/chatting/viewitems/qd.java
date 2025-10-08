package com.tencent.mm.ui.chatting.viewitems;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Pair;

/* loaded from: classes7.dex */
public class qd extends a {

    /* renamed from: e */
    public final Pair f192162e;

    /* renamed from: f */
    public int f192163f;

    public qd(com.tencent.mm.storage.i8 i8Var, Context context, nx4.p pVar) throws Resources.NotFoundException {
        super(i8Var, context, pVar);
        this.f192163f = 0;
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null && qVarU.f347435i == 57) {
            l73.l lVarG = l73.i.g(context, 0.0f, i8Var, wd.a(wd.b(pVar.f315292d, pVar.f315289a, i8Var.getMsgId(), i8Var.V0(), qVarU.f347482t2, "handleQuoteMsgFillingFrom"), qVarU.f347482t2), qVarU.f347482t2);
            this.f192162e = new Pair(Boolean.valueOf(lVarG.f296431a), lVarG.f296432b);
        }
        this.f192163f = gn.d.f254624a.d(i8Var.V0(), i8Var.getMsgId());
    }

    @Override // com.tencent.mm.storage.d8
    public boolean U(Object obj) {
        Pair pair;
        qd qdVar = (qd) obj;
        Pair pair2 = this.f192162e;
        if (pair2 == null && qdVar.f192162e == null) {
            return true;
        }
        if (pair2 == null || (pair = qdVar.f192162e) == null || pair2.first != pair.first || this.f192163f != qdVar.f192163f) {
            return false;
        }
        return TextUtils.equals((CharSequence) pair2.second, (CharSequence) pair.second);
    }
}

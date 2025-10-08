package com.tencent.mm.plugin.finder.uniComments;

import android.app.Dialog;
import android.content.Context;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;
import tw4.u7;

/* loaded from: classes2.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f122573d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fm2.d f122574e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f122575f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(o0 o0Var, fm2.d dVar, Context context) {
        super(0);
        this.f122573d = o0Var;
        this.f122574e = dVar;
        this.f122575f = context;
    }

    @Override // di5.a
    public Object invoke() {
        o0 o0Var = this.f122573d;
        Dialog dialog = o0Var.F;
        if (dialog != null) {
            dialog.dismiss();
        }
        fm2.d dVar = this.f122574e;
        if (dVar.f231773d.J0() != 0) {
            Iterator it = o0Var.f122550h.f122566a.iterator();
            while (it.hasNext()) {
                fm2.d dVar2 = (fm2.d) it.next();
                if (dVar2.f231773d.y0() == dVar.f231773d.J0()) {
                    dVar2.f231773d.D0().setExpandCommentCount(r7.E0() - 1);
                    if (dVar2.f231773d.E0() < 0) {
                        dVar2.f231773d.D0().setExpandCommentCount(0);
                    }
                    LinkedList linkedListF0 = dVar2.f231773d.F0();
                    if (linkedListF0 != null) {
                        ah0.v.c0(linkedListF0, new o(dVar));
                    }
                }
            }
        }
        g gVar = o0Var.f122555p;
        if (gVar != null) {
            gVar.a(dVar.f231773d.y0(), dVar.f231773d.field_localCommentId, false);
        }
        if (dVar.f231773d.J0() == 0) {
            em2.a aVar = o0Var.f122552m;
            if (aVar == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            if (dVar.f231773d.E0() > 0) {
                int iE0 = dVar.f231773d.E0();
                int i16 = aVar.f222076d;
                if (iE0 <= i16) {
                    aVar.f222076d = i16 - dVar.f231773d.E0();
                }
            }
            aVar.f222076d--;
        }
        dVar.f231773d.y0();
        u7.makeText(this.f122575f, R.string.cst, 0).show();
        return oh5.f0.f319900a;
    }
}

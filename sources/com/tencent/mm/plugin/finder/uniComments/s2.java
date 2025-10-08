package com.tencent.mm.plugin.finder.uniComments;

import android.app.Dialog;
import android.content.Context;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;
import tw4.u7;

/* loaded from: classes2.dex */
public final class s2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q3 f122628d;

    /* renamed from: e */
    public final /* synthetic */ fm2.i f122629e;

    /* renamed from: f */
    public final /* synthetic */ Context f122630f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s2(q3 q3Var, fm2.i iVar, Context context) {
        super(0);
        this.f122628d = q3Var;
        this.f122629e = iVar;
        this.f122630f = context;
    }

    @Override // di5.a
    public Object invoke() {
        q3 q3Var = this.f122628d;
        Dialog dialog = q3Var.D;
        if (dialog != null) {
            dialog.dismiss();
        }
        fm2.i iVar = this.f122629e;
        if (iVar.f231789d.Q0() != 0) {
            Iterator it = q3Var.f122593f.f122584a.iterator();
            while (it.hasNext()) {
                fm2.i iVar2 = (fm2.i) it.next();
                if (iVar2.f231789d.y0() == iVar.f231789d.Q0()) {
                    iVar2.f231789d.D0().setExpandCommentCount(r7.G0() - 1);
                    if (iVar2.f231789d.G0() < 0) {
                        iVar2.f231789d.D0().setExpandCommentCount(0);
                    }
                    LinkedList linkedListJ0 = iVar2.f231789d.J0();
                    if (linkedListJ0 != null) {
                        ah0.v.c0(linkedListJ0, new r2(iVar));
                    }
                }
            }
        }
        j2 j2Var = q3Var.f122598n;
        if (j2Var != null) {
            j2Var.a(iVar.f231789d.y0(), iVar.f231789d.field_localCommentId, false);
        }
        if (iVar.f231789d.Q0() == 0) {
            em2.b bVar = q3Var.f122595h;
            if (bVar == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            if (iVar.f231789d.G0() > 0) {
                int iG0 = iVar.f231789d.G0();
                int i16 = bVar.f222082c;
                if (iG0 <= i16) {
                    bVar.f222082c = i16 - iVar.f231789d.G0();
                }
            }
            bVar.f222082c--;
        }
        iVar.f231789d.y0();
        u7.makeText(this.f122630f, R.string.cst, 0).show();
        q3Var.x();
        return oh5.f0.f319900a;
    }
}

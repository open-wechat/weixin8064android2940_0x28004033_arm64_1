package fb3;

import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import db3.c0;
import f74.u4;
import gf5.d10;
import gf5.fz;
import gf5.kb0;
import gf5.sy;
import kotlin.jvm.internal.o;
import vj.b9;
import wk5.q0;
import wq4.i72;
import xa3.u;

@cv4.b
/* loaded from: classes9.dex */
public final class e extends w implements b9 {
    public String aa(kb0 tingItem) {
        sy syVarG;
        sy syVarG2;
        sy syVarG3;
        String tid;
        d10 d10VarJ;
        d10 d10VarJ2;
        d10 d10VarJ3;
        d10 d10VarJ4;
        d10 d10VarJ5;
        d10 d10VarJ6;
        o.g(tingItem, "tingItem");
        i72 i72Var = new i72();
        i72Var.set(0, tingItem.d().getTitle());
        i72Var.set(1, tingItem.d().c());
        i72Var.set(2, u4.m(tingItem));
        i72Var.set(4, u4.n(tingItem));
        i72Var.set(3, u4.a(tingItem));
        i72Var.set(5, tingItem.d().getListenId());
        fz fzVarD = tingItem.d();
        String strB = null;
        i72Var.set(6, (fzVarD == null || (d10VarJ6 = fzVarD.j()) == null) ? null : d10VarJ6.g());
        fz fzVarD2 = tingItem.d();
        i72Var.set(7, (fzVarD2 == null || (d10VarJ5 = fzVarD2.j()) == null) ? null : d10VarJ5.b());
        i72Var.set(8, tingItem.d().f());
        fz fzVarD3 = tingItem.d();
        i72Var.set(9, (fzVarD3 == null || (d10VarJ4 = fzVarD3.j()) == null) ? null : d10VarJ4.e());
        fz fzVarD4 = tingItem.d();
        i72Var.set(13, (fzVarD4 == null || (d10VarJ3 = fzVarD4.j()) == null) ? null : d10VarJ3.f());
        fz fzVarD5 = tingItem.d();
        i72Var.set(12, (fzVarD5 == null || (d10VarJ2 = fzVarD5.j()) == null) ? null : d10VarJ2.d());
        i72Var.set(14, Integer.valueOf(u4.e(tingItem)));
        fz fzVarD6 = tingItem.d();
        i72Var.set(18, (fzVarD6 == null || (d10VarJ = fzVarD6.j()) == null) ? null : d10VarJ.j());
        u uVar = new u();
        uVar.f421979p = 1;
        uVar.f421968e = tingItem.d().f();
        try {
            fz fzVarD7 = tingItem.d();
            uVar.f421966c = (fzVarD7 == null || (syVarG3 = fzVarD7.g()) == null || (tid = syVarG3.getTid()) == null) ? null : Long.valueOf(q0.c(tid));
        } catch (NumberFormatException unused) {
            StringBuilder sb6 = new StringBuilder("parse failed:");
            fz fzVarD8 = tingItem.d();
            sb6.append((fzVarD8 == null || (syVarG = fzVarD8.g()) == null) ? null : syVarG.getTid());
            m2.s("MicroMsg.TingMvServicesImpl", sb6.toString(), null);
        }
        fz fzVarD9 = tingItem.d();
        if (fzVarD9 != null && (syVarG2 = fzVarD9.g()) != null) {
            strB = syVarG2.b();
        }
        uVar.f421967d = strB;
        return c0.a(i72Var, uVar);
    }
}

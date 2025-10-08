package com.tencent.mm.ui.chatting.adapter;

import android.util.SparseArray;
import aw0.b3;
import aw0.t2;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import gb0.i1;
import hb0.p0;
import hb0.q0;
import hb0.s0;
import hb0.v0;
import rd5.t0;
import vz4.c3;
import vz4.v2;

/* loaded from: classes3.dex */
public final class h implements s0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f186774d;

    public h(k kVar) {
        this.f186774d = kVar;
    }

    @Override // hb0.s0
    public final void l(p0 p0Var) {
        int i16;
        int i17;
        int i18;
        boolean z16 = false;
        if (p0Var != null && (i16 = p0Var.f260403c) != 3 && (i16 == 2 || i16 == -1 || i16 == 1)) {
            m2.j("MicroMsg.ChattingDataAdapterV3", "updateStatus, notifyInfo: " + p0Var.f260402b, null);
            SparseArray sparseArray = c3.f387618m;
            if (p0Var.f260402b == q0.UPDATE) {
                String str = p0Var.f260401a;
                String strSubstring = (str == null || !str.contains(oa.b.ORIGIN)) ? str : str.substring(0, str.indexOf(oa.b.ORIGIN));
                ((i1) ((v0) n0.c(v0.class))).getClass();
                t2 t2VarG = b3.g(strSubstring);
                if (t2VarG == null) {
                    m2.s("MicroMsg.VideoItemHolder", "update status, filename %s, videoInfo not found", str);
                } else {
                    t64.k kVarA = com.tencent.mm.ui.chatting.gallery.k.f189055a.a(t2VarG.f9977n);
                    com.tencent.mm.ui.chatting.gallery.o oVar = com.tencent.mm.ui.chatting.gallery.o.f189202a;
                    t64.k kVar = (t64.k) com.tencent.mm.ui.chatting.gallery.o.f189203b.get(Long.valueOf(t2VarG.f9977n));
                    v0 v0Var = (v0) n0.c(v0.class);
                    String str2 = t2VarG.S;
                    ((i1) v0Var).getClass();
                    t2 t2VarG2 = b3.g(str2);
                    if (c3.b() ? (i17 = t2VarG.f9972i) == 104 || i17 == 103 || i17 == 112 || i17 == 120 || i17 == 121 || i17 == 122 || i17 == 199 || kVarA != null : (i18 = t2VarG.f9972i) == 112 || i18 == 104 || i18 == 103 || kVarA != null) {
                        x3.h(new v2(t2VarG, t2VarG2, kVarA, kVar));
                        z16 = true;
                    }
                }
            }
            ((t0) t0.f344539d).g(new f(p0Var, this.f186774d));
        }
        if (z16) {
            return;
        }
        x3.h(new g(this.f186774d));
    }
}

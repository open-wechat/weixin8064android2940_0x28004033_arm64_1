package com.tencent.mm.ui.chatting.adapter;

import aw0.b3;
import aw0.t2;
import bv4.n0;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import gb0.i1;
import hb0.v0;
import p53.t0;
import rn0.g1;

/* loaded from: classes7.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    public String f186810a;

    /* renamed from: b, reason: collision with root package name */
    public final i8 f186811b;

    /* renamed from: c, reason: collision with root package name */
    public final int f186812c;

    /* renamed from: d, reason: collision with root package name */
    public final long f186813d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f186814e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f186815f;

    /* renamed from: g, reason: collision with root package name */
    public final v f186816g;

    public w(i8 i8Var) {
        String str;
        com.tencent.mm.pluginsdk.model.app.d dVarO0;
        g1 g1Var;
        this.f186812c = 0;
        this.f186815f = false;
        v vVar = new v(this);
        this.f186816g = vVar;
        this.f186811b = i8Var;
        String str2 = null;
        String strLb = "";
        if (i8Var == null) {
            m2.e("MicroMsg.MediaHistoryGalleryAdapter", "[getImagePath] msg is null !", null);
        } else {
            if (i8Var.isVideo() || i8Var.X2()) {
                this.f186814e = true;
                strLb = ((y40.b) ((t0) n0.c(t0.class))).lb(i8Var, i8Var.I0(), false);
                v0 v0Var = (v0) n0.c(v0.class);
                String strI0 = i8Var.I0();
                ((i1) v0Var).getClass();
                t2 t2VarG = b3.g(strI0);
                if (t2VarG != null) {
                    vVar.f186809a = x8.u(t2VarG.f9976m);
                }
                rn0.q.u(i8Var.X1());
            } else if (i8Var.P2()) {
                this.f186815f = true;
                rn0.q qVarU = rn0.q.u(i8Var.j());
                if (qVarU != null) {
                    strLb = qVarU.f347499y;
                    rn0.f fVar = (rn0.f) qVarU.x(rn0.f.class);
                    if (fVar != null && (g1Var = fVar.f347265l) != null) {
                        vVar.f186809a = x8.u(g1Var.f399819i);
                    }
                }
            } else {
                ((c30.i) ((d30.c0) n0.c(d30.c0.class))).getClass();
                strLb = c2.ya().p3(i8Var, i8Var.I0(), false);
                if (!x8.K0(strLb) && !strLb.endsWith("hd") && w6.k(strLb.concat("hd"))) {
                    strLb = strLb.concat("hd");
                }
            }
            if (i8Var.r2()) {
                rn0.q qVarU2 = rn0.q.u(i8Var.j());
                if (qVarU2 != null && (str = qVarU2.f347459o) != null && str.length() > 0 && (dVarO0 = l5.aa().O0(qVarU2.f347459o)) != null) {
                    str2 = dVarO0.field_fileFullPath;
                }
                if (str2 != null) {
                    strLb = str2;
                }
            }
        }
        this.f186810a = strLb;
        this.f186813d = i8Var.getCreateTime();
    }

    public boolean equals(Object obj) {
        i8 i8Var = this.f186811b;
        return (i8Var == null || !(obj instanceof i8) || obj == null) ? super.equals(obj) : i8Var.getMsgId() == ((i8) obj).getMsgId();
    }

    public w(long j16) {
        this.f186812c = 0;
        this.f186815f = false;
        this.f186816g = new v(this);
        this.f186813d = j16;
        this.f186812c = Integer.MAX_VALUE;
    }
}

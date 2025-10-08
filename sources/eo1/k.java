package eo1;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.choosemsgfile.compat.MsgFile;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.modelimage.e0;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.gallery.w1;
import com.tencent.mm.vfs.w6;
import d30.c0;
import ln.o;
import nt1.z;
import p53.k1;
import qt1.u;

/* loaded from: classes3.dex */
public class k extends d {

    /* renamed from: m, reason: collision with root package name */
    public i8 f222473m;

    /* renamed from: n, reason: collision with root package name */
    public e0 f222474n;

    @Override // eo1.d
    public boolean d() {
        if (this.f222473m.getType() == 268435505) {
            o oVar = (o) n0.c(o.class);
            i8 i8Var = this.f222473m;
            ((fx4.g) oVar).getClass();
            if (w6.k(com.tencent.mm.ui.chatting.gallery.n0.s(i8Var))) {
                fo1.a aVar = this.f222458d;
                if (aVar instanceof fo1.b) {
                    j((fo1.b) aVar);
                } else {
                    m2.e("MicroMsg.MsgFileWorker_Image", "mMsgItem isn't AppMsgImageMsgItem, err", null);
                    a();
                }
                return true;
            }
        } else if (this.f222474n.k()) {
            o oVar2 = (o) n0.c(o.class);
            i8 i8Var2 = this.f222473m;
            e0 e0Var = this.f222474n;
            ((fx4.g) oVar2).getClass();
            String strX = w1.x(i8Var2, e0Var, false);
            if (!x8.K0(strX)) {
                k(strX);
                return true;
            }
        }
        return false;
    }

    @Override // eo1.d
    public boolean e() {
        i8 i8Var;
        fo1.a aVar = this.f222458d;
        if (aVar == null || (i8Var = aVar.f232274b) == null) {
            m2.e("MicroMsg.MsgFileWorker_Image", "mMsgInfo is null, return", null);
            a();
            return false;
        }
        this.f222473m = i8Var;
        if (i8Var.C2()) {
            m2.e("MicroMsg.MsgFileWorker_Image", "mMsgInfo:%s is clean, return", this.f222473m);
            return false;
        }
        o oVar = (o) n0.c(o.class);
        i8 i8Var2 = this.f222473m;
        ((fx4.g) oVar).getClass();
        if (!com.tencent.mm.ui.chatting.gallery.n0.K(i8Var2)) {
            m2.e("MicroMsg.MsgFileWorker_Image", "mMsgInfo is not img msg, return", null);
            return false;
        }
        if (this.f222473m.getType() == 268435505) {
            return true;
        }
        o oVar2 = (o) n0.c(o.class);
        i8 i8Var3 = this.f222473m;
        ((fx4.g) oVar2).getClass();
        e0 e0VarV = w1.v(i8Var3);
        this.f222474n = e0VarV;
        if (e0VarV != null) {
            return true;
        }
        m2.e("MicroMsg.MsgFileWorker_Image", "mImgInfo is null, return", null);
        return false;
    }

    @Override // eo1.d
    public void g() {
        if (this.f222473m.getType() != 268435505) {
            ((c30.i) ((c0) n0.c(c0.class))).getClass();
            m2.j("MicroMsg.MsgFileWorker_Image", "isOk:%b", Boolean.valueOf(c2.ga().c(this.f222474n.f66876a, k1.a(this.f222473m), 0, Long.valueOf(this.f222473m.getMsgId()), R.drawable.bzt, new j(this))));
            return;
        }
        o oVar = (o) n0.c(o.class);
        i8 i8Var = this.f222473m;
        i iVar = new i(this);
        fx4.g gVar = (fx4.g) oVar;
        gVar.getClass();
        t0.d(i8Var, new fx4.e(gVar, iVar));
    }

    public final void j(fo1.b bVar) {
        MsgFile msgFile = new MsgFile();
        msgFile.f61674d = bVar.e();
        o oVar = (o) n0.c(o.class);
        i8 i8Var = this.f222473m;
        ((fx4.g) oVar).getClass();
        msgFile.f61675e = com.tencent.mm.ui.chatting.gallery.n0.s(i8Var);
        msgFile.f61676f = bVar.d() + "." + msgFile.f61679i;
        msgFile.f61678h = "image";
        msgFile.f61679i = bVar.c();
        msgFile.f61677g = bVar.g();
        c(msgFile);
    }

    public final void k(String str) {
        int iLastIndexOf;
        if (y1.g(str)) {
            str = ((z) ((u) n0.c(u.class))).da(str, 1);
        }
        MsgFile msgFile = new MsgFile();
        msgFile.f61674d = (int) w6.l(str);
        msgFile.f61675e = str;
        String str2 = this.f222474n.f66880e;
        msgFile.f61676f = str2;
        msgFile.f61678h = "image";
        u2 u2Var = go1.d.f254804a;
        String strSubstring = "";
        if (!x8.K0(str2) && (iLastIndexOf = str2.lastIndexOf(".")) >= 0) {
            strSubstring = str2.substring(iLastIndexOf + 1);
        }
        msgFile.f61679i = strSubstring;
        msgFile.f61677g = this.f222474n.f66890o;
        c(msgFile);
    }
}

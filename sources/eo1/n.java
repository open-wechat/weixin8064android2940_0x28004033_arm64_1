package eo1;

import android.os.Looper;
import aw0.b3;
import aw0.h3;
import aw0.t2;
import bv4.n0;
import com.tencent.mm.choosemsgfile.compat.MsgFile;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import gb0.g1;
import gb0.i1;
import hb0.o0;
import hb0.v0;
import ln.o;
import p53.t0;
import v55.w;
import wy4.p;

/* loaded from: classes3.dex */
public class n extends d {

    /* renamed from: m, reason: collision with root package name */
    public i8 f222477m;

    /* renamed from: n, reason: collision with root package name */
    public t2 f222478n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f222479o;

    @Override // eo1.d
    public boolean d() {
        fo1.a aVar = this.f222458d;
        if (aVar.a().f254802c) {
            h3 h3VarD = h3.f9767h.d(this.f222478n.g());
            if (h3VarD != null && !x8.K0(h3VarD.f9773d)) {
                m2.j("MicroMsg.MsgFileWorker_Video", "no origin video cdn url", null);
                String str = this.f222478n.S;
                if (x8.K0(str)) {
                    this.f222479o = true;
                    return false;
                }
                ((i1) ((v0) n0.c(v0.class))).getClass();
                t2 t2VarG = b3.g(str);
                if (t2VarG == null) {
                    this.f222479o = true;
                    return false;
                }
                String strCb = ((y40.b) ((t0) n0.c(t0.class))).cb(this.f222477m, w.f378990r, str, false);
                if (!w6.k(strCb)) {
                    this.f222479o = true;
                    return false;
                }
                if (w6.l(strCb) != t2VarG.f9969f) {
                    this.f222479o = true;
                    return false;
                }
                j(t2VarG, strCb);
                this.f222479o = true;
                return true;
            }
            this.f222479o = false;
            m2.s("MicroMsg.MsgFileWorker_Video", "%s no origin video cdn url", aVar);
        } else {
            this.f222479o = false;
        }
        if (this.f222478n.i()) {
            t0 t0Var = (t0) n0.c(t0.class);
            i8 i8Var = this.f222477m;
            String strCb2 = ((y40.b) t0Var).cb(i8Var, w.f378991s, i8Var.I0(), false);
            if (w6.k(strCb2)) {
                j(this.f222478n, strCb2);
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
            m2.e("MicroMsg.MsgFileWorker_Video", "mMsgInfo is null, return", null);
            return false;
        }
        this.f222477m = i8Var;
        if (i8Var.C2()) {
            m2.e("MicroMsg.MsgFileWorker_Video", "mMsgInfo:%s is clean, return", this.f222477m);
            return false;
        }
        o oVar = (o) n0.c(o.class);
        i8 i8Var2 = this.f222477m;
        ((fx4.g) oVar).getClass();
        if (!com.tencent.mm.ui.chatting.gallery.n0.O(i8Var2)) {
            m2.e("MicroMsg.MsgFileWorker_Video", "mMsgInfo:%s is not video, return", this.f222477m);
            return false;
        }
        v0 v0Var = (v0) n0.c(v0.class);
        String strI0 = this.f222477m.I0();
        ((i1) v0Var).getClass();
        t2 t2VarG = b3.g(strI0);
        this.f222478n = t2VarG;
        if (t2VarG == null) {
            m2.e("MicroMsg.MsgFileWorker_Video", "mMsgInfo:%s videoInfo is null, return", this.f222477m);
            return false;
        }
        if (t2VarG.f9972i != 198) {
            return true;
        }
        m2.e("MicroMsg.MsgFileWorker_Video", "mMsgInfo:%s videoInfo is invalid, return", this.f222477m);
        return false;
    }

    @Override // eo1.d
    public void g() {
        t2 t2VarG;
        if (!this.f222479o) {
            ((g1) ((o0) n0.c(o0.class))).getClass();
            aw0.m2.ya().b(new m(this), Looper.getMainLooper());
            if (this.f222478n.j()) {
                m2.j("MicroMsg.MsgFileWorker_Video", "start complete online video", null);
                v0 v0Var = (v0) n0.c(v0.class);
                String strI0 = this.f222477m.I0();
                ((i1) v0Var).getClass();
                b3.L(strI0);
                return;
            }
            m2.j("MicroMsg.MsgFileWorker_Video", "start complete offline video", null);
            v0 v0Var2 = (v0) n0.c(v0.class);
            String strI02 = this.f222477m.I0();
            ((i1) v0Var2).getClass();
            b3.G(strI02, 10);
            v0 v0Var3 = (v0) n0.c(v0.class);
            String strI03 = this.f222477m.I0();
            ((i1) v0Var3).getClass();
            b3.M(strI03);
            return;
        }
        o oVar = (o) n0.c(o.class);
        i8 i8Var = this.f222477m;
        l lVar = new l(this);
        fx4.g gVar = (fx4.g) oVar;
        gVar.getClass();
        if (com.tencent.mm.ui.chatting.gallery.n0.O(i8Var)) {
            v0 v0Var4 = (v0) n0.c(v0.class);
            String strI04 = i8Var.I0();
            ((i1) v0Var4).getClass();
            t2VarG = b3.g(strI04);
        } else {
            t2VarG = null;
        }
        if (t2VarG == null) {
            m2.j("MicroMsg.ChooseMsgFileCompat", "no video info for download origin video", null);
            return;
        }
        h3 h3VarD = h3.f9767h.d(t2VarG.g());
        if (h3VarD == null || x8.K0(h3VarD.f9773d)) {
            m2.j("MicroMsg.ChooseMsgFileCompat", "no origin video cdn url", null);
            return;
        }
        com.tencent.mm.ui.chatting.gallery.g gVar2 = new com.tencent.mm.ui.chatting.gallery.g(i8Var, t2VarG, new c74.c(System.currentTimeMillis()), h3VarD);
        com.tencent.mm.ui.chatting.gallery.f fVar = new com.tencent.mm.ui.chatting.gallery.f(i8Var, t2VarG.d(), true);
        t64.k kVar = new t64.k(gVar2);
        kVar.b(fVar);
        kVar.f361790l = new fx4.f(gVar, i8Var, lVar);
        boolean zO = kVar.o();
        m2.j("MicroMsg.ChooseMsgFileCompat", "downloadRawVideo msgId:%d start:%b", Long.valueOf(i8Var.getMsgId()), Boolean.valueOf(zO));
        if (!zO) {
            lVar.a(-1, "", "");
            return;
        }
        com.tencent.mm.ui.chatting.gallery.k kVar2 = com.tencent.mm.ui.chatting.gallery.k.f189055a;
        com.tencent.mm.ui.chatting.gallery.k.f189056b.put(Long.valueOf(i8Var.getMsgId()), kVar);
        kVar.f361800v = com.tencent.mm.ui.chatting.gallery.j.f189042d;
        new p(i8Var, t2VarG.d(), false, 4).f418201f = System.currentTimeMillis();
    }

    public final void j(t2 t2Var, String str) {
        int iLastIndexOf;
        MsgFile msgFile = new MsgFile();
        msgFile.f61674d = (int) w6.l(str);
        msgFile.f61675e = str;
        if (this.f222458d.a().f254802c) {
            ((dp4.m) n0.c(dp4.m.class)).getClass();
            msgFile.f61679i = "mp4";
        } else {
            String str2 = msgFile.f61675e;
            u2 u2Var = go1.d.f254804a;
            String strSubstring = "";
            if (!x8.K0(str2) && (iLastIndexOf = str2.lastIndexOf(".")) >= 0) {
                strSubstring = str2.substring(iLastIndexOf + 1);
            }
            msgFile.f61679i = strSubstring;
        }
        msgFile.f61678h = "video";
        msgFile.f61676f = t2Var.d() + "." + msgFile.f61679i;
        msgFile.f61677g = t2Var.f9973j;
        c(msgFile);
    }
}

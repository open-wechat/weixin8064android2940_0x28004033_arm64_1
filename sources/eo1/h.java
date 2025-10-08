package eo1;

import bv4.n0;
import com.tencent.mm.choosemsgfile.compat.MsgFile;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import ln.o;
import nt0.n8;
import rn0.q;

/* loaded from: classes3.dex */
public class h extends d {

    /* renamed from: m, reason: collision with root package name */
    public i8 f222467m;

    /* renamed from: n, reason: collision with root package name */
    public long f222468n;

    /* renamed from: o, reason: collision with root package name */
    public String f222469o;

    /* renamed from: p, reason: collision with root package name */
    public c65.a f222470p;

    @Override // eo1.d
    public boolean d() {
        o oVar = (o) n0.c(o.class);
        String str = this.f222469o;
        long j16 = this.f222468n;
        String strV0 = this.f222467m.V0();
        ((fx4.g) oVar).getClass();
        com.tencent.mm.pluginsdk.model.app.d dVarF = t0.f(str, j16, strV0);
        o oVar2 = (o) n0.c(o.class);
        i8 i8Var = this.f222467m;
        ((fx4.g) oVar2).getClass();
        if (!t0.u(i8Var, dVarF)) {
            return false;
        }
        MsgFile msgFile = new MsgFile();
        fo1.a aVar = this.f222458d;
        msgFile.f61674d = aVar.e();
        msgFile.f61675e = dVarF.field_fileFullPath;
        msgFile.f61676f = aVar.d();
        msgFile.f61678h = "file";
        msgFile.f61679i = aVar.c();
        msgFile.f61677g = aVar.g() / 1000;
        c(msgFile);
        return true;
    }

    @Override // eo1.d, c65.a
    public void dead() {
        m2.j("MicroMsg.MsgFileWorker_File", "dead", null);
        c65.a aVar = this.f222470p;
        if (aVar != null) {
            aVar.dead();
        }
    }

    @Override // eo1.d
    public boolean e() {
        i8 i8Var;
        m2.j("MicroMsg.MsgFileWorker_File", "start %s", this);
        fo1.a aVar = this.f222458d;
        if (aVar == null || (i8Var = aVar.f232274b) == null) {
            m2.e("MicroMsg.MsgFileWorker_File", "mMsgInfo is null, err", null);
            return false;
        }
        this.f222467m = i8Var;
        this.f222468n = i8Var.getMsgId();
        q qVarU = q.u(this.f222467m.j());
        if (qVarU == null) {
            m2.e("MicroMsg.MsgFileWorker_File", "parse msgContent error, %s", this.f222467m.j());
            return false;
        }
        if (x8.K0(qVarU.f347459o) && !x8.K0(qVarU.K)) {
            m2.e("MicroMsg.MsgFileWorker_File", "msgContent format error, %s", this.f222467m.j());
            qVarU.f347459o = "" + qVarU.K.hashCode();
        }
        String str = qVarU.f347459o;
        this.f222469o = str;
        if (!x8.K0(str)) {
            return true;
        }
        m2.e("MicroMsg.MsgFileWorker_File", "MediaId is null, err return", null);
        return false;
    }

    @Override // eo1.d
    public void g() {
        o oVar = (o) n0.c(o.class);
        String str = this.f222469o;
        i8 i8Var = this.f222467m;
        g gVar = new g(this);
        fx4.g gVar2 = (fx4.g) oVar;
        gVar2.getClass();
        boolean z16 = false;
        if (x8.K0(str) || i8Var == null) {
            m2.e("MicroMsg.ChooseMsgFileCompat", "mediaId:%s or msg is null, err", str);
        } else {
            fx4.a aVar = new fx4.a(gVar2, str, gVar);
            n8.e().a(728, aVar);
            if (!(!t0.Q(str, i8Var))) {
                gVar.a(0, "");
                n8.e().s(728, aVar);
            }
            z16 = true;
        }
        m2.j("MicroMsg.MsgFileWorker_File", "initOk:%b", Boolean.valueOf(z16));
        if (z16) {
            return;
        }
        m2.j("MicroMsg.MsgFileWorker_File", "initOk fail", null);
        a();
    }
}

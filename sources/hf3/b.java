package hf3;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelbase.v0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.model.app.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.vfs.r6;
import com.tencent.thumbplayer.api.TPOptionalID;
import cs.q0;
import hs.a0;
import jp1.s;
import kotlin.jvm.internal.o;
import nt0.g9;
import nt0.kc;
import oh3.l0;
import r53.i3;
import rg0.j1;
import rn0.q;
import vr.x1;
import we3.n;

/* loaded from: classes7.dex */
public final class b extends i implements u0, v0 {

    /* renamed from: h, reason: collision with root package name */
    public com.tencent.mm.pluginsdk.model.app.d f261254h;

    /* renamed from: i, reason: collision with root package name */
    public l0 f261255i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(jf3.a msgDbItem) {
        super(msgDbItem);
        o.g(msgDbItem, "msgDbItem");
    }

    @Override // com.tencent.mm.modelbase.v0
    public void S(long j16, long j17, n1 n1Var) {
        jf3.a aVar = this.f261272e;
        m2.j("MicroMsg.C2CFileMsgTask", "c2c file pre download onSceneProgressEnd msgSvrId:%s, msgId:%s, totalLen:%s, offset:%s", aVar.J0(), Long.valueOf(aVar.getMsgId()), Long.valueOf(j17), Long.valueOf(j16));
        this.f261274g = j16;
        f();
    }

    @Override // hf3.a
    public void a(int i16) {
        l0 l0Var = this.f261255i;
        if (l0Var != null) {
            l0Var.P(null);
            j1.d().d(this.f261255i);
            i.e(this, i16, 0, 2, null);
            j1.d().s(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, this);
            m2.j("MicroMsg.C2CFileMsgTask", "c2c pre download file task cancel: msgSvrId:" + this.f261273f + ", msgId:" + this.f261272e.getMsgId(), null);
        }
    }

    @Override // hf3.a
    public void c() {
        k8 k8VarKa = ((u1) ((i3) j1.s(i3.class))).Ka();
        jf3.a aVar = this.f261272e;
        String strF0 = aVar.F0();
        long j16 = this.f261273f;
        i8 i8VarH2 = k8VarKa.H2(strF0, j16);
        if (i8VarH2.getMsgId() <= 0) {
            m2.j("MicroMsg.C2CFileMsgTask", "msg delete, msgId:" + aVar.getMsgId() + ", msgSvrId:" + j16, null);
            i.e(this, 4, 0, 2, null);
            return;
        }
        q qVarU = q.u((d3.E4(i8VarH2.V0()) && i8VarH2.J0() == 0) ? g9.u(i8VarH2.j()) : i8VarH2.j());
        if (qVarU == null) {
            m2.j("MicroMsg.C2CFileMsgTask", "appMsgContent is null", null);
            i.e(this, 4, 0, 2, null);
            return;
        }
        if (qVarU.f347435i != 6) {
            m2.j("MicroMsg.C2CFileMsgTask", "appMsg type not support pre download", null);
            i.e(this, 4, 0, 2, null);
            return;
        }
        com.tencent.mm.pluginsdk.model.app.d dVarR0 = ((com.tencent.mm.pluginsdk.model.app.e) ((q0) ((ds.q0) n0.c(ds.q0.class))).aa()).R0(i8VarH2.getMsgId(), i8VarH2.V0());
        this.f261254h = dVarR0;
        if (dVarR0 == null) {
            com.tencent.mm.pluginsdk.model.app.d dVar = new com.tencent.mm.pluginsdk.model.app.d();
            this.f261254h = dVar;
            a0 a0Var = (a0) n0.c(a0.class);
            String title = qVarU.f347423f;
            o.f(title, "title");
            String fileext = qVarU.f347455n;
            o.f(fileext, "fileext");
            dVar.field_fileFullPath = ((ww.h) a0Var).Ka(title, fileext);
            com.tencent.mm.pluginsdk.model.app.d dVar2 = this.f261254h;
            if (dVar2 != null) {
                dVar2.field_appId = qVarU.f347415d;
            }
            if (dVar2 != null) {
                dVar2.field_sdkVer = qVarU.f347419e;
            }
            if (dVar2 != null) {
                dVar2.field_mediaSvrId = qVarU.f347459o;
            }
            if (dVar2 != null) {
                dVar2.field_totalLen = qVarU.f347447l;
            }
            if (dVar2 != null) {
                ((a3) ((x1) n0.c(x1.class))).aa(false);
                dVar2.field_status = 101;
            }
            com.tencent.mm.pluginsdk.model.app.d dVar3 = this.f261254h;
            if (dVar3 != null) {
                dVar3.field_isUpload = false;
            }
            if (dVar3 != null) {
                dVar3.field_createTime = kc.a();
            }
            com.tencent.mm.pluginsdk.model.app.d dVar4 = this.f261254h;
            if (dVar4 != null) {
                dVar4.field_lastModifyTime = kc.e();
            }
            com.tencent.mm.pluginsdk.model.app.d dVar5 = this.f261254h;
            if (dVar5 != null) {
                dVar5.field_msgInfoId = i8VarH2.getMsgId();
            }
            com.tencent.mm.pluginsdk.model.app.d dVar6 = this.f261254h;
            if (dVar6 != null) {
                dVar6.field_msgInfoTalker = i8VarH2.V0();
            }
            com.tencent.mm.pluginsdk.model.app.d dVar7 = this.f261254h;
            if (dVar7 != null) {
                dVar7.field_netTimes = 0L;
            }
            if (dVar7 != null) {
                dVar7.field_type = qVarU.f347479t;
            }
            ((com.tencent.mm.pluginsdk.model.app.e) ((q0) ((ds.q0) n0.c(ds.q0.class))).aa()).insert(this.f261254h);
        } else {
            StringBuilder sb6 = new StringBuilder("filetype : ");
            com.tencent.mm.pluginsdk.model.app.d dVar8 = this.f261254h;
            sb6.append(dVar8 != null ? Long.valueOf(dVar8.field_status) : null);
            m2.j("MicroMsg.C2CFileMsgTask", sb6.toString(), null);
        }
        com.tencent.mm.pluginsdk.model.app.d dVar9 = this.f261254h;
        if (dVar9 != null) {
            r6 r6Var = new r6(dVar9.field_fileFullPath);
            if (r6Var.m() && r6Var.z() == dVar9.field_totalLen) {
                i.e(this, 5, 0, 2, null);
                return;
            }
        }
        l0 l0Var = new l0(i8VarH2.getMsgId(), i8VarH2.V0(), qVarU.f347459o, this);
        this.f261255i = l0Var;
        if (aVar.E0() == 1) {
            l0Var.f319753y = 1;
        } else {
            l0Var.f319753y = 2;
        }
        j1.d().a(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, this);
        j1.d().g(l0Var);
        n nVar = (n) n0.c(n.class);
        nVar.requireAccountInitialized();
        jf3.b bVar = nVar.A;
        String strJ0 = aVar.J0();
        o.f(strJ0, "getMsgItemId(...)");
        bVar.P3(strJ0, 2);
        StringBuilder sb7 = new StringBuilder("c2c file pre download start, msgId:");
        sb7.append(i8VarH2.getMsgId());
        sb7.append(", msgSvrId:");
        sb7.append(j16);
        sb7.append(", downloadNow:");
        sb7.append(aVar.E0() == 1);
        m2.j("MicroMsg.C2CFileMsgTask", sb7.toString(), null);
        s sVar = (s) n0.c(s.class);
        long j17 = this.f261273f;
        String strF02 = aVar.F0();
        o.f(strF02, "getFromUser(...)");
        ((bf3.e) sVar).ma(4L, j17, strF02, aVar.D0(), aVar.O0(), aVar.E0(), aVar.getCreateTime());
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (o.b(n1Var, this.f261255i)) {
            j1.d().s(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, this);
            jf3.a aVar = this.f261272e;
            if (i16 != 0 || i17 != 0) {
                d(2, i17);
                m2.j("MicroMsg.C2CFileMsgTask", "c2c file pre download failed, msgId:" + aVar.getMsgId() + ", msgSvrId_msgType:" + aVar.J0() + ", errType:" + i16 + ", errCode:" + i17, null);
                return;
            }
            i.e(this, 1, 0, 2, null);
            m2.j("MicroMsg.C2CFileMsgTask", "c2c file pre download end, msgId:" + aVar.getMsgId() + ", msgSvrId_msgType:" + aVar.J0(), null);
            s sVar = (s) n0.c(s.class);
            long j16 = this.f261273f;
            String strF0 = aVar.F0();
            o.f(strF0, "getFromUser(...)");
            ((bf3.e) sVar).ga(4L, j16, strF0, aVar.D0(), aVar.O0(), aVar.E0(), aVar.getCreateTime());
        }
    }
}

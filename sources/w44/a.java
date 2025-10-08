package w44;

import b54.x;
import b64.r;
import bv4.n0;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.protobuf.f;
import com.tencent.mm.sdk.platformtools.m2;
import e64.g;
import e64.h;
import e64.i;
import e64.j;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import ph5.c0;

/* loaded from: classes9.dex */
public final class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final List f388899d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f388900e;

    /* renamed from: f, reason: collision with root package name */
    public u0 f388901f;

    /* renamed from: g, reason: collision with root package name */
    public final o f388902g;

    /* renamed from: h, reason: collision with root package name */
    public final g f388903h;

    /* renamed from: i, reason: collision with root package name */
    public i f388904i;

    public a(List sessionsToNames, boolean z16) {
        kotlin.jvm.internal.o.g(sessionsToNames, "sessionsToNames");
        this.f388899d = sessionsToNames;
        this.f388900e = z16;
        l lVar = new l();
        lVar.f66577d = 5829;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getv6stranger";
        lVar.f66574a = new g();
        lVar.f66575b = new i();
        o oVarA = lVar.a();
        this.f388902g = oVarA;
        f fVar = oVarA.f66620a.f66594a;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.textstatus.proto.GetV6StrangerReq");
        this.f388903h = (g) fVar;
        Iterator it = sessionsToNames.iterator();
        while (it.hasNext()) {
            String str = (String) ((oh5.l) it.next()).f319908e;
            if (str != null) {
                LinkedList linkedList = this.f388903h.f219088d;
                h hVar = new h();
                hVar.f219120d = str;
                linkedList.add(hVar);
            }
        }
        m2.j("MicroMsg.TextStatus.NetSceneGetV6Stranger", "req sessionsToNames:" + this.f388899d + " canTalk:" + this.f388900e, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s dispatcher, u0 callback) {
        kotlin.jvm.internal.o.g(dispatcher, "dispatcher");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f388901f = callback;
        return dispatch(dispatcher, this.f388902g, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5829;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 rr5, byte[] bArr) {
        String string;
        LinkedList linkedList;
        LinkedList linkedList2;
        kotlin.jvm.internal.o.g(rr5, "rr");
        m2.j("MicroMsg.TextStatus.NetSceneGetV6Stranger", "netId %d | errType %d | errCode %d | errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            f fVar = this.f388902g.f66621b.f66604a;
            i iVar = fVar instanceof i ? (i) fVar : null;
            this.f388904i = iVar;
            Object[] objArr = new Object[2];
            objArr[0] = (iVar == null || (linkedList2 = iVar.f219159d) == null) ? null : Integer.valueOf(linkedList2.size());
            i iVar2 = this.f388904i;
            if (iVar2 != null) {
                StringBuilder sb6 = new StringBuilder();
                Iterator it = iVar2.f219159d.iterator();
                int i19 = 0;
                while (it.hasNext()) {
                    j jVar = (j) it.next();
                    sb6.append(i19 + ':' + jVar.f219175d + ' ' + jVar.f219176e);
                    i19++;
                }
                string = sb6.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
            } else {
                string = null;
            }
            objArr[1] = string;
            m2.j("MicroMsg.TextStatus.NetSceneGetV6Stranger", "rsp size %s ret %s", objArr);
            i iVar3 = this.f388904i;
            if (iVar3 != null && (linkedList = iVar3.f219159d) != null) {
                int i26 = 0;
                for (Object obj : linkedList) {
                    int i27 = i26 + 1;
                    if (i26 < 0) {
                        c0.p();
                        throw null;
                    }
                    j jVar2 = (j) obj;
                    if (jVar2.f219175d == 0) {
                        oh5.l lVar = (oh5.l) this.f388899d.get(i26);
                        r rVarDa = ((x) n0.c(x.class)).da((String) lVar.f319907d);
                        if (rVarDa == null) {
                            rVarDa = new r();
                            rVarDa.field_sessionId = (String) lVar.f319907d;
                        }
                        rVarDa.field_nickname = jVar2.f219178g;
                        rVarDa.field_sex = jVar2.f219179h;
                        rVarDa.field_province = jVar2.f219180i;
                        rVarDa.field_city = jVar2.f219181m;
                        rVarDa.field_signature = jVar2.f219182n;
                        rVarDa.field_bigHeadImgUrl = jVar2.f219183o;
                        rVarDa.field_smallHeadImgUrl = jVar2.f219184p;
                        rVarDa.field_textStatusExtInfo = jVar2.f219185q;
                        rVarDa.field_country = jVar2.f219186r;
                        rVarDa.field_userName = jVar2.f219177f;
                        rVarDa.field_textStatusId = jVar2.f219187s;
                        rVarDa.field_block = jVar2.f219188t ? 1 : 0;
                        if (this.f388900e) {
                            rVarDa.field_canTalk = 1;
                        }
                        if (rVarDa.systemRowid == -1) {
                            e54.x.f218689d.s().insert(rVarDa);
                        } else {
                            e54.x.f218689d.s().update(rVarDa, new String[0]);
                        }
                    }
                    i26 = i27;
                }
            }
        }
        u0 u0Var = this.f388901f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}

package o73;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import rg0.j1;

/* loaded from: classes4.dex */
public class u extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f317212d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f317213e;

    public u(o oVar, int i16, long j16, r rVar) {
        this(oVar, i16, j16, "", "");
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f317213e = u0Var;
        return dispatch(sVar, this.f317212d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 5865;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneMultiMediaReport", "onGYNetEnd, errType:%d, errCode:%d", Integer.valueOf(i17), Integer.valueOf(i18));
        this.f317213e.onSceneEnd(i17, i18, str, this);
    }

    public u(o oVar, int i16, long j16, String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new p();
        lVar.f66575b = new q();
        lVar.f66577d = 5865;
        lVar.f66576c = "/cgi-bin/micromsg-bin/mulmediareportcgi";
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f317212d = oVarA;
        p pVar = (p) oVarA.f66620a.f66594a;
        pVar.f317200g = oVar;
        pVar.f317199f = i16;
        pVar.f317198e = j16;
        LinkedList linkedList = new LinkedList();
        pVar.f317201h = linkedList;
        a aVar = new a();
        aVar.f317107d = "MEDIA_REPORT_USE_MMFG";
        b bVar = new b();
        bVar.f317109d = 1;
        bVar.f317110e = 1;
        aVar.f317108e = bVar;
        linkedList.add(aVar);
        pVar.f317197d = j1.b().h();
        LinkedList linkedList2 = pVar.f317201h;
        a aVar2 = new a();
        aVar2.f317107d = "img_phash";
        b bVar2 = new b();
        bVar2.f317109d = 6;
        bVar2.f317115m = str;
        aVar2.f317108e = bVar2;
        linkedList2.add(aVar2);
        LinkedList linkedList3 = pVar.f317201h;
        a aVar3 = new a();
        aVar3.f317107d = "img_pdq_hash";
        b bVar3 = new b();
        bVar3.f317109d = 6;
        bVar3.f317115m = str2;
        aVar3.f317108e = bVar3;
        linkedList3.add(aVar3);
        if (i16 == 2) {
            oVar.f317196z = ((hw.a) ((iw.i) n0.c(iw.i.class))).aa(oVar.f317181h);
            String str3 = oVar.f317181h;
            oVar.f317180g = x8.E1(str3.substring(0, str3.indexOf(64)));
        }
        m2.j("MicroMsg.NetSceneMultiMediaReport", "NetSceneMultiMediaReport init, MediaScene:%s, mediaid:%s, MediaType:%s, MediaSource:%s, to_username:%s, chatromid:%s, sns_url:%s, fileid:%s, filekey:%s, md5:%s, createtime:%s, media_width:%s, media_height:%s, thumb_url:%s, video_len:%s, video_fps:%s, audio_sample_rate:%s, video_codec:%s, audio_codec:%s, qrcode_url\uff1a%s, chatroom_size:%s, uuid:%s, phash:%s pdqhash:%s", Integer.valueOf(i16), Long.valueOf(oVar.f317177d), Integer.valueOf(oVar.f317178e), Integer.valueOf(oVar.f317179f), oVar.f317181h, Long.valueOf(oVar.f317180g), oVar.f317182i, oVar.f317183m, oVar.f317184n, oVar.f317185o, Long.valueOf(oVar.f317186p), Integer.valueOf(oVar.f317187q), Integer.valueOf(oVar.f317188r), oVar.f317189s, Integer.valueOf(oVar.f317190t), Integer.valueOf(oVar.f317191u), Integer.valueOf(oVar.f317192v), oVar.f317193w, oVar.f317194x, oVar.f317195y, Integer.valueOf(oVar.f317196z), oVar.A, str, str2);
    }
}

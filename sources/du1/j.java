package du1;

import bv4.n0;
import com.tencent.mm.autogen.events.EmojiSyncTaskEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import dl.q4;
import java.io.IOException;
import java.util.LinkedList;
import wq4.lf0;
import wq4.mf0;
import wq4.sg6;
import wq4.tg6;

/* loaded from: classes4.dex */
public class j extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f216090d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f216091e;

    /* renamed from: f, reason: collision with root package name */
    public final EmojiInfo f216092f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f216093g = true;

    /* renamed from: h, reason: collision with root package name */
    public final int f216094h;

    /* renamed from: i, reason: collision with root package name */
    public final long f216095i;

    public j(EmojiInfo emojiInfo) {
        this.f216094h = 256;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.f216095i = jCurrentTimeMillis;
        m2.s("MicroMsg.emoji.NetSceneEmojiUpload", "start upload at " + jCurrentTimeMillis, null);
        this.f216092f = emojiInfo;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new lf0();
        lVar.f66575b = new mf0();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmemojiupload";
        lVar.f66577d = 703;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f216090d = oVarA;
        lf0 lf0Var = (lf0) oVarA.f66620a.f66594a;
        sg6 sg6Var = new sg6();
        if (emojiInfo != null) {
            g0.INSTANCE.z(164L, 13L);
            m2.j("MicroMsg.emoji.NetSceneEmojiUpload", "NetSceneEmojiUpload: %s", emojiInfo.getMd5());
            ((gz.g) ((qt1.s) n0.c(qt1.s.class))).da().c().X3(a3.f181960a, emojiInfo);
            sg6Var.f409856d = emojiInfo.getMd5();
            sg6Var.f409858f = emojiInfo.field_size;
            lf0Var.f404016d.add(sg6Var);
            this.f216094h = (emojiInfo.field_size / 8192) * 2;
        }
    }

    public final void K(EmojiInfo emojiInfo, boolean z16) {
        if (emojiInfo == null || x8.K0(emojiInfo.getMd5())) {
            return;
        }
        m2.j("MicroMsg.emoji.NetSceneEmojiUpload", "[cpan] publicEmojiSyncTaskEvent emoji md5:%s success:%b", emojiInfo.getMd5(), Boolean.valueOf(z16));
        EmojiSyncTaskEvent emojiSyncTaskEvent = new EmojiSyncTaskEvent();
        String md52 = emojiInfo.getMd5();
        q4 q4Var = emojiSyncTaskEvent.f51450g;
        q4Var.f213899b = md52;
        q4Var.f213898a = 0;
        q4Var.f213900c = z16;
        emojiSyncTaskEvent.e();
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f216095i;
        m2.s("MicroMsg.emoji.NetSceneEmojiUpload", "finish cost " + jCurrentTimeMillis + " size " + emojiInfo.field_size + " rate " + (emojiInfo.field_size / jCurrentTimeMillis), null);
    }

    public void L() {
        EmojiInfo emojiInfo = this.f216092f;
        emojiInfo.field_start = 0;
        ((gz.g) ((qt1.s) n0.c(qt1.s.class))).da().c().F3(emojiInfo);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) throws IOException {
        int i16;
        int i17;
        byte[] bArrJ0;
        byte[] bArrJ02;
        this.f216091e = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f216090d;
        sg6 sg6Var = (sg6) ((lf0) oVar.f66620a.f66594a).f404016d.get(0);
        boolean z16 = this.f216093g;
        EmojiInfo emojiInfo = this.f216092f;
        if (!z16) {
            if (emojiInfo == null || (i16 = emojiInfo.field_start) == 0) {
                m2.e("MicroMsg.emoji.NetSceneEmojiUpload", "emoji info is null. or start position is 0.", null);
                return -1;
            }
            int i18 = emojiInfo.field_size - i16;
            i17 = i18 <= 8192 ? i18 : 8192;
            if ((emojiInfo.field_reserved4 & 1) == 1) {
                byte[] bArrZ = ((cu1.h) ((gz.g) ((qt1.s) n0.c(qt1.s.class))).aa()).z(emojiInfo);
                if (x8.M0(bArrZ)) {
                    m2.s("MicroMsg.emoji.NetSceneEmojiUpload", "buffer is null.", null);
                    bArrJ0 = new byte[0];
                } else {
                    bArrJ0 = new byte[i17];
                    int length = bArrZ.length;
                    System.arraycopy(bArrZ, emojiInfo.field_start, bArrJ0, 0, i17);
                }
            } else {
                bArrJ0 = emojiInfo.J0(i16, i17);
            }
            if (bArrJ0 == null || bArrJ0.length <= 0) {
                m2.e("MicroMsg.emoji.NetSceneEmojiUpload", "readFromFile is null.", null);
                return -1;
            }
            sg6Var.f409857e = emojiInfo.field_start;
            sg6Var.f409859g = new com.tencent.mm.protobuf.g(bArrJ0, 0, bArrJ0.length);
            m2.j("MicroMsg.emoji.NetSceneEmojiUpload", "buf len:%d, string len:%d", Integer.valueOf(bArrJ0.length), Integer.valueOf(sg6Var.f409859g.f181696a.length));
            int i19 = emojiInfo.field_start;
            int i26 = emojiInfo.field_size;
            return dispatch(sVar, oVar, this);
        }
        String str = sg6Var.f409856d;
        sg6Var.f409857e = 0;
        int i27 = emojiInfo.field_size - 0;
        i17 = i27 <= 8192 ? i27 : 8192;
        if ((emojiInfo.field_reserved4 & 1) == 1) {
            byte[] bArrZ2 = ((cu1.h) ((gz.g) ((qt1.s) n0.c(qt1.s.class))).aa()).z(emojiInfo);
            if (x8.M0(bArrZ2)) {
                m2.s("MicroMsg.emoji.NetSceneEmojiUpload", "buffer is null.", null);
                bArrJ02 = new byte[0];
            } else {
                bArrJ02 = new byte[i17];
                int length2 = bArrZ2.length;
                System.arraycopy(bArrZ2, 0, bArrJ02, 0, i17);
            }
        } else {
            bArrJ02 = emojiInfo.J0(0, i17);
        }
        if (bArrJ02 == null || bArrJ02.length <= 0) {
            m2.e("MicroMsg.emoji.NetSceneEmojiUpload", "readFromFile is null.", null);
            return -1;
        }
        sg6Var.f409857e = 0;
        sg6Var.f409859g = new com.tencent.mm.protobuf.g(bArrJ02, 0, bArrJ02.length);
        Object[] objArr = new Object[4];
        objArr[0] = Integer.valueOf(bArrJ02.length);
        objArr[1] = Integer.valueOf(sg6Var.f409859g.f181696a.length);
        objArr[2] = Integer.valueOf(emojiInfo == null ? -1 : emojiInfo.field_start);
        objArr[3] = Integer.valueOf(emojiInfo != null ? emojiInfo.field_size : -1);
        m2.j("MicroMsg.emoji.NetSceneEmojiUpload", "buf len:%d, string len:%d dispatcher, first emoji start:%d emoji total:%d", objArr);
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 703;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        String str2;
        int i19;
        m2.j("MicroMsg.emoji.NetSceneEmojiUpload", "onGYNetEnd  errtype:" + i17 + " errcode:" + i18, null);
        EmojiInfo emojiInfo = this.f216092f;
        if (i17 != 0 || i18 != 0) {
            L();
            this.f216091e.onSceneEnd(i17, i18, str, this);
            K(emojiInfo, false);
            return;
        }
        com.tencent.mm.modelbase.o oVar = (com.tencent.mm.modelbase.o) v0Var;
        lf0 lf0Var = (lf0) oVar.f66620a.f66594a;
        mf0 mf0Var = (mf0) oVar.f66621b.f66604a;
        int size = lf0Var.f404016d.size();
        int size2 = mf0Var.f404878d.size();
        LinkedList linkedList = mf0Var.f404878d;
        if (size != size2) {
            m2.e("MicroMsg.emoji.NetSceneEmojiUpload", "onGYNetEnd failed. RequestSize not equal RespSize. req size:" + lf0Var.f404016d.size() + ", resp size:" + linkedList.size(), null);
            L();
            this.f216091e.onSceneEnd(i17, i18, str, this);
            K(emojiInfo, false);
            return;
        }
        tg6 tg6Var = (linkedList == null || linkedList.size() <= 0) ? null : (tg6) linkedList.get(0);
        if (tg6Var == null || (str2 = tg6Var.f410749g) == null || !str2.equals(emojiInfo.getMd5()) || (i19 = tg6Var.f410747e) < emojiInfo.field_start) {
            Object[] objArr = new Object[5];
            objArr[0] = tg6Var.f410749g;
            objArr[1] = Integer.valueOf(tg6Var.f410748f);
            objArr[2] = Integer.valueOf(tg6Var.f410747e);
            objArr[3] = Integer.valueOf(emojiInfo == null ? -1 : emojiInfo.field_start);
            objArr[4] = Integer.valueOf(emojiInfo != null ? emojiInfo.field_size : -1);
            m2.e("MicroMsg.emoji.NetSceneEmojiUpload", "md5:%s invalid server return value. respInfo.TotalLen:%d respInfo.StartPos:%d emoji.getStart():%d emoji total:%d", objArr);
            L();
            this.f216091e.onSceneEnd(4, -2, "", this);
            K(emojiInfo, false);
            return;
        }
        if (emojiInfo != null && tg6Var.f410746d != 0 && i19 == tg6Var.f410748f && i19 > 0) {
            m2.j("MicroMsg.emoji.NetSceneEmojiUpload", "[cpan] emoji upload success, but md5 backup faild.try to do batch emoji backup. %s respInfo.Ret:%d respInfo.StartPos:%d respInfo.TotalLen:%d", emojiInfo.getMd5(), Integer.valueOf(tg6Var.f410746d), Integer.valueOf(tg6Var.f410747e), Integer.valueOf(tg6Var.f410748f));
            L();
            this.f216091e.onSceneEnd(i17, i18, "", this);
            return;
        }
        int i26 = mf0Var.BaseResponse.f403044d;
        if (i26 != 0 || tg6Var.f410746d != 0) {
            m2.e("MicroMsg.emoji.NetSceneEmojiUpload", "onGYNetEnd failed. resp.BaseResponse.Ret:%d respInfo.Ret:%d", Integer.valueOf(i26), Integer.valueOf(tg6Var.f410746d));
            L();
            this.f216091e.onSceneEnd(i17, i18, "", this);
            return;
        }
        if (this.f216093g) {
            this.f216093g = false;
        }
        if (i19 >= tg6Var.f410748f) {
            emojiInfo.field_start = 0;
            emojiInfo.field_state = 3;
            emojiInfo.field_needupload = 0;
            ((gz.g) ((qt1.s) n0.c(qt1.s.class))).da().c().F3(emojiInfo);
            this.f216091e.onSceneEnd(i17, i18, "", this);
            K(emojiInfo, true);
            m2.j("MicroMsg.emoji.NetSceneEmojiUpload", "[cpan] emoji upload success.", null);
            return;
        }
        m2.j("MicroMsg.emoji.NetSceneEmojiUpload", "next start pos is :%d", Integer.valueOf(i19));
        emojiInfo.field_start = tg6Var.f410747e;
        ((gz.g) ((qt1.s) n0.c(qt1.s.class))).da().c().F3(emojiInfo);
        if (doScene(dispatcher(), this.f216091e) < 0) {
            this.f216091e.onSceneEnd(3, -1, "", this);
            K(emojiInfo, false);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return this.f216094h;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }
}

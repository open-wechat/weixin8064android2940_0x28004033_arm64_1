package du1;

import com.tencent.mm.autogen.events.RefreshSmileyPanelEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.p1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.r4;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import ht4.e0;
import ht4.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import jq.k0;
import rg0.j1;
import wq4.af0;
import wq4.xd;
import wq4.yd;

/* loaded from: classes10.dex */
public class h extends n1 implements l0, b {

    /* renamed from: d, reason: collision with root package name */
    public u0 f216078d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f216079e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f216080f = new ArrayList();

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f216081g = new ArrayList();

    /* renamed from: h, reason: collision with root package name */
    public int f216082h;

    /* renamed from: i, reason: collision with root package name */
    public final int f216083i;

    /* renamed from: m, reason: collision with root package name */
    public final int f216084m;

    /* renamed from: n, reason: collision with root package name */
    public final y2 f216085n;

    /* renamed from: o, reason: collision with root package name */
    public final y2 f216086o;

    /* renamed from: p, reason: collision with root package name */
    public final LinkedList f216087p;

    public h(LinkedList linkedList, int i16) {
        this.f216082h = 0;
        this.f216083i = 0;
        this.f216087p = new LinkedList();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new xd();
        lVar.f66575b = new yd();
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmbatchemojidownload";
        lVar.f66577d = 697;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f216079e = lVar.a();
        this.f216082h = 0;
        this.f216083i = 1;
        this.f216087p = linkedList;
        this.f216084m = i16;
        if (i16 == 1) {
            this.f216085n = y2.USERINFO_EMOJI_SYNC_CAPTURE_EMOJI_BATCH_DOWNLOAD_BOOLEAN;
            this.f216086o = y2.USERINFO_EMOJI_NEXT_CAPTURE_BATCH_DOWNLOAD_TIME_LONG;
        } else {
            this.f216085n = y2.USERINFO_EMOJI_SYNC_CUSTOM_EMOJI_BATCH_DOWNLOAD_BOOLEAN;
            this.f216086o = y2.USERINFO_EMOJI_NEXT_CUSTOM_BATCH_DOWNLOAD_TIME_LONG;
        }
    }

    public final void K(yd ydVar) {
        int i16 = this.f216084m;
        m2.j("MicroMsg.emoji.NetSceneBatchEmojiDownLoad", "addEmojiInfoList mCustomType: %d", Integer.valueOf(i16));
        if (ydVar == null) {
            m2.j("MicroMsg.emoji.NetSceneBatchEmojiDownLoad", "addEmojiInfoList response is null.", null);
            return;
        }
        LinkedList linkedList = ydVar.f415114g;
        if (linkedList == null || linkedList.size() <= 0) {
            m2.j("MicroMsg.emoji.NetSceneBatchEmojiDownLoad", "addemojiInfoList EmojiList is null or size is empty.", null);
            return;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            af0 af0Var = (af0) it.next();
            if (x8.K0(af0Var.f394713d)) {
                m2.s("MicroMsg.emoji.NetSceneBatchEmojiDownLoad", "addEmojiInfoList: empty md5 %s", af0Var);
            } else {
                this.f216080f.add(af0Var.f394713d.toLowerCase());
                EmojiInfo emojiInfo = new EmojiInfo();
                ru1.m.a(af0Var, emojiInfo);
                if (i16 == 1) {
                    emojiInfo.field_groupId = "capture";
                } else {
                    emojiInfo.field_catalog = 81;
                }
                this.f216081g.add(emojiInfo);
            }
        }
    }

    public yd L() {
        com.tencent.mm.modelbase.o oVar = this.f216079e;
        if (oVar == null) {
            return null;
        }
        return (yd) oVar.f66621b.f66604a;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f216078d = u0Var;
        com.tencent.mm.modelbase.o oVar = this.f216079e;
        xd xdVar = (xd) oVar.f66620a.f66594a;
        xdVar.f414212d = this.f216082h;
        xdVar.f414213e = this.f216083i;
        xdVar.f414214f = this.f216087p;
        xdVar.f414215g = this.f216084m;
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 697;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) throws Throwable {
        long jB;
        xu4.a0 a0Var;
        ArrayList arrayList;
        LinkedList linkedList;
        h hVar = this;
        m2.j("MicroMsg.emoji.NetSceneBatchEmojiDownLoad", "errType:%d, errCode:%d", Integer.valueOf(i17), Integer.valueOf(i18));
        if (hVar.f216083i != 0) {
            if (i17 != 0 || i18 != 0) {
                hVar.f216078d.onSceneEnd(i17, i18, str, hVar);
                return;
            }
            com.tencent.mm.modelbase.o oVar = hVar.f216079e;
            yd ydVar = (yd) oVar.f66621b.f66604a;
            LinkedList linkedList2 = ydVar.f415114g;
            if (linkedList2 == null || linkedList2.size() <= 0) {
                m2.j("MicroMsg.emoji.NetSceneBatchEmojiDownLoad", "Change MD5 to URL failed.", null);
            } else {
                r4.f().c().I3(ydVar.f415114g);
            }
            hVar.f216078d.onSceneEnd(i17, i18, str, hVar);
            return;
        }
        if (i17 != 0 || i18 != 0) {
            hVar.f216078d.onSceneEnd(i17, i18, str, hVar);
            g0.INSTANCE.idkeyStat(164L, 1L, 1L, false);
            j1.u().d().x(hVar.f216086o, Long.valueOf(System.currentTimeMillis() + 3600000));
            j1.u().d().x(hVar.f216085n, Boolean.TRUE);
            return;
        }
        com.tencent.mm.modelbase.o oVar2 = hVar.f216079e;
        yd ydVar2 = (yd) oVar2.f66621b.f66604a;
        xd xdVar = (xd) oVar2.f66620a.f66594a;
        if (ydVar2.f415113f == 0 && ((linkedList = ydVar2.f415112e) == null || linkedList.size() <= 0)) {
            hVar.f216078d.onSceneEnd(i17, i18, str, hVar);
            m2.j("MicroMsg.emoji.NetSceneBatchEmojiDownLoad", "[cpan] donwload list is null", null);
            g0.INSTANCE.idkeyStat(164L, 0L, 1L, false);
            return;
        }
        int i19 = 1;
        if (ydVar2.f415113f != 1) {
            m2.j("MicroMsg.emoji.NetSceneBatchEmojiDownLoad", "[cpan] do next scene. index:%d size:%d", Integer.valueOf(xdVar.f414212d), Integer.valueOf(ydVar2.f415112e.size()));
            hVar.f216078d.onSceneEnd(i17, i18, str, hVar);
            int i26 = ydVar2.f415111d;
            xdVar.f414212d = i26;
            hVar.f216082h = i26;
            hVar.K(ydVar2);
            int iDoScene = hVar.doScene(dispatcher(), hVar.f216078d);
            if (i16 < 0) {
                m2.e("MicroMsg.emoji.NetSceneBatchEmojiDownLoad", "[cpan] doScene error.nextNetId:%d", Integer.valueOf(iDoScene));
                return;
            }
            return;
        }
        hVar.f216078d.onSceneEnd(i17, i18, str, hVar);
        j1.u().d().x(hVar.f216086o, Long.valueOf(System.currentTimeMillis() + 86400000));
        r2 r2VarD = j1.u().d();
        y2 y2Var = hVar.f216085n;
        Boolean bool = Boolean.FALSE;
        r2VarD.x(y2Var, bool);
        hVar.K(ydVar2);
        Object[] objArr = new Object[1];
        ArrayList arrayList2 = hVar.f216081g;
        objArr[0] = Integer.valueOf(arrayList2 == null ? 0 : arrayList2.size());
        m2.j("MicroMsg.emoji.NetSceneBatchEmojiDownLoad", "[cpan] preparedDownloadCustomEmojiList size:%s", objArr);
        ArrayList arrayList3 = hVar.f216080f;
        if (arrayList3 == null || arrayList3.size() <= 0) {
            m2.s("MicroMsg.emoji.NetSceneBatchEmojiDownLoad", "[cpan] perparedDownloadCustomEmojiList failed. list is null.", null);
            j1.u().d().x(y2.USERINFO_EMOJI_BACKUP_OVERSIZE_BOOLEAN, bool);
        } else {
            if (arrayList3.size() < bq.z.a()) {
                j1.u().d().x(y2.USERINFO_EMOJI_BACKUP_OVERSIZE_BOOLEAN, bool);
            }
            ((Boolean) j1.u().d().m(y2.USERINFO_EMOJI_RECOVER_CUSTOM_EMOJI_BOOLEAN, Boolean.TRUE)).booleanValue();
            uu4.l lVarC = r4.f().c();
            int i27 = hVar.f216084m;
            ArrayList arrayList4 = hVar.f216081g;
            synchronized (lVarC) {
                try {
                    m2.j("MicroMsg.emoji.EmojiInfoStorage", "[cpan] begin preparedDownloadCustomEmojiList %s, %s", Integer.valueOf(i27), Integer.valueOf(arrayList4.size()));
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (arrayList4.size() <= 0) {
                        m2.j("MicroMsg.emoji.EmojiInfoStorage", "[cpan] perparedDownloadCustomEmojiList failed. list is null", null);
                        arrayList = arrayList3;
                    } else {
                        i0 i0Var = lVarC.f376137d;
                        if (i0Var instanceof xu4.a0) {
                            a0Var = (xu4.a0) i0Var;
                            jB = a0Var.b(Thread.currentThread().getId());
                        } else {
                            jB = -1;
                            a0Var = null;
                        }
                        Iterator it = arrayList4.iterator();
                        int i28 = 1;
                        while (true) {
                            if (it.hasNext()) {
                                try {
                                    EmojiInfo emojiInfo = (EmojiInfo) it.next();
                                    String md52 = emojiInfo.getMd5();
                                    EmojiInfo emojiInfoX1 = lVarC.X1(md52);
                                    if (emojiInfoX1 == null || x8.K0(emojiInfoX1.getMd5())) {
                                        emojiInfoX1 = new EmojiInfo();
                                        emojiInfoX1.field_md5 = md52;
                                        emojiInfoX1.field_source = i19;
                                        arrayList = arrayList3;
                                        emojiInfoX1.field_lastUseTime = System.currentTimeMillis();
                                    } else {
                                        emojiInfoX1.field_source = i19;
                                        arrayList = arrayList3;
                                    }
                                    if (i27 == i19) {
                                        int i29 = emojiInfoX1.field_catalog;
                                        e0 e0Var = EmojiInfo.f183366z2;
                                        if (i29 != 81) {
                                            emojiInfoX1.field_catalog = 65;
                                        }
                                        emojiInfoX1.field_groupId = "capture";
                                        emojiInfoX1.field_idx = i28;
                                    } else {
                                        e0 e0Var2 = EmojiInfo.f183366z2;
                                        emojiInfoX1.field_catalog = 81;
                                        emojiInfoX1.field_reserved3 = i28;
                                    }
                                    if (emojiInfoX1.E0()) {
                                        emojiInfoX1.field_reserved4 |= i19;
                                        emojiInfoX1.field_state = 3;
                                        emojiInfoX1.field_size = (int) w6.l(emojiInfoX1.X0());
                                    } else {
                                        emojiInfoX1.field_state = 4;
                                    }
                                    ru1.m.r(emojiInfo, emojiInfoX1);
                                    m2.j("MicroMsg.emoji.EmojiInfoStorage", "preparedDownloadCustomEmojiList: %s, %s, %s", emojiInfoX1.getMd5(), Integer.valueOf(emojiInfoX1.field_state), Integer.valueOf(emojiInfoX1.field_size));
                                    i28++;
                                    if (lVarC.f376137d.d("EmojiInfo", "md5", emojiInfoX1.convertTo()) < 0) {
                                        if (a0Var != null) {
                                            a0Var.h(jB);
                                        }
                                        m2.j("MicroMsg.emoji.EmojiInfoStorage", "[cpan] end preparedDownloadCustomEmojiList user time:%d faild ", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                                    } else {
                                        arrayList3 = arrayList;
                                        i19 = 1;
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    throw th;
                                }
                            } else {
                                arrayList = arrayList3;
                                if (a0Var != null) {
                                    a0Var.h(jB);
                                }
                                m2.j("MicroMsg.emoji.EmojiInfoStorage", "[cpan] end preparedDownloadCustomEmojiList user time:%d succes. size:%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), Integer.valueOf(arrayList4.size()));
                            }
                        }
                    }
                    r2 r2VarD2 = j1.u().d();
                    y2 y2Var2 = y2.USERINFO_EMOJI_RECOVER_CUSTOM_EMOJI_BOOLEAN;
                    Boolean bool2 = Boolean.FALSE;
                    r2VarD2.x(y2Var2, bool2);
                    hVar = this;
                    r4.f().c().C3(hVar.f216084m, arrayList);
                    ArrayList arrayList5 = (ArrayList) r4.f().c().i2(0);
                    if (arrayList5.size() > 0) {
                        m2.j("MicroMsg.emoji.NetSceneBatchEmojiDownLoad", "try to sync emoji downloadList:%d", Integer.valueOf(arrayList5.size()));
                        g0 g0Var = g0.INSTANCE;
                        g0Var.c(11595, 2, Integer.valueOf(hVar.f216084m));
                        if (w4.y(a3.f181960a)) {
                            g0Var.c(11595, 3, Integer.valueOf(hVar.f216084m));
                        }
                    } else {
                        j1.u().d().x(hVar.f216085n, bool2);
                        m2.j("MicroMsg.emoji.NetSceneBatchEmojiDownLoad", "no things need to download.", null);
                    }
                    if (hVar.f216084m == 1) {
                        bq.t.g().m(true);
                        k0.f281943q.a(false).b(true);
                    } else {
                        bq.t.g().n(true);
                        bq.t.g().l(true);
                        k0.f281943q.b(false).b(true);
                    }
                    bq.v.f17352a.a(true);
                    new RefreshSmileyPanelEvent().e();
                } catch (Throwable th7) {
                    th = th7;
                }
            }
        }
        if (hVar.f216084m == 0) {
            if (hVar.f216080f.contains("08f223fa83f1ca34e143d1e580252c7c") && hVar.f216080f.contains("9bd1281af3a31710a45b84d736363691")) {
                bq.v vVar = bq.v.f17352a;
                vVar.a(false);
                vVar.c().putBoolean("game_to_custom", true);
            } else {
                ru1.m.f();
            }
        }
        g0.INSTANCE.idkeyStat(164L, 0L, 1L, false);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 150;
    }

    @Override // com.tencent.mm.modelbase.n1
    public p1 securityVerificationChecked(v0 v0Var) {
        return p1.EOk;
    }
}

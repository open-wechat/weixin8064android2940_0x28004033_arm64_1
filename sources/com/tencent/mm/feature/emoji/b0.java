package com.tencent.mm.feature.emoji;

import android.content.Context;
import android.content.IntentFilter;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.autogen.events.RefreshSmileyPanelEvent;
import com.tencent.mm.autogen.events.SucceedUploadEmotionEvent;
import com.tencent.mm.autogen.events.UpdateForwardMsgIdEvent;
import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import com.tencent.mm.storage.emotion.EmojiInfo;
import dl.uz;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.af0;

@cv4.b
/* loaded from: classes10.dex */
public class b0 extends bv4.w implements com.tencent.mm.feature.emoji.api.s5, com.tencent.mm.feature.emoji.api.o5 {

    /* renamed from: d */
    public com.tencent.mm.storage.d4 f62366d;

    /* renamed from: e */
    public cu1.h f62367e;

    /* renamed from: f */
    public com.tencent.mm.plugin.emoji.model.u f62368f;

    /* renamed from: m */
    public SucceedUploadEmotionEvent f62372m;

    /* renamed from: n */
    public com.tencent.mm.feature.emoji.api.q5 f62373n;

    /* renamed from: g */
    public final HashMap f62369g = new HashMap();

    /* renamed from: h */
    public boolean f62370h = false;

    /* renamed from: i */
    public final List f62371i = new LinkedList();

    /* renamed from: o */
    public final v55.d1 f62374o = new c0(this);

    /* renamed from: p */
    public final v55.d1 f62375p = new d0(this);

    public void Ba(int i16) {
        uu4.b bVar;
        com.tencent.mm.storage.i4 i4VarA = com.tencent.mm.storage.h4.f183430a.a(i16);
        if (i4VarA.a()) {
            Iterator it = i4VarA.f183482b.iterator();
            while (it.hasNext()) {
                ((uu4.a) it.next()).field_syncTime = 0;
            }
            com.tencent.mm.storage.r4 r4VarF = com.tencent.mm.storage.r4.f();
            synchronized (r4VarF.f183736a) {
                bVar = r4VarF.f183750o;
            }
            bVar.x0(i4VarA);
            new RefreshSmileyPanelEvent().e();
        }
    }

    public boolean Ca(IEmojiInfo iEmojiInfo) {
        com.tencent.mm.storage.k4 k4Var;
        EmojiInfo emojiInfo = (EmojiInfo) iEmojiInfo;
        if (emojiInfo == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiMsgInfo", "parserEmojiInfo failed. emojiinfo is null.", null);
            k4Var = null;
        } else {
            k4Var = new com.tencent.mm.storage.k4();
            k4Var.f183544d = emojiInfo.field_md5;
            k4Var.f183545e = emojiInfo.field_type;
            k4Var.f183546f = emojiInfo.field_size;
            k4Var.f183547g = emojiInfo.field_groupId;
            k4Var.f183552l = emojiInfo.field_designerID;
            k4Var.f183553m = emojiInfo.field_thumbUrl;
            k4Var.f183554n = emojiInfo.field_encrypturl;
            k4Var.f183555o = emojiInfo.field_aeskey;
            k4Var.f183562v = emojiInfo.field_width;
            k4Var.f183563w = emojiInfo.field_height;
            k4Var.f183551k = emojiInfo.field_cdnUrl;
            k4Var.f183556p = emojiInfo.field_externUrl;
            k4Var.f183557q = emojiInfo.field_externMd5;
            k4Var.f183566z = emojiInfo.field_activityid;
            k4Var.f183564x = emojiInfo.field_tpurl;
            k4Var.f183565y = emojiInfo.field_tpauthkey;
            k4Var.B = emojiInfo.field_attachedText;
            k4Var.C = emojiInfo.field_lensId;
            k4Var.D = emojiInfo.field_attachTextColor;
            k4Var.A = emojiInfo.field_linkId;
        }
        if (k4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiFeatureService", "prepareEmoji failed. emoji msg info is null.", null);
            return true;
        }
        k4Var.f183541a = emojiInfo == null ? "" : emojiInfo.f183368s2;
        k4Var.f183558r = false;
        aa(k4Var, null, true);
        return true;
    }

    public final void Fa(com.tencent.mm.storage.k4 k4Var) {
        if (k4Var == null) {
            return;
        }
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().e0(new s53.d0(k4Var.f183541a, "update", null, 0));
    }

    public void Ia(com.tencent.mm.feature.emoji.api.q5 q5Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiFeatureService", "setEmojiDownloadCallback %s", q5Var);
        this.f62373n = q5Var;
    }

    public void Ka(com.tencent.mm.storage.i8 i8Var, String str) {
        if (sn0.g0.U0.e() || i8Var == null) {
            return;
        }
        i8Var.m1(str);
    }

    public void Ma(Context context, String str, IEmojiInfo iEmojiInfo) {
        if (((gz.g) ((qt1.s) bv4.n0.c(qt1.s.class))).fa().y(str) == null) {
            if (iEmojiInfo == null || !com.tencent.mm.sdk.platformtools.x8.D0(str, iEmojiInfo.getMd5())) {
                return;
            }
            String strP = EmojiLogic.p(ru1.m.g(), iEmojiInfo.getGroupId(), iEmojiInfo.getMd5());
            if (!com.tencent.mm.vfs.w6.k(strP)) {
                return;
            }
            int i16 = com.tencent.mm.sdk.platformtools.y1.c(strP) ? 2 : 1;
            EmojiInfo emojiInfo = new EmojiInfo(iEmojiInfo);
            emojiInfo.field_catalog = 65;
            emojiInfo.field_type = i16;
            emojiInfo.field_size = (int) com.tencent.mm.vfs.w6.l(strP);
            emojiInfo.field_temp = 1;
            ((b0) bv4.n0.c(b0.class)).getClass();
            com.tencent.mm.storage.r4.f().c().R0(emojiInfo);
        }
        bx4.a aVar = new bx4.a();
        aVar.o(str);
        ds2.r rVar = new ds2.r();
        rVar.f215816a = true;
        rVar.f215819d.f215830a = 5;
        ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(context, aVar, rVar);
    }

    public void Na(Context context, af0 af0Var, String str, int i16, String sdkRequestID) {
        nu1.a.c(af0Var, 0, i16, 0L, i16);
        EmojiInfo emojiInfoI = ru1.m.i(af0Var);
        b0$$b b0__b = new b0$$b();
        b0$$b b0__b2 = new b0$$b();
        long j16 = af0Var.f394729w;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(sdkRequestID, "sdkRequestID");
        ou1.g gVar = new ou1.g(context, emojiInfoI, false, j16, str, sdkRequestID, i16);
        gVar.B = 0;
        gVar.A = 0L;
        gVar.f322507z = i16;
        gVar.f322504w = b0__b;
        gVar.f322505x = b0__b2;
        gVar.f322506y = null;
        gVar.f322493i.A();
    }

    public void Pa(String str, EmojiInfo emojiInfo, com.tencent.mm.storage.i8 i8Var, long j16, wn4.b bVar) {
        long j17;
        long jKa;
        boolean z16;
        String strE;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || emojiInfo == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i8Var == null) {
            com.tencent.mm.storage.i8 i8Var2 = new com.tencent.mm.storage.i8();
            i8Var2.setType(47);
            i8Var2.G1(str);
            i8Var2.p1(1);
            if (bVar != null) {
                strE = com.tencent.mm.storage.c4.e(nt0.w1.s(), jCurrentTimeMillis, (emojiInfo.k() || emojiInfo.D1()) ? false : true, emojiInfo.getMd5(), false, bVar.toXml(false, "msg"));
            } else {
                strE = com.tencent.mm.storage.c4.e(nt0.w1.s(), jCurrentTimeMillis, (emojiInfo.k() || emojiInfo.D1()) ? false : true, emojiInfo.getMd5(), false, "");
            }
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(bVar == null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiFeatureService", "insert emoji msg, extCommonInfo null? :%b", objArr);
            i8Var2.g1(strE);
            Ka(i8Var2, emojiInfo.getMd5());
            i8Var2.h1(nt0.g9.o(i8Var2.V0()));
            jKa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().Ka(i8Var2);
            j17 = jCurrentTimeMillis;
        } else {
            long msgId = i8Var.getMsgId();
            j17 = new com.tencent.mm.storage.c4(i8Var.j()).f183298b;
            if (j17 == 0) {
                return;
            } else {
                jKa = msgId;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiFeatureService", "NetSceneUploadEmoji: msgId = %s, md5 %s, len %s", Long.valueOf(jKa), emojiInfo.getMd5(), Integer.valueOf(emojiInfo.field_size));
        LinkedList linkedList = (LinkedList) this.f62371i;
        linkedList.add(new g0(this, jKa, str, emojiInfo, "" + j17));
        if (j16 > 0) {
            Long lValueOf = Long.valueOf(jKa);
            UpdateForwardMsgIdEvent updateForwardMsgIdEvent = new UpdateForwardMsgIdEvent();
            long jLongValue = lValueOf.longValue();
            uz uzVar = updateForwardMsgIdEvent.f52257g;
            uzVar.f214304a = jLongValue;
            uzVar.f214305b = 0;
            uzVar.f214306c = str;
            updateForwardMsgIdEvent.e();
        }
        if (this.f62370h) {
            z16 = true;
            if (linkedList.size() != 1) {
                return;
            }
        } else {
            z16 = true;
        }
        this.f62370h = z16;
        rg0.j1.n().f345592b.g(new du1.y(j17 + "", str, emojiInfo, jKa));
    }

    public void aa(com.tencent.mm.storage.k4 k4Var, com.tencent.mm.modelbase.p0 p0Var, boolean z16) {
        com.tencent.mm.storage.i8 i8VarCh;
        wq4.b4 b4Var;
        if (k4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.EmojiFeatureService", "downloadEmoji msginfo is null.", null);
            return;
        }
        if (p0Var != null && (b4Var = p0Var.f66635a) != null && b4Var.f395294r == k4Var.f183548h) {
            k4Var.f183559s = nt0.g9.q(p0Var);
            k4Var.f183560t = p0Var.f66635a.f395295s;
            k4Var.f183561u = r5.f395291o;
        }
        ((b0) bv4.n0.c(b0.class)).getClass();
        EmojiInfo emojiInfoX1 = com.tencent.mm.storage.r4.f().c().X1(k4Var.f183544d);
        if (emojiInfoX1 != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiFeatureService", "downloadEmoji: db emoji info not null %s msgInfomd5 %s svrId %s", emojiInfoX1.field_md5, k4Var.f183544d, Long.valueOf(k4Var.f183548h));
            ru1.m.b(k4Var, emojiInfoX1);
            ((b0) bv4.n0.c(b0.class)).getClass();
            com.tencent.mm.storage.r4.f().c().F3(emojiInfoX1);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiFeatureService", "downloadEmoji: create emoji info %s", k4Var.f183544d);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiFeatureService", "createEmojiInfo: %s", k4Var.f183544d);
            emojiInfoX1 = new EmojiInfo();
            ru1.m.b(k4Var, emojiInfoX1);
            emojiInfoX1.field_temp = 1;
            emojiInfoX1.field_state = 8;
            emojiInfoX1.field_catalog = 65;
            ((b0) bv4.n0.c(b0.class)).getClass();
            com.tencent.mm.storage.r4.f().c().R0(emojiInfoX1);
        }
        if (k4Var.f183558r) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiFeatureService", "insertEmojiMsg: %s, %s msgSvrId: %s", k4Var.f183544d, emojiInfoX1.field_md5, Long.valueOf(k4Var.f183548h));
            if (k4Var.f183548h == 0 || ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().H2(k4Var.f183541a, k4Var.f183548h).P0() != k4Var.f183548h) {
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(k4Var.f183541a, true);
                if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
                    com.tencent.mm.storage.d3 d3Var = new com.tencent.mm.storage.d3(k4Var.f183541a);
                    d3Var.setType(2);
                    ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().h0(d3Var);
                }
                com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
                i8Var.setType(47);
                i8Var.G1(k4Var.f183541a);
                i8Var.p1(nt0.w1.K(k4Var.f183542b) ? 1 : 0);
                ((b0) ((com.tencent.mm.feature.emoji.api.s5) bv4.n0.c(com.tencent.mm.feature.emoji.api.s5.class))).Ka(i8Var, emojiInfoX1.getMd5());
                i8Var.v1(k4Var.f183548h);
                i8Var.g1(com.tencent.mm.storage.c4.e(k4Var.f183542b, 0L, (emojiInfoX1.k() || emojiInfoX1.D1()) ? false : true, emojiInfoX1.getMd5(), false, k4Var.f183549i));
                i8Var.h1(nt0.g9.m(i8Var.V0(), k4Var.f183561u));
                i8Var.C1(3);
                if (!com.tencent.mm.sdk.platformtools.x8.K0(k4Var.f183550j)) {
                    i8Var.r3(k4Var.f183550j);
                }
                if (p0Var == null) {
                    int i16 = k4Var.f183559s;
                    if (i16 != 0) {
                        i8Var.i1(i16);
                        if (i8Var.getMsgId() == 0 && i8Var.J0() == 0 && (i16 & 2) != 0) {
                            i8Var.h1(k4Var.f183561u);
                        }
                    }
                    int i17 = k4Var.f183560t;
                    if (i17 != 0) {
                        i8Var.u1(i17);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiFeatureService", "summerbadcr insertEmojiMsg addMsgInfo is null but flag[%d], msgSeq[%d]", Integer.valueOf(i16), Integer.valueOf(k4Var.f183560t));
                } else {
                    nt0.g9.n(i8Var, p0Var);
                }
                HashMap map = this.f62369g;
                if (map != null && map.containsKey(Long.valueOf(i8Var.P0()))) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiFeatureService", "this msg had been revoke.", null);
                    i8Var.g1((String) this.f62369g.get(Long.valueOf(i8Var.P0())));
                    i8Var.setType(10000);
                    this.f62369g.remove(Long.valueOf(i8Var.P0()));
                }
                long jX = nt0.g9.x(i8Var);
                if (!nt0.w1.K(k4Var.f183542b) && (i8VarCh = sn0.g0.ch(i8Var.V0(), jX)) != null) {
                    ((nt0.f8) ((ed3.h) ((gd3.j) bv4.n0.c(gd3.j.class))).f220517d).a(i8VarCh);
                    ((rd5.t0) rd5.t0.f344539d).B(new e0(this, i8VarCh));
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiFeatureService", "start download emoji %s, fileExist %b, download %b", emojiInfoX1.getMd5(), Boolean.valueOf(emojiInfoX1.H0()), Boolean.valueOf(z16));
        if (emojiInfoX1.H0()) {
            return;
        }
        if (z16) {
            up.h.f374649a.f(emojiInfoX1, true, new f0(this, k4Var, emojiInfoX1));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiFeatureService", "cdnurl and cncrypt url is null. autodownload %b", Boolean.valueOf(z16));
            Fa(k4Var);
        }
    }

    public com.tencent.mm.plugin.emoji.sync.b da() {
        rg0.j1.b().c();
        com.tencent.mm.plugin.emoji.sync.b bVar = (com.tencent.mm.plugin.emoji.sync.b) this.f62375p.b();
        com.tencent.mm.plugin.emoji.sync.k kVar = bVar.f92245a;
        boolean[] zArr = kVar.f92270l;
        if (!zArr[0]) {
            synchronized (zArr) {
                if (!kVar.f92270l[0]) {
                    kVar.f92272n.alive();
                    kVar.f92273o.alive();
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    com.tencent.mm.plugin.emoji.sync.j jVar = new com.tencent.mm.plugin.emoji.sync.j(kVar);
                    kVar.f92268j = jVar;
                    com.tencent.mm.sdk.platformtools.a3.f181960a.registerReceiver(jVar, intentFilter);
                    kVar.f92270l[0] = true;
                }
            }
        }
        return bVar;
    }

    public com.tencent.mm.storage.d4 fa() {
        if (this.f62366d == null) {
            this.f62366d = com.tencent.mm.storage.d4.f183316j;
        }
        return this.f62366d;
    }

    public vu0.a ga() {
        rg0.j1.b().c();
        return (vu0.a) this.f62374o.b();
    }

    public cu1.h ma() {
        rg0.j1.b().c();
        if (this.f62367e == null) {
            this.f62367e = new cu1.h();
        }
        return this.f62367e;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiFeatureService", "[onAccountInitialized]", null);
        if (com.tencent.mm.sdk.platformtools.a3.q() && com.tencent.mm.storage.l4.f183600d.da()) {
            com.tencent.mm.smiley.b0.f182735a.d(false);
        }
        bv4.n0.c(y20.i.class);
        new b();
        com.tencent.wechat.aff.emoticon.x.f202748b = new b0$$c();
        new i2();
        com.tencent.wechat.aff.emoticon.c.f202701a = new b0$$d();
        new d();
        com.tencent.wechat.aff.emoticon.x.f202747a = new b0$$e();
        new k2();
        com.tencent.wechat.aff.emoticon.c.f202702b = new b0$$f();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiFeatureService", "onAccountRelease: ", null);
        com.tencent.mm.storage.r4 r4VarF = com.tencent.mm.storage.r4.f();
        synchronized (r4VarF.f183736a) {
            bq.t tVar = r4VarF.f183753r;
            ArrayList arrayList = tVar.f17344g;
            if (arrayList != null) {
                arrayList.clear();
            }
            ArrayList arrayList2 = tVar.f17345h;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
            tVar.f17347j.c(-1);
            r4VarF.c().remove(r4VarF.f183755t);
            r4VarF.a().remove(r4VarF.f183754s);
            r4VarF.f183736a[0] = false;
        }
        fa().b();
        ((LinkedList) this.f62371i).clear();
        this.f62369g.clear();
        if (this.f62375p.c()) {
            com.tencent.mm.plugin.emoji.sync.k kVar = ((com.tencent.mm.plugin.emoji.sync.b) this.f62375p.b()).f92245a;
            boolean[] zArr = kVar.f92270l;
            if (zArr[0]) {
                synchronized (zArr) {
                    if (kVar.f92270l[0]) {
                        kVar.e();
                        kVar.f92272n.dead();
                        kVar.f92273o.dead();
                        com.tencent.mm.plugin.emoji.sync.j jVar = kVar.f92268j;
                        if (jVar != null) {
                            com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(jVar);
                            kVar.f92268j = null;
                        }
                        kVar.f92270l[0] = false;
                    }
                }
            }
        }
        com.tencent.mm.plugin.emoji.model.m0.f92188a.clear();
        this.f62373n = null;
        if (this.f62374o.c()) {
            ((vu0.a) this.f62374o.b()).c();
        }
        jq.z zVar = jq.k0.f281943q;
        zVar.b(true).destroy();
        zVar.a(true).destroy();
        if (com.tencent.mm.sdk.platformtools.a3.q() && com.tencent.mm.storage.l4.f183600d.da()) {
            com.tencent.mm.smiley.b0.f182735a.e(new b0$$b());
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
    }

    public com.tencent.mm.plugin.emoji.model.u sa() {
        rg0.j1.b().c();
        if (this.f62368f == null) {
            this.f62368f = new com.tencent.mm.plugin.emoji.model.u();
        }
        return this.f62368f;
    }

    public void ya(int i16, int i17) {
        int i18;
        List list = this.f62371i;
        if (((LinkedList) list).size() < 1) {
            this.f62370h = false;
            return;
        }
        g0 g0Var = (g0) ((LinkedList) list).remove(0);
        if (i16 == 0 && i17 == 0) {
            i18 = 2;
        } else {
            ql3.f.INSTANCE.idkeyStat(111L, 35L, 1L, true);
            i18 = 5;
        }
        String str = g0Var.f62434b;
        long j16 = g0Var.f62433a;
        com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(str, j16);
        if (i8VarCh != null && i8VarCh.getMsgId() > 0) {
            i8VarCh.C1(i18);
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().vb(j16, i8VarCh, true);
        }
        if (((LinkedList) list).size() > 0) {
            g0Var = (g0) ((LinkedList) list).get(0);
            com.tencent.mm.storage.i8 i8VarCh2 = sn0.g0.ch(g0Var.f62434b, g0Var.f62433a);
            if (i8VarCh2 == null || i8VarCh2.getMsgId() <= 0) {
                ya(-1, -1);
            } else {
                rg0.j1.n().f345592b.g(new du1.y(g0Var.f62436d, g0Var.f62434b, g0Var.f62435c, g0Var.f62433a));
            }
        } else {
            this.f62370h = false;
        }
        if (this.f62372m == null) {
            this.f62372m = new SucceedUploadEmotionEvent();
        }
        SucceedUploadEmotionEvent succeedUploadEmotionEvent = this.f62372m;
        succeedUploadEmotionEvent.f52212g.f212352a = g0Var.f62435c.field_groupId;
        succeedUploadEmotionEvent.e();
    }
}

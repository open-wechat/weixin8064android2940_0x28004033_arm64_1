package com.tencent.mm.pluginsdk.model.app;

import android.graphics.BitmapFactory;
import android.util.Base64;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.autogen.events.AppBrandOuterMenuClickReportEvent;
import com.tencent.mm.autogen.events.WebviewReportPublisherIdEvent;
import com.tencent.mm.autogen.mmdata.rpt.SendFileWithSourceStruct;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import dl.v20;
import java.io.IOException;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import nt0.n8;
import nt0.s9;
import org.chromium.net.NetError;
import wq4.bm5;
import wq4.cm5;
import wq4.g8;
import wq4.q06;
import wq4.s06;

/* loaded from: classes7.dex */
public class z3 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, hs.d0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f178933d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f178934e;

    /* renamed from: f */
    public final long f178935f;

    /* renamed from: g */
    public final String f178936g;

    /* renamed from: h */
    public final String f178937h;

    /* renamed from: i */
    public final dm.g f178938i;

    /* renamed from: m */
    public final d f178939m;

    /* renamed from: n */
    public i8 f178940n;

    /* renamed from: o */
    public final boolean f178941o;

    /* renamed from: p */
    public final int f178942p;

    /* renamed from: q */
    public final a f178943q;

    /* renamed from: r */
    public WebviewReportPublisherIdEvent f178944r;

    /* renamed from: s */
    public AppBrandOuterMenuClickReportEvent f178945s;

    /* renamed from: t */
    public final y3 f178946t;

    public z3(String str, long j16, boolean z16, dm.g gVar, y3 y3Var, String str2, d dVar) {
        this.f178935f = 0L;
        this.f178936g = "";
        this.f178938i = null;
        this.f178939m = null;
        this.f178940n = null;
        this.f178941o = false;
        this.f178942p = 0;
        this.f178946t = null;
        this.f178935f = j16;
        this.f178936g = str;
        this.f178937h = str2;
        this.f178938i = gVar;
        this.f178946t = y3Var;
        this.f178941o = z16;
        this.f178939m = dVar;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new bm5();
        lVar.f66575b = new cm5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/sendappmsg";
        lVar.f66577d = 222;
        lVar.f66578e = 107;
        lVar.f66579f = 1000000107;
        this.f178933d = lVar.a();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendAppMsgForCdn", "summerbig NetSceneSendAppMsgForCdn msgId[%d], sceneResult[%s], sessionId[%s], attachInfo[%s]. stack[%s]", Long.valueOf(j16), gVar, str2, dVar, new com.tencent.mm.sdk.platformtools.c4());
        ((ConcurrentHashMap) l5.ma().f178706e).put(Integer.valueOf(hashCode()), new Object());
    }

    @Override // hs.d0
    public long a() {
        return this.f178935f;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) throws IOException {
        int i16;
        int i17;
        int i18;
        String str;
        String str2;
        tn0.b bVar;
        this.f178934e = u0Var;
        String str3 = this.f178936g;
        long j16 = this.f178935f;
        i8 i8VarCh = sn0.g0.ch(str3, j16);
        this.f178940n = i8VarCh;
        y3 y3Var = this.f178946t;
        if (i8VarCh == null || i8VarCh.getMsgId() != j16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSendAppMsgForCdn", "summerbig cdntra doscene msginfo null id:%d", Long.valueOf(j16));
            y3Var.a(3, -1);
            return -1;
        }
        rn0.q qVarU = rn0.q.u(this.f178940n.j());
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSendAppMsgForCdn", "summerbig cdntra doscene AppMessage.Content.parse null id:%d", Long.valueOf(j16));
            y3Var.a(3, -1);
            return -1;
        }
        if (qVarU.f347435i == 6 && this.f178940n.getType() == 10000) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSendAppMsgForCdn", "stop send revoke msg(%s)", Long.valueOf(this.f178940n.getMsgId()));
            return -1;
        }
        if (qVarU.f347435i == 6 && ((this.f178940n.P0() <= 0 || this.f178940n.S0() != 2) && (bVar = (tn0.b) qVarU.x(tn0.b.class)) != null && (bVar.f365970b != 0 || !x8.K0(bVar.f365971c)))) {
            bVar.f365970b = 0L;
            bVar.f365971c = "";
            this.f178940n.g1(rn0.q.t(qVarU, null, null));
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().sb(this.f178940n.getMsgId(), this.f178940n);
        }
        com.tencent.mm.modelbase.o oVar = this.f178933d;
        bm5 bm5Var = (bm5) oVar.f66620a.f66594a;
        g8 g8Var = new g8();
        g8Var.f399674e = qVarU.f347415d;
        g8Var.f399680n = this.f178940n.V0() + this.f178940n.getMsgId() + ExifInterface.GPS_DIRECTION_TRUE + this.f178940n.getCreateTime();
        g8Var.f399679m = (int) x8.i1();
        g8Var.f399676g = this.f178940n.V0();
        g8Var.f399673d = nt0.w1.s();
        g8Var.f399677h = qVarU.f347435i;
        g8Var.f399675f = qVarU.f347419e;
        g8Var.f399682p = qVarU.f347471r;
        String strA = ((ti1.d1) on.a.f321068a).a(this.f178940n);
        if (x8.K0(strA)) {
            g8Var.f399684r = s9.a(this.f178940n.G);
        } else {
            g8Var.f399684r = strA;
        }
        g8Var.f399685s = qVarU.F1;
        g8Var.f399686t = qVarU.G1;
        g8Var.f399687u = qVarU.H1;
        a aVar = this.f178943q;
        if (aVar != null) {
            g8Var.f399688v = aVar.f178584a;
            g8Var.f399689w = aVar.f178585b;
        }
        bm5Var.f395733q = this.f178942p;
        nt0.i2 i2VarA = b45.c1.a(this.f178937h);
        if (i2VarA != null) {
            WebviewReportPublisherIdEvent webviewReportPublisherIdEvent = new WebviewReportPublisherIdEvent();
            this.f178944r = webviewReportPublisherIdEvent;
            String str4 = qVarU.f347439j;
            v20 v20Var = webviewReportPublisherIdEvent.f52336g;
            v20Var.f214320e = str4;
            v20Var.f214316a = i2VarA.f("prePublishId", "");
            this.f178944r.f52336g.f214318c = i2VarA.f("preUsername", "");
            this.f178944r.f52336g.f214319d = i2VarA.f("preChatName", "");
            this.f178944r.f52336g.f214321f = i2VarA.e("preMsgIndex", 0);
            this.f178944r.f52336g.f214325j = i2VarA.e("sendAppMsgScene", 0);
            this.f178944r.f52336g.f214326k = i2VarA.e("getA8KeyScene", 0);
            this.f178944r.f52336g.f214327l = i2VarA.f("referUrl", null);
            this.f178944r.f52336g.f214328m = i2VarA.f("adExtStr", null);
            this.f178944r.f52336g.f214322g = this.f178940n.V0();
            v20 v20Var2 = this.f178944r.f52336g;
            v20Var2.f214329n = qVarU.f347423f;
            v20Var2.f214330o = qVarU.f347427g;
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.storage.o3) n8.b().r()).n(this.f178940n.V0(), true);
            if (d3VarN != null) {
                this.f178944r.f52336g.f214323h = d3VarN.k2();
            }
            this.f178944r.f52336g.f214324i = ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(this.f178940n.V0());
            if (qVarU.V1 != null) {
                s06 s06Var = new s06();
                try {
                    s06Var.parseFrom(Base64.decode(qVarU.V1, 0));
                    q06 q06Var = s06Var.f409492f;
                    str2 = q06Var != null ? q06Var.f407875d : "";
                } catch (Exception unused) {
                }
                Locale locale = Locale.US;
                v20 v20Var3 = this.f178944r.f52336g;
                String str5 = v20Var3.f214316a;
                String str6 = v20Var3.f214318c;
                String str7 = v20Var3.f214319d;
                bm5Var.f395729m = String.format(locale, "prePublishId=%s&preUserName=%s&preChatName=%s&preChatType=%d&getA8KeyScene=%d&sourceAppId=%s", str5, str6, str7, Integer.valueOf(nt0.e2.a(str6, str7)), Integer.valueOf(this.f178944r.f52336g.f214326k), str2);
            } else {
                str2 = "";
                Locale locale2 = Locale.US;
                v20 v20Var32 = this.f178944r.f52336g;
                String str52 = v20Var32.f214316a;
                String str62 = v20Var32.f214318c;
                String str72 = v20Var32.f214319d;
                bm5Var.f395729m = String.format(locale2, "prePublishId=%s&preUserName=%s&preChatName=%s&preChatType=%d&getA8KeyScene=%d&sourceAppId=%s", str52, str62, str72, Integer.valueOf(nt0.e2.a(str62, str72)), Integer.valueOf(this.f178944r.f52336g.f214326k), str2);
            }
        }
        if (i2VarA == null || qVarU.f347435i != 33) {
            i16 = 0;
        } else {
            this.f178945s = new AppBrandOuterMenuClickReportEvent();
            int iE = i2VarA.e("fromScene", 1);
            this.f178945s.f51329g.f214425d = iE;
            i2VarA.e("appservicetype", 0);
            this.f178945s.f51329g.getClass();
            String strF = i2VarA.f("preChatName", "");
            if (2 == iE) {
                String strF2 = i2VarA.f("preUsername", "");
                this.f178945s.f51329g.f214427f = strF + ":" + strF2;
            } else {
                this.f178945s.f51329g.f214427f = strF;
            }
            String strV0 = this.f178940n.V0();
            i16 = 0;
            boolean zD = i2VarA.d("moreRetrAction", false);
            if (strV0.endsWith("@chatroom")) {
                this.f178945s.f51329g.f214429h = zD ? 5 : 2;
            } else {
                this.f178945s.f51329g.f214429h = zD ? 4 : 1;
            }
            dl.w wVar = this.f178945s.f51329g;
            wVar.f214426e = qVarU.f347494w2 + 1;
            wVar.f214428g = qVarU.f347426f2;
            wVar.f214422a = qVarU.f347430g2;
            wVar.f214423b = qVarU.f347434h2;
            wVar.f214424c = qVarU.f347498x2;
            wVar.f214431j = x8.i1();
            dl.w wVar2 = this.f178945s.f51329g;
            wVar2.f214432k = 1;
            wVar2.f214433l = qVarU.f347446k2;
        }
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.o0 o0VarYa = com.tencent.mm.modelimage.c2.ya();
        i8 i8Var = this.f178940n;
        BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(o0VarYa.k3(i8Var, v55.w.f378984i, i8Var.I0()));
        if (optionsJ0 != null) {
            i18 = optionsJ0.outWidth;
            i17 = optionsJ0.outHeight;
        } else {
            i17 = i16;
            i18 = i17;
        }
        dm.g gVar = this.f178938i;
        if (gVar.b()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendAppMsgForCdn", "summersafecdn app sceneResult crc[%d], safecdn[%b], hitcachetype[%d], aeskey[%s]", Integer.valueOf(gVar.field_filecrc), Boolean.valueOf(gVar.field_upload_by_safecdn), Integer.valueOf(gVar.field_UploadHitCacheType), gVar.field_aesKey);
            gVar.field_aesKey = "";
            bm5Var.f395730n = 1;
        }
        bm5Var.f395731o = gVar.field_filecrc;
        if (this.f178941o) {
            str = "@cdn_" + gVar.field_fileId + "_" + gVar.field_aesKey + "_1";
        } else {
            str = null;
        }
        g8Var.f399678i = rn0.q.s(qVarU, str, gVar, i18, i17);
        bm5Var.f395723d = g8Var;
        d dVar = this.f178939m;
        if (dVar != null && (qVarU.f347479t != 0 || qVarU.f347447l > 26214400)) {
            bm5Var.f395728i = dVar.field_signature;
            bm5Var.f395727h = 7;
        }
        bm5Var.f395726g = qVarU.f347475s;
        if (x8.K0(gVar.field_filemd5)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendAppMsgForCdn", "summerbig sceneResult filemd5 is null use content.filemd5[%s]", qVarU.f347475s);
        } else {
            bm5Var.f395726g = gVar.field_filemd5;
        }
        if (((PluginMessengerFoundation) ((r53.q3) bv4.n0.c(r53.q3.class))).fa(this.f178940n.V0())) {
            bm5Var.f395734r = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().X(this.f178940n.V0());
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendAppMsgForCdn", "summerbig file md5[%s], HitMd5[%d], signature[%s], type[%d], sceneResult[%s], fromScene[%s]", bm5Var.f395726g, Integer.valueOf(bm5Var.f395730n), x8.G1(bm5Var.f395728i), Integer.valueOf(bm5Var.f395727h), this.f178938i, bm5Var.f395729m);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendAppMsgForCdn", "Req MsgSource %s", bm5Var.f395723d.f399684r);
        return dispatch(sVar, oVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getDispatchInterceptRet(com.tencent.mm.network.s sVar, com.tencent.mm.network.v0 v0Var, com.tencent.mm.network.l0 l0Var) {
        return dv0.d1.a(new g73.a(this.f178935f, this.f178936g), this) ? NetError.ERR_SSL_BAD_RECORD_MAC_ALERT : super.getDispatchInterceptRet(sVar, v0Var, l0Var);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 222;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        String strT;
        com.tencent.mm.modelbase.o oVar = (com.tencent.mm.modelbase.o) v0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendAppMsgForCdn", "summerbig cdntra onGYNetEnd [%d,%d,%s] msgId:%d, oldContent[%s], newContent[%s]", Integer.valueOf(i17), Integer.valueOf(i18), str, Long.valueOf(this.f178935f), x8.G1(this.f178940n.j()), ((bm5) oVar.f66620a.f66594a).f395723d.f399678i);
        cm5 cm5Var = (cm5) oVar.f66621b.f66604a;
        if (cm5Var != null && (i17 == 4 || (i17 == 0 && i18 == 0))) {
            ((PluginMessengerFoundation) ((r53.q3) bv4.n0.c(r53.q3.class))).ga(cm5Var.f396574q);
        }
        i8 i8VarCh = sn0.g0.ch(this.f178940n.V0(), this.f178940n.getMsgId());
        if (i17 != 0 || i18 != 0) {
            if (i17 == 4 && i18 == 102) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneSendAppMsgForCdn", "summersafecdn MM_ERR_GET_AESKEY_FAILED", null);
                this.f178934e.onSceneEnd(i17, i18, str, this);
                this.f178946t.a(i17, i18);
                return;
            }
            i8VarCh.C1(5);
            ms.a.e(i8VarCh.getMsgId(), ms.a.c(i18, i17, str, 222));
            ((k8) n8.b().v()).vb(i8VarCh.getMsgId(), i8VarCh, true);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSendAppMsgForCdn", "summerbig send app msg failed, err=" + i17 + "," + i18, null);
            this.f178934e.onSceneEnd(i17, i18, str, this);
            this.f178946t.a(i17, i18);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendAppMsgForCdn", "summersafecdn svrid[%d]. aeskey[%s], old content[%s]", Long.valueOf(cm5Var.f396571n), cm5Var.f396572o, x8.G1(i8VarCh.j()));
        dm.g gVar = this.f178938i;
        if (gVar != null && gVar.b()) {
            if (x8.K0(cm5Var.f396572o)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneSendAppMsgForCdn", "summersafecdn need aeskey but ret null", null);
            } else {
                rn0.q qVarU = rn0.q.u(i8VarCh.j());
                if (qVarU != null) {
                    qVarU.S = cm5Var.f396572o;
                    i8VarCh.g1(rn0.q.t(qVarU, null, null));
                    if (qVarU.f347435i == 5 && qVarU.I == 0) {
                        i8VarCh.g1(y0.a(0, i8VarCh.V0(), i8VarCh.J0() == 1, i8VarCh.j()));
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSendAppMsgForCdn", "summersafecdn aeskey[%s], new content[%s]", cm5Var.f396572o, x8.G1(i8VarCh.j()));
            }
        }
        i8VarCh.C1(2);
        i8VarCh.v1(cm5Var.f396571n);
        s9.O(i8VarCh, cm5Var.f396573p, false);
        ((k8) n8.b().v()).vb(i8VarCh.getMsgId(), i8VarCh, true);
        ((oh3.u1) ((a80.i) bv4.n0.c(a80.i.class))).da(i8VarCh.getMsgId());
        com.tencent.mm.modelstat.h.f67379f.e(i8VarCh, rn0.u.a(i8VarCh));
        ((gs.e) ((hs.y) bv4.n0.c(hs.y.class))).Ia(i8VarCh, true);
        this.f178934e.onSceneEnd(i17, i18, str, this);
        this.f178946t.a(i17, i18);
        if (i8VarCh.q2()) {
            kp4.g gVar2 = kp4.g.f293499a;
            if (i8VarCh.getMsgId() > 0) {
                String strV0 = i8VarCh.V0();
                if (!(strV0 == null || wk5.n0.K(strV0))) {
                    Integer num = (Integer) kp4.g.f293501c.remove(new g73.a(i8VarCh.getMsgId(), i8VarCh.V0()));
                    if (num == null) {
                        num = 0;
                    }
                    kotlin.jvm.internal.o.d(num);
                    int iIntValue = num.intValue();
                    bn4.b bVar = new bn4.b();
                    String strJ = i8VarCh.j();
                    String str2 = "";
                    if (strJ == null) {
                        strJ = "";
                    }
                    bVar.fromXml(strJ);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSourceReporter", "reportSendFinish " + bVar.getString(bVar.f437858d + 2) + ' ' + iIntValue + ", " + i8VarCh.getMsgId() + ", " + i8VarCh.V0() + ", " + i8VarCh.P0(), null);
                    kp4.g.f293500b.clear();
                    SendFileWithSourceStruct sendFileWithSourceStruct = new SendFileWithSourceStruct();
                    sendFileWithSourceStruct.f57282d = sendFileWithSourceStruct.b("ToUsername", i8VarCh.V0(), true);
                    int i19 = bVar.f17155e;
                    int i26 = i19 + 8;
                    bn4.a aVar = (bn4.a) bVar.getCustom(i26);
                    sendFileWithSourceStruct.f57283e = aVar != null ? aVar.getLong(aVar.f437857d + 0) : 0L;
                    bn4.a aVar2 = (bn4.a) bVar.getCustom(i26);
                    if (aVar2 != null && (strT = aVar2.t()) != null) {
                        str2 = strT;
                    }
                    sendFileWithSourceStruct.f57284f = sendFileWithSourceStruct.b("FileExt", str2, true);
                    sendFileWithSourceStruct.f57285g = iIntValue;
                    sendFileWithSourceStruct.f57286h = sendFileWithSourceStruct.b("FileId", bVar.getString(i19 + 24) + '_' + i8VarCh.getCreateTime(), true);
                    sendFileWithSourceStruct.f57287i = sendFileWithSourceStruct.b("MsgSvrId", String.valueOf(i8VarCh.P0()), true);
                    sendFileWithSourceStruct.k();
                }
            }
        }
        WebviewReportPublisherIdEvent webviewReportPublisherIdEvent = this.f178944r;
        if (webviewReportPublisherIdEvent != null && !x8.K0(webviewReportPublisherIdEvent.f52336g.f214320e)) {
            this.f178944r.f52336g.f214317b = "msg_" + Long.toString(cm5Var.f396571n);
            this.f178944r.e();
        }
        AppBrandOuterMenuClickReportEvent appBrandOuterMenuClickReportEvent = this.f178945s;
        if (appBrandOuterMenuClickReportEvent != null) {
            appBrandOuterMenuClickReportEvent.f51329g.f214430i = "msg_" + i8VarCh.P0();
            this.f178945s.e();
        }
        rn0.q qVarU2 = rn0.q.u(i8VarCh.j());
        if (qVarU2 != null) {
            if (com.tencent.mm.storage.d3.A4(i8VarCh.V0())) {
                rn0.a aVar3 = (rn0.a) qVarU2.x(rn0.a.class);
                if (aVar3 != null && aVar3.K) {
                    km.j0.a(i8VarCh, qVarU2);
                }
                ((nm.j) ((nm.i) bv4.n0.c(nm.i.class))).Ca(i8VarCh);
            }
            if (qVarU2.f347435i == 6) {
                ((rd5.t0) rd5.t0.f344539d).g(new vz4.x(qVarU2, i8VarCh, 6));
            }
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }

    public z3(String str, long j16, boolean z16, dm.g gVar, y3 y3Var, String str2, d dVar, int i16, a aVar) {
        this(str, j16, z16, gVar, y3Var, str2, dVar);
        this.f178942p = i16;
        this.f178943q = aVar;
    }
}

package xp;

import ah0.v;
import android.net.Uri;
import android.webkit.URLUtil;
import com.tencent.mm.autogen.mmdata.rpt.AbnormalEmoticonClientReportStruct;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import com.tencent.mm.storage.r4;
import di5.p;
import iw1.d0;
import iw1.e0;
import java.io.IOException;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import ph5.b0;
import ph5.z;
import qt1.s;
import rg0.j1;
import wk5.n0;
import wq4.af0;
import wq4.yd;

/* loaded from: classes10.dex */
public final class l implements u0 {

    /* renamed from: d */
    public final EmojiInfo f425770d;

    /* renamed from: e */
    public final p f425771e;

    /* renamed from: f */
    public final String f425772f;

    /* renamed from: g */
    public final du1.h f425773g;

    public l(EmojiInfo emojiInfo, p callback) throws IOException {
        o.g(emojiInfo, "emojiInfo");
        o.g(callback, "callback");
        this.f425770d = emojiInfo;
        this.f425771e = callback;
        this.f425772f = "MicroMsg.EmojiFetcherConfigRetriever";
        LinkedList linkedList = new LinkedList();
        linkedList.add(emojiInfo.getMd5());
        boolean zIsValidUrl = false;
        this.f425773g = new du1.h(linkedList, 0);
        j jVarA = a(emojiInfo);
        String str = jVarA.f425764b;
        boolean z16 = true;
        if (str.length() == 0) {
            m2.j("MicroMsg.EmojiFetcherConfigRetriever", "config retriever: db url is empty", null);
        } else {
            boolean zB = b(str);
            try {
                zIsValidUrl = URLUtil.isValidUrl(str);
            } catch (Exception e16) {
                m2.s("MicroMsg.EmojiFetcherConfigRetriever", "isUrlValid: " + e16, null);
            }
            if (!zIsValidUrl) {
                m2.s("MicroMsg.EmojiFetcherConfigRetriever", "url invalid ".concat(str), null);
            }
            if (zIsValidUrl) {
                z16 = zB;
            }
        }
        if (!z16) {
            this.f425771e.invoke(Boolean.TRUE, jVarA);
            return;
        }
        m2.j(this.f425772f, "config retriever: db url is empty", null);
        nt1.f.a(9L, 1L);
        j1.n().f345592b.a(697, this);
        j1.n().f345592b.g(this.f425773g);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final xp.j a(com.tencent.mm.storage.emotion.EmojiInfo r9) {
        /*
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r9.X0()
            r0.append(r1)
            java.lang.String r1 = "_temp"
            r0.append(r1)
            java.lang.String r5 = r0.toString()
            boolean r0 = xp.n.b(r9)
            java.lang.String r1 = ""
            r2 = 0
            java.lang.String r3 = "createFetcherConfig: "
            java.lang.String r4 = r8.f425772f
            if (r0 == 0) goto L44
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r3)
            java.lang.String r3 = r9.getMd5()
            r0.append(r3)
            java.lang.String r3 = " use wxam"
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r2)
            java.lang.String r0 = r9.field_externUrl
            java.lang.String r2 = "field_externUrl"
            kotlin.jvm.internal.o.f(r0, r2)
            r2 = 2
            goto Lc9
        L44:
            boolean r0 = xp.n.a(r9)
            r6 = 1
            if (r0 == 0) goto L6c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r3)
            java.lang.String r3 = r9.getMd5()
            r0.append(r3)
            java.lang.String r3 = " use encrypt"
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r2)
            java.lang.String r0 = r9.field_encrypturl
            java.lang.String r2 = "field_encrypturl"
            kotlin.jvm.internal.o.f(r0, r2)
            r2 = r6
            goto Lc9
        L6c:
            java.lang.String r0 = r9.field_cdnUrl
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            r7 = 0
            if (r0 != 0) goto L95
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r3)
            java.lang.String r3 = r9.getMd5()
            r0.append(r3)
            java.lang.String r3 = " use cdn url"
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r2)
            java.lang.String r0 = r9.field_cdnUrl
            java.lang.String r2 = "field_cdnUrl"
            kotlin.jvm.internal.o.f(r0, r2)
            goto Lcd
        L95:
            java.lang.String r0 = r9.field_tpurl
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto La6
            java.lang.String r0 = r9.field_aeskey
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            if (r0 != 0) goto La6
            goto La7
        La6:
            r6 = r7
        La7:
            if (r6 == 0) goto Lcc
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r3)
            java.lang.String r3 = r9.getMd5()
            r0.append(r3)
            java.lang.String r3 = " use tp url"
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r2)
            java.lang.String r0 = r9.field_tpurl
            java.lang.String r2 = "field_tpurl"
            kotlin.jvm.internal.o.f(r0, r2)
            r2 = 3
        Lc9:
            r4 = r0
            r7 = r2
            goto Lce
        Lcc:
            r0 = r1
        Lcd:
            r4 = r0
        Lce:
            xp.j r0 = new xp.j
            java.lang.String r2 = r9.field_tpauthkey
            if (r2 != 0) goto Ld6
            r6 = r1
            goto Ld7
        Ld6:
            r6 = r2
        Ld7:
            r2 = r0
            r3 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: xp.l.a(com.tencent.mm.storage.emotion.EmojiInfo):xp.j");
    }

    public final boolean b(String str) throws IOException {
        StringBuilder sb6;
        String strY;
        boolean z16;
        boolean z17;
        String str2 = this.f425772f;
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("EmojiUpdateUrlDomain");
        String[] strArrSplit = x8.K0(strD) ? null : strD.split(",");
        try {
            String host = Uri.parse(str).getHost();
            if (strArrSplit != null) {
                try {
                    if (z.E(strArrSplit, host)) {
                        m2.j(str2, "config retriever: blocked host:" + host + ", list:" + z.Y(strArrSplit, null, null, null, 0, null, null, 63, null), null);
                        return true;
                    }
                } catch (Exception e16) {
                    e = e16;
                    StringBuilder sb7 = new StringBuilder("isUrlBlocked: error ");
                    sb7.append(e);
                    sb7.append("; url ");
                    sb7.append(str);
                    sb7.append(", list:");
                    if (strArrSplit != null) {
                        sb6 = sb7;
                        strY = z.Y(strArrSplit, null, null, null, 0, null, null, 63, null);
                    } else {
                        sb6 = sb7;
                        strY = null;
                    }
                    sb6.append(strY);
                    m2.j(str2, sb6.toString(), null);
                    if (strArrSplit == null) {
                        return false;
                    }
                    int length = strArrSplit.length;
                    int i16 = 0;
                    while (true) {
                        if (i16 >= length) {
                            z16 = false;
                            z17 = false;
                            break;
                        }
                        String str3 = strArrSplit[i16];
                        o.d(str3);
                        z16 = false;
                        if (n0.A(str, str3, false, 2, null)) {
                            z17 = true;
                            break;
                        }
                        i16++;
                    }
                    if (z17) {
                        return true;
                    }
                    return z16;
                }
            }
            return false;
        } catch (Exception e17) {
            e = e17;
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 scene) {
        o.g(scene, "scene");
        int type = scene.getType();
        String str2 = this.f425772f;
        m2.j(str2, "onSceneEnd: " + i16 + ", " + i17 + ", " + type, null);
        if (type == 697) {
            du1.h hVar = this.f425773g;
            if (o.b(scene, hVar)) {
                j1.n().f345592b.s(697, this);
                yd ydVarL = hVar.L();
                LinkedList linkedList = ydVarL != null ? ydVarL.f415114g : null;
                boolean z16 = linkedList == null || linkedList.isEmpty();
                p pVar = this.f425771e;
                EmojiInfo emojiInfo = this.f425770d;
                if (z16) {
                    if (i16 == 0 && i17 == 0) {
                        m2.j(str2, "onSceneEnd: response list is empty", null);
                        g0.INSTANCE.z(164L, 11L);
                        AbnormalEmoticonClientReportStruct abnormalEmoticonClientReportStruct = new AbnormalEmoticonClientReportStruct();
                        abnormalEmoticonClientReportStruct.f52351d = abnormalEmoticonClientReportStruct.b("Md5", emojiInfo.getMd5(), true);
                        abnormalEmoticonClientReportStruct.f52352e = 5L;
                        abnormalEmoticonClientReportStruct.k();
                        if ((((oy1.e) ((e0) bv4.n0.c(e0.class))).sa(d0.clicfg_emoji_sync_test, 0) & 4) > 0 && ru1.m.k(emojiInfo)) {
                            j1.n().f345592b.g(new du1.g(0, 2, b0.c(emojiInfo.getMd5()), null));
                            r4.f().c().J1(b0.c(emojiInfo.getMd5()), 0);
                        }
                    }
                    pVar.invoke(Boolean.FALSE, null);
                    return;
                }
                EmojiInfo emojiInfoX1 = r4.f().c().X1(emojiInfo.getMd5());
                if (emojiInfoX1 == null) {
                    emojiInfoX1 = emojiInfo;
                }
                ru1.m.a((af0) ydVarL.f415114g.get(0), emojiInfoX1);
                ru1.m.a((af0) ydVarL.f415114g.get(0), emojiInfo);
                j jVarA = a(emojiInfoX1);
                String str3 = jVarA.f425764b;
                if (!(str3.length() > 0)) {
                    pVar.invoke(Boolean.FALSE, null);
                    return;
                }
                if (b(str3)) {
                    AbnormalEmoticonClientReportStruct abnormalEmoticonClientReportStruct2 = new AbnormalEmoticonClientReportStruct();
                    abnormalEmoticonClientReportStruct2.f52351d = abnormalEmoticonClientReportStruct2.b("Md5", emojiInfo.getMd5(), true);
                    abnormalEmoticonClientReportStruct2.f52352e = 4L;
                    abnormalEmoticonClientReportStruct2.k();
                }
                ((gz.g) ((s) bv4.n0.c(s.class))).fa().m(emojiInfoX1);
                v.K("EmojiFetcherConfigRetriever_onSceneEnd", true, new k(this, jVarA));
            }
        }
    }
}

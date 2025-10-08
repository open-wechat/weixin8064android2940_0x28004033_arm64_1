package com.tencent.mm.ui.chatting.component;

import android.content.res.Configuration;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;

@ym.c(exportInterface = hx4.p.class)
/* loaded from: classes7.dex */
public class o2 extends a implements hx4.p {

    /* renamed from: e */
    public Boolean f187871e;

    /* renamed from: f */
    public String f187872f;

    /* renamed from: g */
    public String f187873g;

    /* renamed from: i */
    public String f187875i;

    /* renamed from: h */
    public boolean f187874h = false;

    /* renamed from: m */
    public boolean f187876m = false;

    /* renamed from: n */
    public String f187877n = "";

    /* renamed from: o */
    public String f187878o = "";

    /* renamed from: p */
    public String f187879p = "";

    /* renamed from: q */
    public String f187880q = "";

    /* renamed from: r */
    public int f187881r = 0;

    /* renamed from: s */
    public volatile int f187882s = 1;

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChattingBizHalfScreenComponent", "reset", null);
        this.f187875i = null;
        this.f187873g = null;
        this.f187872f = null;
        ((cs.g) ((ds.n0) bv4.n0.c(ds.n0.class))).getClass();
        com.tencent.mm.pluginsdk.ui.tools.p0.b("", "");
    }

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void I(nx4.c cVar) {
        super.I(cVar);
        i0();
    }

    @Override // ym.d
    public void O(Configuration configuration) {
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        i0();
        ds.n0 n0Var = (ds.n0) bv4.n0.c(ds.n0.class);
        String str = this.f187873g;
        String str2 = this.f187875i;
        ((cs.g) n0Var).getClass();
        com.tencent.mm.pluginsdk.ui.tools.p0.b(str, str2);
    }

    public final void i0() {
        if (this.f187871e == null) {
            try {
                this.f187871e = this.f186947d.f315264l.getBooleanExtra("key_biz_half_screen_chat_style", false);
                String stringExtra = this.f186947d.f315264l.getStringExtra("key_biz_half_screen_chat_refer_info");
                this.f187872f = stringExtra;
                if (stringExtra == null) {
                    this.f187872f = "";
                }
                o0();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChattingBizHalfScreenComponent", "checkAndInitBizHalfScreenChattingStyle mIsBizHalfScreenStyle: %s, mReferInfo:%s", this.f187871e, this.f187872f);
            } catch (Exception e16) {
                this.f187871e = Boolean.FALSE;
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingUI.ChattingBizHalfScreenComponent", e16, "checkAndInitBizHalfScreenChattingStyle", new Object[0]);
            }
        }
        this.f187876m = this.f186947d.f315264l.getBooleanExtra("key_template_history_msg", false).booleanValue();
    }

    public void j0() {
        i0();
        if (this.f187871e.booleanValue()) {
            ((cs.g) ((ds.n0) bv4.n0.c(ds.n0.class))).getClass();
            com.tencent.mm.pluginsdk.ui.tools.p0.a();
        }
    }

    public final int k0(lf0.g gVar, String str) throws NumberFormatException {
        int i16 = 0;
        if (gVar == null || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.ChattingBizHalfScreenComponent", "getJsonIntValue param is illegal:" + str, null);
            return 0;
        }
        try {
            i16 = Integer.parseInt(gVar.optString(str));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingUI.ChattingBizHalfScreenComponent", e16, "getJsonIntValue", new Object[0]);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChattingBizHalfScreenComponent", "getJsonIntValue key:" + str + ", value:" + i16, null);
        return i16;
    }

    public final String l0(lf0.g gVar, String str) {
        if (gVar == null || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.ChattingBizHalfScreenComponent", "getJsonStringValue param is illegal:" + str, null);
            return "";
        }
        String strOptString = gVar.optString(str);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChattingBizHalfScreenComponent", "getJsonStringValue key:" + str + ", value:" + strOptString, null);
        return strOptString;
    }

    public int m0() {
        i0();
        if (!this.f187871e.booleanValue()) {
            return 0;
        }
        ((cs.g) ((ds.n0) bv4.n0.c(ds.n0.class))).getClass();
        com.tencent.mm.sdk.platformtools.r4 r4Var = com.tencent.mm.pluginsdk.ui.tools.p0.f181379a;
        return is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 80) + com.tencent.mm.ui.nk.i(this.f186947d.g(), 0);
    }

    public long n0() {
        i0();
        if (!this.f187871e.booleanValue() || this.f187882s == 3) {
            return 0L;
        }
        ds.n0 n0Var = (ds.n0) bv4.n0.c(ds.n0.class);
        String articleIdentity = this.f187873g;
        ((cs.g) n0Var).getClass();
        com.tencent.mm.sdk.platformtools.r4 r4Var = com.tencent.mm.pluginsdk.ui.tools.p0.f181379a;
        kotlin.jvm.internal.o.g(articleIdentity, "articleIdentity");
        try {
            String str = "late" + com.tencent.mm.pluginsdk.ui.tools.p0.f181380b;
            com.tencent.mm.sdk.platformtools.r4 r4Var2 = com.tencent.mm.pluginsdk.ui.tools.p0.f181379a;
            long j16 = r4Var2 != null ? r4Var2.getLong(str, 0L) : 0L;
            if (j16 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizHalfScreenChattingUtil", "getMsgFoldTime latestTime == 0 fold all msg  articleIdentity:".concat(articleIdentity), null);
            } else {
                long jA = nt0.kc.a();
                if (jA - j16 <= 86400000) {
                    String str2 = "early" + com.tencent.mm.pluginsdk.ui.tools.p0.f181380b;
                    com.tencent.mm.sdk.platformtools.r4 r4Var3 = com.tencent.mm.pluginsdk.ui.tools.p0.f181379a;
                    long j17 = (jA - (r4Var3 != null ? r4Var3.getLong(str2, 0L) : 0L)) + 100;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizHalfScreenChattingUtil", "getMsgFoldTime  articleIdentity:" + articleIdentity + "  result:" + j17, null);
                    return j17;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizHalfScreenChattingUtil", "getMsgFoldTime fold all msg  articleIdentity:".concat(articleIdentity), null);
            }
            return 10L;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.BizHalfScreenChattingUtil", e16, "getMsgFoldTime", new Object[0]);
            return 0L;
        }
    }

    public final void o0() {
        if (com.tencent.mm.sdk.platformtools.x8.K0(this.f187872f)) {
            return;
        }
        try {
            lf0.g gVar = new lf0.g(this.f187872f);
            String strL0 = l0(gVar, "biz");
            String strL02 = l0(gVar, "mid");
            String strL03 = l0(gVar, "idx");
            this.f187881r = k0(gVar, "itemShowType");
            this.f187877n = l0(gVar, "pageUrl");
            this.f187878o = l0(gVar, FFmpegMetadataRetriever.METADATA_KEY_TITLE);
            this.f187879p = l0(gVar, "desc");
            this.f187880q = l0(gVar, "cover");
            this.f187873g = strL0 + strL02 + strL03 + this.f187881r;
            this.f187875i = "<mppageidentity><bizid>" + strL0 + "</bizid><mid>" + strL02 + "</mid><idx>" + strL03 + "</idx><itemshowtype>" + this.f187881r + "</itemshowtype></mppageidentity>";
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingUI.ChattingBizHalfScreenComponent", e16, "", new Object[0]);
            this.f187873g = "";
            this.f187875i = "";
        }
    }

    public boolean p0() {
        i0();
        return this.f187871e.booleanValue();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void w() {
        i0();
        if (this.f187871e.booleanValue()) {
            ds.n0 n0Var = (ds.n0) bv4.n0.c(ds.n0.class);
            String str = this.f187873g;
            String str2 = this.f187875i;
            ((cs.g) n0Var).getClass();
            com.tencent.mm.pluginsdk.ui.tools.p0.b(str, str2);
        }
    }
}

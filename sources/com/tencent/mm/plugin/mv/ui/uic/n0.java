package com.tencent.mm.plugin.mv.ui.uic;

import android.content.Intent;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.MvEnterReportStruct;
import com.tencent.mm.ui.component.UIComponent;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.i72;
import wq4.qh4;
import wq4.uh4;
import wq4.vh4;

/* loaded from: classes9.dex */
public final class n0 extends UIComponent implements com.tencent.mm.modelbase.u0 {
    public String A;
    public String B;
    public int C;
    public boolean D;
    public int E;
    public final LinkedList F;
    public final LinkedList G;

    /* renamed from: d */
    public final String f142490d;

    /* renamed from: e */
    public final String f142491e;

    /* renamed from: f */
    public Integer f142492f;

    /* renamed from: g */
    public String f142493g;

    /* renamed from: h */
    public xa3.u f142494h;

    /* renamed from: i */
    public i72 f142495i;

    /* renamed from: m */
    public da3.h1 f142496m;

    /* renamed from: n */
    public boolean f142497n;

    /* renamed from: o */
    public long f142498o;

    /* renamed from: p */
    public String f142499p;

    /* renamed from: q */
    public final qh4 f142500q;

    /* renamed from: r */
    public boolean f142501r;

    /* renamed from: s */
    public long f142502s;

    /* renamed from: t */
    public boolean f142503t;

    /* renamed from: u */
    public int f142504u;

    /* renamed from: v */
    public yq4.n0 f142505v;

    /* renamed from: w */
    public boolean f142506w;

    /* renamed from: x */
    public uh4 f142507x;

    /* renamed from: y */
    public boolean f142508y;

    /* renamed from: z */
    public int f142509z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f142490d = "MicroMsg.Mv.MusicMvDataUIC";
        this.f142491e = "MicroMsg.Mv.GetLyric";
        this.f142494h = new xa3.u();
        this.f142495i = new i72();
        this.f142497n = true;
        this.f142500q = new qh4();
        this.f142509z = 1;
        this.A = "";
        this.B = "";
        this.E = 2;
        this.F = new LinkedList();
        this.G = new LinkedList();
    }

    public final int B3() {
        iv0.r rVarB = iv0.m.b();
        if (TextUtils.isEmpty(rVarB != null ? rVarB.P : null)) {
            return 1;
        }
        y50.o0 o0Var = (y50.o0) bv4.n0.c(y50.o0.class);
        iv0.r rVarB2 = iv0.m.b();
        String str = rVarB2 != null ? rVarB2.P : null;
        ((x50.i0) o0Var).getClass();
        Integer num = (Integer) ea3.c.f220027d.get(str);
        return ((num != null && num.intValue() == 2) || this.f142509z == 2) ? 2 : 3;
    }

    public final String C3() throws JSONException {
        int i16 = 1;
        String string = this.f142495i.getString(1);
        JSONObject jSONObject = new JSONObject();
        StringBuilder sb6 = new StringBuilder("");
        uh4 uh4Var = this.f142507x;
        if (uh4Var != null && !TextUtils.isEmpty(uh4Var.f411631d)) {
            uh4 uh4Var2 = this.f142507x;
            if (uh4Var2 != null && uh4Var2.f411633f == 1) {
                i16 = 2;
            }
        }
        sb6.append(i16);
        jSONObject.putOpt(string, sb6.toString());
        String string2 = jSONObject.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        return string2;
    }

    public final int D3() {
        return xa3.z.f422013f == 0 ? 1 : 2;
    }

    public final boolean E3(iv0.r rVar) {
        if (rVar == null) {
            return false;
        }
        int i16 = rVar.f272607d;
        Integer num = this.f142492f;
        return num != null && i16 == num.intValue() && kotlin.jvm.internal.o.b(rVar.f272608e, this.f142493g);
    }

    public final void F3() {
        i72 i72Var = this.f142495i;
        String string = i72Var.getString(6);
        if (!(!(string == null || string.length() == 0))) {
            i72Var = null;
        }
        if (i72Var != null) {
            da3.h1 h1VarF = da3.h1.f(i72Var.getString(6), getActivity().getString(R.string.h4r), "", ((x50.o0) ((y50.r0) bv4.n0.c(y50.r0.class))).da(i72Var.getString(4), i72Var.getString(2)), i72Var.getString(1), false, false);
            this.f142496m = h1VarF.e() > 1 ? h1VarF : null;
        }
    }

    public final void G3() {
        yq4.g gVar;
        yq4.n0 n0Var = this.f142505v;
        boolean z16 = n0Var != null && n0Var.f438784d == 2;
        cm3.k kVar = cm3.l.E;
        if (z16 && n0Var != null && (gVar = n0Var.f438786f) != null) {
            q80.a1 a1Var = (q80.a1) bv4.n0.c(q80.a1.class);
            yq4.n0 n0Var2 = this.f142505v;
            kotlin.jvm.internal.o.d(n0Var2);
            ((p80.m0) a1Var).getClass();
            kVar.e(gVar, n0Var2).f25281f = this.f142505v;
        }
        yq4.n0 n0Var3 = this.f142505v;
        if (n0Var3 != null && n0Var3.f438784d == 1) {
            yq4.f0 f0Var = n0Var3 != null ? n0Var3.f438785e : null;
            if (f0Var == null || n0Var3 == null) {
                return;
            }
            q80.a1 a1Var2 = (q80.a1) bv4.n0.c(q80.a1.class);
            long j16 = f0Var.f438725i;
            ((p80.m0) a1Var2).getClass();
            cm3.i iVarG = kVar.g(0L, j16, n0Var3, null);
            if (iVarG == null) {
                return;
            }
            iVarG.f25281f = n0Var3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:378:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:552:0x059b  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r20) {
        /*
            Method dump skipped, instructions count: 1542
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.n0.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() throws JSONException {
        xa3.j0 j0Var;
        long j16;
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        MusicMvMainUIC musicMvMainUIC = (MusicMvMainUIC) d05.z.f207384a.a(activity).a(MusicMvMainUIC.class);
        db3.e eVar = (db3.e) ph5.n0.Y(musicMvMainUIC.f142162g, musicMvMainUIC.f142167o);
        xa3.u uVar = eVar != null ? eVar.f209781d : null;
        xa3.j0 j0Var2 = xa3.j0.f421921a;
        AppCompatActivity context = getActivity();
        i72 songInfo = this.f142495i;
        ca3.t.g().a().a();
        int iD3 = D3();
        int iB3 = B3();
        String strC3 = C3();
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(songInfo, "songInfo");
        vh4 vh4Var = (vh4) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(context, 7, vh4.class);
        if (vh4Var == null) {
            vh4Var = xa3.j0.f421923c;
        }
        MvEnterReportStruct mvEnterReportStruct = new MvEnterReportStruct();
        if (vh4Var != null) {
            mvEnterReportStruct.f56592d = mvEnterReportStruct.b("ContextId", vh4Var.f412525e, true);
            mvEnterReportStruct.f56597i = vh4Var.f412524d;
            mvEnterReportStruct.f56598j = mvEnterReportStruct.b("FromSourceId", vh4Var.f412527g, true);
            mvEnterReportStruct.f56607s = vh4Var.f412528h;
            mvEnterReportStruct.f56609u = vh4Var.f412535r;
            mvEnterReportStruct.f56611w = vh4Var.f412536s;
            mvEnterReportStruct.f56612x = vh4Var.f412537t;
            mvEnterReportStruct.f56613y = vh4Var.f412538u;
            mvEnterReportStruct.f56614z = vh4Var.f412539v;
            if (vh4Var.f412542y == 3) {
                mvEnterReportStruct.A = 3L;
            } else {
                mvEnterReportStruct.A = 2L;
            }
        }
        int i16 = xa3.j0.f421922b;
        if (i16 == 18) {
            mvEnterReportStruct.f56597i = i16;
            Intent intent = context.getIntent();
            mvEnterReportStruct.B = mvEnterReportStruct.b("SceneNote", intent != null ? intent.getStringExtra("key_mv_scene_note") : null, true);
            xa3.j0.f421922b = 0;
        }
        xa3.k0 k0VarB = j0Var2.b(context);
        mvEnterReportStruct.f56604p = k0VarB.f421925a;
        mvEnterReportStruct.f56605q = k0VarB.f421926b;
        mvEnterReportStruct.f56606r = k0VarB.f421927c;
        String string = songInfo.getString(0);
        mvEnterReportStruct.f56593e = mvEnterReportStruct.b("SongName", string != null ? wk5.i0.r(string, ",", " ", false) : null, true);
        mvEnterReportStruct.f56596h = mvEnterReportStruct.b("AppId", songInfo.getString(3), true);
        mvEnterReportStruct.f56594f = mvEnterReportStruct.b("WebUrl", songInfo.getString(4), true);
        mvEnterReportStruct.f56595g = mvEnterReportStruct.b("DataUrl", songInfo.getString(2), true);
        String string2 = songInfo.getString(6);
        if (string2 == null || string2.length() == 0) {
            j0Var = j0Var2;
            j16 = 2;
        } else {
            j0Var = j0Var2;
            j16 = 1;
        }
        mvEnterReportStruct.f56601m = j16;
        String string3 = songInfo.getString(5);
        mvEnterReportStruct.f56602n = mvEnterReportStruct.b("SongId", string3 != null ? wk5.i0.r(string3, ",", " ", false) : null, true);
        String string4 = songInfo.getString(1);
        mvEnterReportStruct.f56610v = mvEnterReportStruct.b("Singer", string4 != null ? wk5.i0.r(string4, ",", " ", false) : null, true);
        mvEnterReportStruct.f56603o = 2L;
        long jC = j0Var.c(context);
        mvEnterReportStruct.f56608t = jC;
        mvEnterReportStruct.C = iD3;
        mvEnterReportStruct.D = iB3;
        mvEnterReportStruct.E = mvEnterReportStruct.b("JumpType", strC3, true);
        long j17 = xa3.z.f422014g;
        long j18 = j17 + jC;
        xa3.z.f422014g = j18;
        mvEnterReportStruct.G = songInfo.getInteger(14);
        mvEnterReportStruct.H = j18;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MvReportLogic", "songPlayDurationSoFar:" + j18 + ", currentSongPlayDurationSoFar:" + j17 + ", playMusicTime:" + jC, null);
        StringBuilder sb6 = new StringBuilder("isMvWithBeat:");
        sb6.append(uVar != null ? Boolean.valueOf(uVar.f421989z) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MvReportLogic", sb6.toString(), null);
        mvEnterReportStruct.I = 0L;
        mvEnterReportStruct.f56591J = mvEnterReportStruct.b("SyncBeatFeedID", "", true);
        mvEnterReportStruct.F = mvEnterReportStruct.b("PlaySameSongSessionId", xa3.z.f422016i, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MvReportLogic", "songTotalDuration:" + songInfo.getInteger(14) + ", playMusicTime:" + jC + ", syncBeatPlayDurationSoFar:" + mvEnterReportStruct.I, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MvReportLogic", "struct.contextId:" + mvEnterReportStruct.f56592d + ", struct.syncBeatFeedID:" + mvEnterReportStruct.f56591J + ", playSameSongSessionId:" + mvEnterReportStruct.F, null);
        mvEnterReportStruct.k();
        mvEnterReportStruct.o();
        xa3.j0.f421922b = 0;
        xa3.f0 f0Var = xa3.f0.f421891a;
        StringBuilder sb7 = new StringBuilder("onMvMainUIExit, songName:");
        i72 i72Var = xa3.f0.f421899i;
        sb7.append(i72Var != null ? i72Var.getString(0) : null);
        sb7.append(", singer:");
        i72 i72Var2 = xa3.f0.f421899i;
        sb7.append(i72Var2 != null ? i72Var2.getString(1) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MvChattingDataManger", sb7.toString(), null);
        xa3.f0.f421910t = null;
        xa3.f0.f421903m.clear();
        xa3.f0.f421904n.clear();
        xa3.f0.f421905o.clear();
        xa3.f0.f421906p.clear();
        if (2 == xa3.f0.f421908r) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MvChattingDataManger", "song is stop Playing, session End", null);
            f0Var.b();
        }
        xa3.f0.f421909s = false;
        StringBuilder sb8 = new StringBuilder("onMvMainUIExit, songName:");
        i72 i72Var3 = xa3.z.f422010c;
        sb8.append(i72Var3 != null ? i72Var3.getString(0) : null);
        sb8.append(", singer:");
        i72 i72Var4 = xa3.z.f422010c;
        sb8.append(i72Var4 != null ? i72Var4.getString(1) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvDataManager", sb8.toString(), null);
        xa3.z.f422015h = System.currentTimeMillis();
        if (2 == xa3.z.f422011d) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvDataManager", "song is stop Playing, session End", null);
            StringBuilder sb9 = new StringBuilder("onSessionEnd, songName:");
            i72 i72Var5 = xa3.z.f422010c;
            sb9.append(i72Var5 != null ? i72Var5.getString(0) : null);
            sb9.append(", singer:");
            i72 i72Var6 = xa3.z.f422010c;
            sb9.append(i72Var6 != null ? i72Var6.getString(1) : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvDataManager", sb9.toString(), null);
            xa3.z.f422008a = true;
            xa3.z.f422014g = 0L;
            xa3.z.f422015h = 0L;
        }
        xa3.z.f422012e = false;
        ca3.e eVarL = ca3.t.l();
        if (eVarL != null) {
            if (!(eVarL instanceof ca3.k)) {
                eVarL = null;
            }
            if (eVarL != null) {
                ca3.z zVar = (ca3.z) ((ca3.k) eVarL);
                if (zVar.f21343i != null) {
                    zVar.f21343i = null;
                }
            }
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f142490d, "onSceneEnd errType:" + i16 + " errCode:" + i17 + " errMsg:" + str + " scene:" + n1Var, null);
    }
}

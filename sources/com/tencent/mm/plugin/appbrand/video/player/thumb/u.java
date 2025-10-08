package com.tencent.mm.plugin.appbrand.video.player.thumb;

import android.content.Context;
import android.view.Surface;
import com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.thumbplayer.api.TPOptionalParam;
import com.tencent.thumbplayer.tplayer.TPPlayer;
import wk5.n0;
import wq4.st2;

/* loaded from: classes14.dex */
public final class u implements m71.e {

    /* renamed from: a, reason: collision with root package name */
    public j63.r f85650a;

    /* renamed from: b, reason: collision with root package name */
    public j63.q f85651b;

    /* renamed from: c, reason: collision with root package name */
    public volatile boolean f85652c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f85653d;

    /* renamed from: e, reason: collision with root package name */
    public Integer f85654e;

    /* renamed from: f, reason: collision with root package name */
    public st2 f85655f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f85656g;

    /* renamed from: h, reason: collision with root package name */
    public m71.l f85657h;

    /* renamed from: i, reason: collision with root package name */
    public m71.j f85658i;

    /* renamed from: j, reason: collision with root package name */
    public m71.m f85659j;

    /* renamed from: k, reason: collision with root package name */
    public m71.g f85660k;

    /* renamed from: l, reason: collision with root package name */
    public m71.n f85661l;

    /* renamed from: m, reason: collision with root package name */
    public m71.f f85662m;

    /* renamed from: n, reason: collision with root package name */
    public m71.q f85663n;

    /* renamed from: o, reason: collision with root package name */
    public m71.i f85664o;

    public u() {
        r rVar = new r(this);
        o oVar = o.f85643a;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        oVar.d(context, false, false);
        this.f85651b = new q();
        Context context2 = a3.f181960a;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        m2.j("MMPlayerFactory", "buildMPPlayer", null);
        j63.r rVar2 = new j63.r(new k63.a(new TPPlayer(context2), null));
        this.f85650a = rVar2;
        rVar2.o(rVar);
        j63.r rVar3 = this.f85650a;
        if (rVar3 == null) {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
        rVar3.h(rVar);
        j63.r rVar4 = this.f85650a;
        if (rVar4 == null) {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
        rVar4.q(rVar);
        j63.r rVar5 = this.f85650a;
        if (rVar5 == null) {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
        rVar5.g(rVar);
        j63.r rVar6 = this.f85650a;
        if (rVar6 == null) {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
        rVar6.j(rVar);
        j63.r rVar7 = this.f85650a;
        if (rVar7 == null) {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
        rVar7.i(rVar);
        j63.r rVar8 = this.f85650a;
        if (rVar8 == null) {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
        rVar8.e(rVar);
        j63.r rVar9 = this.f85650a;
        if (rVar9 == null) {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
        rVar9.n(rVar);
        j63.r rVar10 = this.f85650a;
        if (rVar10 == null) {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
        rVar10.f(rVar);
        j63.r rVar11 = this.f85650a;
        if (rVar11 == null) {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
        rVar11.l(rVar);
        j63.r rVar12 = this.f85650a;
        if (rVar12 == null) {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
        j63.q qVar = this.f85651b;
        if (qVar == null) {
            kotlin.jvm.internal.o.o("onePlayContext");
            throw null;
        }
        rVar12.d(qVar);
        m2.j(B(), "initPlayer", null);
    }

    public final st2 A() {
        st2 st2Var = null;
        if (!this.f85656g) {
            m2.e("WebViewTPPlayer", "getFinderVideoInfoForMp not init", null);
            return null;
        }
        j63.q qVar = this.f85651b;
        if (qVar == null) {
            kotlin.jvm.internal.o.o("onePlayContext");
            throw null;
        }
        b bVar = (b) qVar.e();
        st2 st2Var2 = this.f85655f;
        if (st2Var2 != null) {
            com.tencent.mm.protobuf.f from = new st2().parseFrom(st2Var2.toByteArray());
            kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderVideoInfoForMp");
            st2Var = (st2) from;
        }
        if (st2Var != null) {
            st2Var.set(11, Long.valueOf(bVar.f85618e));
            st2Var.set(12, Long.valueOf(bVar.f85617d));
            st2Var.set(14, Integer.valueOf(bVar.f85621h));
            st2Var.set(5, bVar.f85620g);
            st2Var.set(21, Boolean.valueOf(bVar.f85619f));
        }
        return st2Var;
    }

    public final String B() {
        j63.q qVar = this.f85651b;
        if (qVar != null) {
            return qVar.f("WebViewTPPlayer");
        }
        kotlin.jvm.internal.o.o("onePlayContext");
        throw null;
    }

    public final void C(st2 videoInfoForMp) {
        kotlin.jvm.internal.o.g(videoInfoForMp, "videoInfoForMp");
        if (!this.f85656g) {
            m2.e("WebViewTPPlayer", "resumeFinderVideoInfoForMp not init", null);
            return;
        }
        j63.q qVar = this.f85651b;
        if (qVar == null) {
            kotlin.jvm.internal.o.o("onePlayContext");
            throw null;
        }
        b bVar = (b) qVar.e();
        if (!kotlin.jvm.internal.o.b(videoInfoForMp.getString(1), bVar.f85615b)) {
            m2.j("WebViewTPPlayer", "resumeFinderVideoInfoForMp " + videoInfoForMp.getString(1) + " failed.", null);
            return;
        }
        m2.j("WebViewTPPlayer", "resumeFinderVideoInfoForMp " + videoInfoForMp.getString(1) + " cacheSize:" + videoInfoForMp.getLong(11) + " totalSize:" + videoInfoForMp.getLong(12) + " dynamicRangeType:" + videoInfoForMp.getInteger(13) + " state:" + videoInfoForMp.getInteger(14) + " isMoovReady:" + videoInfoForMp.getBoolean(21) + ' ', null);
        bVar.f85617d = videoInfoForMp.getLong(12);
        bVar.f85618e = videoInfoForMp.getLong(11);
        bVar.f85621h = videoInfoForMp.getInteger(14);
        bVar.f85619f = videoInfoForMp.getBoolean(21);
    }

    public final void D(String str, String str2, int i16) {
        m2.j(B(), "setDataSource, path: " + str + ", videoType:" + i16, null);
        j63.r rVar = this.f85650a;
        if (rVar == null) {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
        Object objM = rVar.m();
        TPPlayer tPPlayer = objM instanceof TPPlayer ? (TPPlayer) objM : null;
        if (tPPlayer != null) {
            tPPlayer.setPlayerOptionalParam(new TPOptionalParam().buildLong(102, 1000L).buildLong(504, 1L));
        }
        if (!n0.A(str, "http", false, 2, null)) {
            char[] cArr = z2.f182641a;
            kotlin.jvm.internal.o.d(z2.b(str.getBytes()));
            return;
        }
        this.f85656g = true;
        char[] cArr2 = z2.f182641a;
        String strB = z2.b(str.getBytes());
        String str3 = a.f85610a;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(a.f85610a);
        StringBuilder sb7 = new StringBuilder("finder_video__");
        sb7.append(x8.K0(strB) ? z2.b(str.getBytes()) : strB);
        sb6.append(sb7.toString());
        String string = sb6.toString();
        o63.c cVar = o63.d.f316884d;
        kotlin.jvm.internal.o.d(strB);
        o63.d dVar = new o63.d(strB, str, cVar.a(strB, str, string));
        j63.q qVar = this.f85651b;
        if (qVar == null) {
            kotlin.jvm.internal.o.o("onePlayContext");
            throw null;
        }
        b bVar = new b(qVar, strB, string);
        m2.j(B(), "setDataSourceImp videoFileStateCache:" + bVar, null);
        j63.q qVar2 = this.f85651b;
        if (qVar2 == null) {
            kotlin.jvm.internal.o.o("onePlayContext");
            throw null;
        }
        qVar2.d(dVar, bVar);
        String strB2 = B();
        StringBuilder sb8 = new StringBuilder("setDataSourceImp attach videoFileStateCache:");
        j63.q qVar3 = this.f85651b;
        if (qVar3 == null) {
            kotlin.jvm.internal.o.o("onePlayContext");
            throw null;
        }
        sb8.append(qVar3.e());
        m2.j(strB2, sb8.toString(), null);
        j63.r rVar2 = this.f85650a;
        if (rVar2 != null) {
            rVar2.p(dVar);
        } else {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
    }

    public final void E(st2 videoInfo) {
        kotlin.jvm.internal.o.g(videoInfo, "videoInfo");
        this.f85655f = videoInfo;
        this.f85656g = true;
        dm.n nVar = new dm.n();
        nVar.f214947d = "task_FinderUtil";
        nVar.field_mediaId = videoInfo.getString(1);
        nVar.D1 = videoInfo.getString(2) + videoInfo.getString(6);
        nVar.A = 60;
        nVar.B = 60;
        nVar.f214980y1 = 1;
        nVar.W = 8;
        nVar.field_requestVideoFormat = videoInfo.getInteger(4);
        nVar.O1 = videoInfo.getString(5);
        nVar.field_fullpath = videoInfo.getString(3);
        nVar.Z = pp2.q.f329547a;
        nVar.Y = 4;
        nVar.P1 = videoInfo.getString(7);
        nVar.f214960q = videoInfo.getBoolean(8);
        nVar.K1 = String.valueOf(videoInfo.getInteger(9));
        String string = videoInfo.getString(1);
        if (string == null) {
            string = "";
        }
        String string2 = videoInfo.getString(2);
        if (string2 == null) {
            string2 = "";
        }
        o63.d dVar = new o63.d(string, string2, nVar);
        j63.q qVar = this.f85651b;
        if (qVar == null) {
            kotlin.jvm.internal.o.o("onePlayContext");
            throw null;
        }
        String string3 = videoInfo.getString(1);
        if (string3 == null) {
            string3 = "";
        }
        String string4 = videoInfo.getString(3);
        b bVar = new b(qVar, string3, string4 != null ? string4 : "");
        String strB = B();
        StringBuilder sb6 = new StringBuilder("setFinderVideoInfoForMp mediaId:");
        sb6.append(videoInfo.getString(1));
        sb6.append(" feedId:");
        FinderObject finderObject = (FinderObject) videoInfo.getCustom(0);
        sb6.append(ah0.v.t(finderObject != null ? finderObject.getId() : 0L));
        sb6.append(" videoFileStateCache:");
        sb6.append(bVar);
        m2.j(strB, sb6.toString(), null);
        j63.q qVar2 = this.f85651b;
        if (qVar2 == null) {
            kotlin.jvm.internal.o.o("onePlayContext");
            throw null;
        }
        qVar2.d(dVar, bVar);
        String strB2 = B();
        StringBuilder sb7 = new StringBuilder("setFinderVideoInfoForMp attach videoFileStateCache:");
        j63.q qVar3 = this.f85651b;
        if (qVar3 == null) {
            kotlin.jvm.internal.o.o("onePlayContext");
            throw null;
        }
        sb7.append(qVar3.e());
        m2.j(strB2, sb7.toString(), null);
        C(videoInfo);
        j63.r rVar = this.f85650a;
        if (rVar != null) {
            rVar.p(dVar);
        } else {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
    }

    @Override // m71.e
    public void a(boolean z16) {
        j63.r rVar = this.f85650a;
        if (rVar != null) {
            rVar.a(z16);
        } else {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
    }

    @Override // m71.e
    public void c(float f16, float f17) {
        j63.r rVar = this.f85650a;
        if (rVar != null) {
            rVar.c(f16, f17);
        } else {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
    }

    @Override // m71.e
    public void d(m71.o oVar) {
        m2.s(B(), "setOnSubtitleDataListener listener:" + oVar, null);
    }

    @Override // m71.e
    public boolean e(float f16) {
        j63.r rVar = this.f85650a;
        if (rVar != null) {
            rVar.setPlaySpeedRatio(f16);
            return true;
        }
        kotlin.jvm.internal.o.o("player");
        throw null;
    }

    @Override // m71.e
    public void f(boolean z16) {
        m2.s("WebViewTPPlayer", "showSubtitle not support", null);
    }

    @Override // m71.e
    public void g(m71.n nVar) {
        this.f85661l = nVar;
    }

    @Override // m71.e
    public int getCurrentPosition() {
        j63.r rVar = this.f85650a;
        if (rVar != null) {
            return (int) rVar.getCurrentPositionMs();
        }
        kotlin.jvm.internal.o.o("player");
        throw null;
    }

    @Override // m71.e
    public int getDuration() {
        j63.r rVar = this.f85650a;
        if (rVar != null) {
            return (int) rVar.getDurationMs();
        }
        kotlin.jvm.internal.o.o("player");
        throw null;
    }

    @Override // m71.e
    public int getPlayerType() {
        return 5;
    }

    @Override // m71.e
    public int getState() {
        j63.r rVar = this.f85650a;
        if (rVar != null) {
            return rVar.getState();
        }
        kotlin.jvm.internal.o.o("player");
        throw null;
    }

    @Override // m71.e
    public int getVideoHeight() {
        j63.r rVar = this.f85650a;
        if (rVar != null) {
            return rVar.getVideoHeight();
        }
        kotlin.jvm.internal.o.o("player");
        throw null;
    }

    @Override // m71.e
    public int getVideoWidth() {
        j63.r rVar = this.f85650a;
        if (rVar != null) {
            return rVar.getVideoWidth();
        }
        kotlin.jvm.internal.o.o("player");
        throw null;
    }

    @Override // m71.e
    public void i(m71.g gVar) {
        this.f85660k = gVar;
    }

    @Override // m71.e
    public boolean isPlaying() {
        j63.r rVar = this.f85650a;
        if (rVar != null) {
            return rVar.isPlaying();
        }
        kotlin.jvm.internal.o.o("player");
        throw null;
    }

    @Override // m71.e
    public m71.e k(Class playerClass) {
        kotlin.jvm.internal.o.g(playerClass, "playerClass");
        u uVar = k.class.isAssignableFrom(playerClass) ? this : null;
        m2.j(B(), "castTo, playerClass: " + playerClass + ", playerImpl: " + uVar, null);
        return uVar;
    }

    @Override // m71.e
    public void l(m71.f fVar) {
        this.f85662m = fVar;
    }

    @Override // m71.e
    public void m(String str, String str2) {
        if (str == null) {
            str = "";
        }
        D(str, str2, 0);
    }

    @Override // m71.e
    public void n(double d16) {
        m2.j(B(), "setPreferredPeakBitRate :" + d16, null);
    }

    @Override // m71.e
    public void o(m71.j jVar) {
        this.f85658i = jVar;
    }

    @Override // m71.e
    public void p(m71.q qVar) {
        this.f85663n = qVar;
    }

    @Override // m71.e
    public void pause() {
        j63.r rVar = this.f85650a;
        if (rVar != null) {
            rVar.pause();
        } else {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
    }

    @Override // m71.e
    public void prepareAsync() {
        j63.r rVar = this.f85650a;
        if (rVar != null) {
            rVar.prepareAsync();
        } else {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
    }

    @Override // m71.e
    public void q(m71.l lVar) {
        this.f85657h = lVar;
    }

    @Override // m71.e
    public void release() {
        this.f85656g = false;
        j63.r rVar = this.f85650a;
        if (rVar != null) {
            rVar.release();
        } else {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
    }

    @Override // m71.e
    public void reset() {
        j63.r rVar = this.f85650a;
        if (rVar != null) {
            rVar.reset();
        } else {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
    }

    @Override // m71.e
    public void s(String sourceUrl, String str, String str2, boolean z16) {
        kotlin.jvm.internal.o.g(sourceUrl, "sourceUrl");
        m2.s("WebViewTPPlayer", "setDrmDataSource not support", null);
    }

    @Override // m71.e
    public void seekTo(long j16) {
        j63.r rVar = this.f85650a;
        if (rVar == null) {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
        rVar.seekTo(j16);
        this.f85652c = true;
    }

    @Override // m71.e
    public void setDataSource(String str) {
        if (str == null) {
            str = "";
        }
        D(str, "", 0);
    }

    @Override // m71.e
    public void setMute(boolean z16) {
        j63.r rVar = this.f85650a;
        if (rVar != null) {
            rVar.setOutputMute(z16);
        } else {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
    }

    @Override // m71.e
    public void setSurface(Surface surface) {
        String strB = B();
        StringBuilder sb6 = new StringBuilder("setSurface ");
        sb6.append(surface);
        sb6.append(' ');
        sb6.append(surface != null ? Boolean.valueOf(surface.isValid()) : null);
        m2.j(strB, sb6.toString(), null);
        j63.r rVar = this.f85650a;
        if (rVar != null) {
            rVar.setSurface(surface);
        } else {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
    }

    @Override // m71.e
    public void start() {
        j63.r rVar = this.f85650a;
        if (rVar != null) {
            rVar.start();
        } else {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
    }

    @Override // m71.e
    public void stop() {
        st2 st2VarA = A();
        if (st2VarA != null) {
            WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper = new WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper();
            webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper.f176794d = st2VarA;
            String PROCESS_MAIN = z9.f182649a;
            kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
            com.tencent.mm.ipcinvoker.f.a(PROCESS_MAIN, webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper, s.f85648d, t.f85649d);
        }
        j63.r rVar = this.f85650a;
        if (rVar != null) {
            rVar.stop();
        } else {
            kotlin.jvm.internal.o.o("player");
            throw null;
        }
    }

    @Override // m71.e
    public void t(String str) {
        m2.s("WebViewTPPlayer", "setSubtitleDataSource not support", null);
    }

    @Override // m71.e
    public void w(m71.i iVar) {
        this.f85664o = iVar;
    }

    @Override // m71.e
    public void x(m71.m mVar) {
        this.f85659j = mVar;
    }

    @Override // m71.e
    public void y(m71.k kVar) {
        m2.s(B(), "setOnHitPreloadListener listener:" + kVar, null);
    }
}

package com.tencent.mm.plugin.webview.luggage;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.ball.service.m4;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes6.dex */
public class x2 extends m4 {

    /* renamed from: y */
    public static final Set f172650y;

    /* renamed from: v */
    public final e0 f172651v;

    /* renamed from: w */
    public boolean f172652w;

    /* renamed from: x */
    public String f172653x;

    static {
        HashSet hashSet = new HashSet();
        f172650y = hashSet;
        hashSet.add(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        hashSet.add("webpageTitle");
        hashSet.add("srcUsername");
        hashSet.add("srcDisplayname");
        hashSet.add("mode");
        hashSet.add("KTemplateId");
        hashSet.add("KPublisherId");
    }

    public x2(wh1.w wVar, e0 e0Var) {
        super(wVar);
        this.f172651v = e0Var;
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean C1() {
        return this.f172651v.x() && this.f87776n.t();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void E1() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageWebViewFloatBallHelper", "onEnterPage :%s", Integer.valueOf(this.f172651v.hashCode()));
        super.E1();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void F1() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageWebViewFloatBallHelper", "onExitPage :%s", Integer.valueOf(this.f172651v.hashCode()));
        super.F1();
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d
    public void P1() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageWebViewFloatBallHelper", "onReceivedFinishWhenSwitchBallEvent:%s", Integer.valueOf(this.f172651v.hashCode()));
        this.f87783u = false;
        this.f87776n.q(false);
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public void b2(String str) {
        BallInfo ballInfo = this.f87720d;
        if (ballInfo == null || x8.K0(ballInfo.f87651x) || this.f87720d.f87651x.startsWith("http://") || this.f87720d.f87651x.startsWith("https://") || x8.K0(str) || !(str.startsWith("http://") || str.startsWith("https://"))) {
            super.b2(str);
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public boolean p2(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageWebViewFloatBallHelper", "onClose :%s", Integer.valueOf(this.f172651v.hashCode()));
        return super.p2(i16);
    }

    @Override // com.tencent.mm.plugin.ball.service.m4
    public void r2() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageWebViewFloatBallHelper", "onDestroy :%s", Integer.valueOf(this.f172651v.hashCode()));
        super.r2();
    }

    @Override // com.tencent.mm.plugin.ball.service.d
    public boolean t1() {
        return this.f172651v.x();
    }

    public void w2(String str) {
        this.f172653x = str;
        if (this.f172652w) {
            A1().f87674g = str;
            G0();
        }
    }

    @Override // com.tencent.mm.plugin.ball.service.m4, com.tencent.mm.plugin.ball.service.d, zh1.t
    public void x(int i16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuggageWebViewFloatBallHelper", "onCreate, type:%s, key:%s", Integer.valueOf(i16), str);
        super.x(i16, str);
        A1().f87673f = 8;
        A1().f87672e = 32;
        G0();
        wh1.w wVar = this.f87776n;
        if (wVar.getIntent() != null && this.f87720d.G != null) {
            ji1.m.c(wVar.getIntent(), this.f87720d.G, f172650y);
            G0();
        }
        this.f172652w = true;
        if (x8.K0(this.f172653x)) {
            return;
        }
        w2(this.f172653x);
    }
}

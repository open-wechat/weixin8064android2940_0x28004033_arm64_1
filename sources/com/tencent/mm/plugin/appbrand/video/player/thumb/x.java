package com.tencent.mm.plugin.appbrand.video.player.thumb;

import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.h0;
import nt0.b2;
import oh5.f0;

/* loaded from: classes14.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ a0 f85666d;

    /* renamed from: e */
    public final /* synthetic */ h0 f85667e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(a0 a0Var, h0 h0Var) {
        super(1);
        this.f85666d = a0Var;
        this.f85667e = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        IPCString historyPath = (IPCString) obj;
        kotlin.jvm.internal.o.g(historyPath, "historyPath");
        m2.j("MicroMsg.WebviewCdnService", "CdnLogic.Initialize, historyPath: " + historyPath.f64406d, null);
        CdnLogic.Initialize(historyPath.f64406d, this.f85666d, "1", "BFEDFFB5EA28509F9C89ED83FA7FDDA8881435D444E984D53A98AD8E9410F1145EDD537890E10456190B22E6E5006455EFC6C12E41FDA985F38FBBC7213ECB810E3053D4B8D74FFBC70B4600ABD728202322AFCE1406046631261BD5EE3D44721082FEAB74340D73645DC0D02A293B962B9D47E4A64100BD7524DE00D9D3B5C1", "010001", "cdnwx2013usrname", b2.X() ^ true);
        CdnLogic.setFlowReportParams("ANDROID.MM.CDN.WebviewCdnService", 5242880L, 60);
        CdnLogic.Config config = new CdnLogic.Config();
        config.EnableSafeCDN = 1;
        config.ApprovedVideoHosts = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_approved_videohosts, "weixinf.tc.qq.com,szwbwxsns.video.qq.com,szxzwxsns.video.qq.com,szzjwxsns.video.qq.com,shwbwxsns.video.qq.com,shxzwxsns.video.qq.com,shzjwxsns.video.qq.com,wxsnsdy.wxs.qq.com,vweixinthumb.tc.qq.com,wxsnsdythumb.wxs.qq.com,wxappthumb.tc.qq.com,wxapp.tc.qq.com,wxsnsdysvp.wxs.qq.com,finder.video.qq.com,findermp.video.qq.com,weixinf.tc.qq.com.cn,szwbwxsns.video.qq.com.cn,szxzwxsns.video.qq.com.cn,szzjwxsns.video.qq.com.cn,shwbwxsns.video.qq.com.cn,shxzwxsns.video.qq.com.cn,shzjwxsns.video.qq.com.cn,wxsnsdy.wxs.qq.com.cn,vweixinthumb.tc.qq.com.cn,wxsnsdythumb.wxs.qq.com.cn,wxappthumb.tc.qq.com.cn,wxapp.tc.qq.com.cn,wxsnsdysvp.wxs.qq.com.cn,finder.video.qq.com.cn,findermp.video.qq.com.cn,snsvideo.c2c.qq.com.cn,wxsnsdy.video.qq.com.cn,snsvideo.hk.wechat.com,snsvideo.c2c.wechat.com,findera4.video.qq.com", true);
        config.QuicExptValues = "clicfg_android_channelvideo_quic=" + ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_android_channelvideo_quic, "224", true) + ";";
        CdnLogic.setConfig(config);
        ((CountDownLatch) this.f85667e.f292782d).countDown();
        return f0.f319900a;
    }
}

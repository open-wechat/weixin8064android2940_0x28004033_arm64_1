package my2;

import android.os.SystemClock;
import com.tencent.ilink.CloudSession;
import com.tencent.ilink.IlinkContext;
import com.tencent.ilink.IlinkLogManager;
import com.tencent.ilink.base.IlinkLogConfig;
import com.tencent.ilink.base.IlinkLogMode;
import com.tencent.ilink.network.IlinkLogLevel;
import com.tencent.ilink.network.IlinkStartConfig;
import com.tencent.mars.Mars;
import com.tencent.mm.repairer.config.ilink.RepairerConfigILinkEnableDebugNet;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.q7;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import tq4.lf;
import v55.c1;

/* loaded from: classes14.dex */
public final class f0 {

    /* renamed from: b */
    public static boolean f307729b;

    /* renamed from: f */
    public static CloudSession f307733f;

    /* renamed from: a */
    public static final f0 f307728a = new f0();

    /* renamed from: c */
    public static final Object f307730c = new Object();

    /* renamed from: d */
    public static x0 f307731d = y0.a(p1.f293216c.plus(r3.a(null, 1, null)));

    /* renamed from: e */
    public static final ConcurrentHashMap f307732e = new ConcurrentHashMap();

    /* renamed from: g */
    public static final oh5.g f307734g = oh5.h.a(e0.f307727d);

    /* renamed from: h */
    public static final z f307735h = new z();

    public final void a() {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Mars.loadDependentLibrariesAll();
        eo.d0.n("ilink2");
        eo.d0.n("ilink_network");
        m2.j("MicroMsg.ILinkInitMgr", "initILink, process:" + com.tencent.mm.app.z.f51272c, null);
        String strB = q7.b("ILinkCache");
        m2.j("MicroMsg.ILinkInitMgr", "initILink dir: %s", strB);
        int iG = m2.g();
        IlinkLogLevel ilinkLogLevel = iG != 0 ? iG != 1 ? iG != 2 ? iG != 3 ? iG != 4 ? iG != 5 ? IlinkLogLevel.kIlinkLogLevelNone : IlinkLogLevel.kIlinkLogLevelFatal : IlinkLogLevel.kIlinkLogLevelError : IlinkLogLevel.kIlinkLogLevelWarn : IlinkLogLevel.kIlinkLogLevelInfo : IlinkLogLevel.kIlinkLogLevelDebug : IlinkLogLevel.kIlinkLogLevelVerbose;
        m2.j("MicroMsg.ILinkInitMgr", "XLOG level = %s, ZLOG level = %s", Integer.valueOf(m2.g()), ilinkLogLevel);
        IlinkLogManager.getInstance().init(IlinkLogConfig.newBuilder().setLevel(ilinkLogLevel).setCustomLog(true).setLogMode(IlinkLogMode.kIlinkLogModeAsync).setEnableConsole(false).setEnableFilter(false).setConfigXlog(false).build());
        IlinkLogManager.getInstance().open(null, null);
        IlinkStartConfig appVersion = IlinkStartConfig.newBuilder().setFileDir(strB).setAppVersion(lf.f366626g);
        String str = vn.q.f384892a;
        kotlin.jvm.internal.o.f(str, "DEVICE_TYPE(...)");
        byte[] bytes = str.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        IlinkContext.getInstance().init(appVersion.setWechatDevicetype(new com.tencent.mm.protobuf.g(bytes, 0, bytes.length)).setDebugNet(c1.f378898a.g(new RepairerConfigILinkEnableDebugNet())).setEnableCdnDnsLimit(false).build());
        com.tencent.mm.app.x.INSTANCE.a(f307735h);
        ((com.tencent.mm.plugin.ilink.net_change.a) ((oh5.n) f307734g).getValue()).a();
        if (a3.q()) {
            m2.s("MicroMsg.ILinkInitMgr", "initILink: mainProcess, set cloud proxy callback", null);
            CloudSession cloudSession = IlinkContext.getInstance().getCloudSession();
            f307733f = cloudSession;
            kotlin.jvm.internal.o.d(cloudSession);
            cloudSession.config("wechat");
            CloudSession cloudSession2 = f307733f;
            kotlin.jvm.internal.o.d(cloudSession2);
            cloudSession2.subscribeSendCloudCgiRequestEvent("ILinkInitMgr.initILink", c0.f307723a);
        }
        m2.j("MicroMsg.ILinkInitMgr", "finished init ilink cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
    }
}

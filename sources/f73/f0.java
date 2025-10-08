package f73;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.monitor.FinderStreamMonitorView;
import com.tencent.mm.sdk.platformtools.n8;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import dz0.w6;
import nt0.kc;

/* loaded from: classes12.dex */
public final class f0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderStreamMonitorView f226400d;

    public f0(FinderStreamMonitorView finderStreamMonitorView) {
        this.f226400d = finderStreamMonitorView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderStreamMonitorView finderStreamMonitorView;
        String string;
        String string2;
        FinderStreamMonitorView finderStreamMonitorView2 = this.f226400d;
        boolean z16 = finderStreamMonitorView2.f140661g;
        d05.u uVar = d05.u.f207372a;
        if (z16) {
            finderStreamMonitorView2.getClass();
            float f16 = CdnLogic.getRecentDownloadInfo(0, 0, 5).transforMS > 0 ? ((r2.recvedBytes * 1.0f) / 1024) / (r11 / 1000) : 0.0f;
            float f17 = CdnLogic.getRecentDownloadInfo(251, CdnLogic.kMediaTypeAppVideo, 5).transforMS > 0 ? ((r10.recvedBytes * 1.0f) / 1024) / (r11 / 1000) : 0.0f;
            androidx.lifecycle.c1 c1VarA = uVar.e(w6.class).a(FinderVideoRecycler.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            FinderVideoRecycler finderVideoRecycler = (FinderVideoRecycler) c1VarA;
            int iJ3 = finderVideoRecycler.J3(FinderThumbPlayerProxy.class);
            zi2.l lVarQd = ((w6) bv4.n0.c(w6.class)).Qd();
            fn2.y yVarXd = ((w6) bv4.n0.c(w6.class)).xd();
            yVarXd.getClass();
            long j16 = n8.f182379t;
            long jE = yVarXd.e();
            long j17 = yVarXd.f232204d;
            int i16 = lVarQd.f445052y;
            int i17 = lVarQd.f445053z;
            int i18 = lVarQd.A;
            boolean z17 = lVarQd.B;
            int i19 = lVarQd.f445030c;
            int i26 = lVarQd.C;
            int i27 = lVarQd.f445031d;
            int i28 = lVarQd.F;
            int i29 = lVarQd.G;
            int i36 = lVarQd.H;
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("\u5fae\u4fe1:" + f16 + "KBps  ");
            stringBuffer.append("\u89c6\u9891\u53f7:" + f17 + "KBps  ");
            stringBuffer.append("tp=" + iJ3 + " ?=" + (finderVideoRecycler.J3(null) - iJ3));
            stringBuffer.append("\n");
            stringBuffer.append("globalRx:" + x8.e0(j16) + "  ");
            stringBuffer.append("cdnRx:" + x8.e0(jE) + " gap:" + x8.e0(j16 - jE));
            stringBuffer.append("\n");
            stringBuffer.append("finderRx:" + x8.e0(j17) + " gap:" + x8.e0(jE - j17) + "  ");
            stringBuffer.append("reportRx:" + x8.e0(j17) + " gap:" + x8.e0(j17 - j17) + "  ");
            stringBuffer.append("\n");
            stringBuffer.append("minBuffer:" + i16 + " maxBuffer:" + i17 + " minCurrentBuffer:" + i18 + " fileTimeMs:" + i26 + ' ');
            stringBuffer.append("\n");
            stringBuffer.append("preCreate:" + z17 + " nextCount:" + i19 + " minCurrentBuffer:" + i18 + " fileSizePercent:" + i27 + "  ");
            stringBuffer.append("\n");
            StringBuilder sb6 = new StringBuilder("lsBuf:");
            sb6.append(i28);
            sb6.append(" lsSendBuf:");
            sb6.append(i29);
            sb6.append(" playerRecvBuf:");
            sb6.append(i36);
            sb6.append("  ");
            stringBuffer.append(sb6.toString());
            stringBuffer.append("\n");
            finderStreamMonitorView = finderStreamMonitorView2;
            p pVarG = finderStreamMonitorView.g(finderStreamMonitorView.f140667p);
            if (pVarG.f226488b > 0) {
                long jA = kc.a();
                long j18 = pVarG.f226488b;
                long j19 = jA - j18;
                if (j18 < pVarG.f226489c) {
                    StringBuilder sb7 = new StringBuilder("\u52a0\u8f7d\u5b8c\u6210 \u8017\u65f6:");
                    sb7.append(pVarG.f226489c - pVarG.f226488b);
                    sb7.append(" itemSize:");
                    sb7.append(pVarG.f226490d);
                    sb7.append("  ");
                    sb7.append(finderStreamMonitorView.f140665n);
                    sb7.append('/');
                    DataBuffer dataBuffer = finderStreamMonitorView.f140662h;
                    if (dataBuffer == null) {
                        kotlin.jvm.internal.o.o("data");
                        throw null;
                    }
                    sb7.append(dataBuffer.size());
                    sb7.append("  \u79bb\u4e0a\u6b21\uff1a");
                    sb7.append(j19);
                    sb7.append("MS");
                    string2 = sb7.toString();
                } else {
                    StringBuilder sb8 = new StringBuilder("\u52a0\u8f7d\u4e2d ");
                    sb8.append(finderStreamMonitorView.f140665n);
                    sb8.append('/');
                    DataBuffer dataBuffer2 = finderStreamMonitorView.f140662h;
                    if (dataBuffer2 == null) {
                        kotlin.jvm.internal.o.o("data");
                        throw null;
                    }
                    sb8.append(dataBuffer2.size());
                    sb8.append(" \u79bb\u4e0a\u6b21\uff1a");
                    sb8.append(j19);
                    sb8.append("MS");
                    string2 = sb8.toString();
                }
                stringBuffer.append("FinderStream:" + string2);
            }
            string = stringBuffer.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
        } else {
            finderStreamMonitorView = finderStreamMonitorView2;
            finderStreamMonitorView.getClass();
            int recentAverageSpeed = CdnLogic.getRecentAverageSpeed(2);
            zi2.l lVarQd2 = ((w6) bv4.n0.c(w6.class)).Qd();
            androidx.lifecycle.c1 c1VarA2 = uVar.e(w6.class).a(FinderVideoRecycler.class);
            kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
            FinderVideoRecycler finderVideoRecycler2 = (FinderVideoRecycler) c1VarA2;
            int iJ32 = finderVideoRecycler2.J3(FinderThumbPlayerProxy.class);
            int iR = rg0.j1.u().d().r(y2.USERINFO_FINDER_TIMELINE_PRELOAD_NUM_INT_SYNC, 3);
            StringBuilder sb9 = new StringBuilder();
            sb9.append(recentAverageSpeed);
            sb9.append("kb/s | ");
            sb9.append(lVarQd2.f445029b);
            sb9.append(':');
            sb9.append(lVarQd2.f445030c);
            sb9.append(':');
            sb9.append(lVarQd2.f445033f);
            sb9.append(" | tp=");
            sb9.append(iJ32);
            sb9.append(" ?=");
            sb9.append(finderVideoRecycler2.J3(null) - iJ32);
            sb9.append(" | autoPage=");
            sb9.append(iR);
            sb9.append(':');
            sb9.append(finderStreamMonitorView.f140676y);
            sb9.append(':');
            sb9.append(finderStreamMonitorView.f140675x);
            sb9.append(finderStreamMonitorView.f140677z == 1 ? "..." : "");
            string = sb9.toString();
        }
        ah0.v.V(new e0(finderStreamMonitorView, string));
    }
}

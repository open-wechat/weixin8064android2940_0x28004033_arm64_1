package py1;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.XMLInflateMonitorStruct;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import kotlin.jvm.internal.q;
import oh5.f0;
import wk5.i0;

/* loaded from: classes11.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s75.l f331821d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(s75.l lVar) {
        super(0);
        this.f331821d = lVar;
    }

    @Override // di5.a
    public Object invoke() {
        boolean zK = m2.k();
        s75.l result = this.f331821d;
        if (zK) {
            result.toString();
            result.c();
        }
        kotlin.jvm.internal.o.g(result, "result");
        o oVar = o.f331843a;
        if (oVar.c(d0.clicfg_inflate_xml_sample_and)) {
            long j16 = result.f353720b;
            int iA = oVar.a();
            s75.f fVar = (s75.f) ((oh5.n) result.f353722d).getValue();
            XMLInflateMonitorStruct xMLInflateMonitorStruct = new XMLInflateMonitorStruct();
            xMLInflateMonitorStruct.f60179d = xMLInflateMonitorStruct.b("ActName", result.f353719a, true);
            xMLInflateMonitorStruct.f60180e = j16;
            xMLInflateMonitorStruct.f60181f = iA;
            xMLInflateMonitorStruct.f60182g = fVar.f353705a;
            xMLInflateMonitorStruct.f60183h = fVar.f353706b;
            xMLInflateMonitorStruct.f60184i = fVar.f353707c;
            xMLInflateMonitorStruct.f60185j = fVar.f353708d;
            xMLInflateMonitorStruct.f60186k = fVar.f353709e;
            xMLInflateMonitorStruct.f60187l = fVar.f353710f;
            float f16 = 100;
            xMLInflateMonitorStruct.f60188m = (long) (fVar.f353711g * f16);
            xMLInflateMonitorStruct.f60189n = (long) (fVar.f353712h * f16);
            xMLInflateMonitorStruct.k();
            if (m2.g() <= 1) {
                String strN = xMLInflateMonitorStruct.n();
                kotlin.jvm.internal.o.f(strN, "toShowString(...)");
                i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false);
            }
        }
        return f0.f319900a;
    }
}

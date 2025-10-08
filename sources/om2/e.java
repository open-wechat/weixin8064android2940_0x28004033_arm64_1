package om2;

import android.os.SystemClock;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.protocal.protobuf.FinderMediaReportObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import f12.o2;
import kotlin.jvm.internal.f0;
import wq4.c40;
import wq4.d40;

/* loaded from: classes13.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h f320933d;

    /* renamed from: e */
    public final /* synthetic */ f0 f320934e;

    /* renamed from: f */
    public final /* synthetic */ int f320935f;

    /* renamed from: g */
    public final /* synthetic */ FinderMediaReportObject f320936g;

    /* renamed from: h */
    public final /* synthetic */ long f320937h;

    /* renamed from: i */
    public final /* synthetic */ String f320938i;

    /* renamed from: m */
    public final /* synthetic */ d40 f320939m;

    /* renamed from: n */
    public final /* synthetic */ VideoTransPara f320940n;

    /* renamed from: o */
    public final /* synthetic */ c40 f320941o;

    /* renamed from: p */
    public final /* synthetic */ Object f320942p;

    /* renamed from: q */
    public final /* synthetic */ kotlin.jvm.internal.c0 f320943q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(h hVar, f0 f0Var, int i16, FinderMediaReportObject finderMediaReportObject, long j16, String str, d40 d40Var, VideoTransPara videoTransPara, c40 c40Var, Object obj, kotlin.jvm.internal.c0 c0Var) {
        super(1);
        this.f320933d = hVar;
        this.f320934e = f0Var;
        this.f320935f = i16;
        this.f320936g = finderMediaReportObject;
        this.f320937h = j16;
        this.f320938i = str;
        this.f320939m = d40Var;
        this.f320940n = videoTransPara;
        this.f320941o = c40Var;
        this.f320942p = obj;
        this.f320943q = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int i16;
        com.tencent.mm.plugin.vlog.model.z result = (com.tencent.mm.plugin.vlog.model.z) obj;
        kotlin.jvm.internal.o.g(result, "result");
        h hVar = this.f320933d;
        hVar.f320962n = null;
        f0 f0Var = this.f320934e;
        if (result.f165721a) {
            FinderMediaReportObject finderMediaReportObject = this.f320936g;
            long j16 = this.f320937h;
            boolean z16 = x8.f182599a;
            finderMediaReportObject.setRemuxTime((int) (SystemClock.elapsedRealtime() - j16));
            this.f320936g.setRemuxRetCode(0);
            g0.INSTANCE.B(1718L, 1L, SystemClock.elapsedRealtime() - this.f320937h);
            m2.j(this.f320933d.f320960i, "remuxer succ " + this.f320935f + ", cost: " + (SystemClock.elapsedRealtime() - this.f320937h) + ", path:" + this.f320938i + " localId:" + this.f320933d.f320959h.field_localId, null);
            long jL = w6.l(this.f320938i);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            qm2.e eVar = qm2.e.f338087a;
            String str = this.f320938i;
            d40 d40Var = this.f320939m;
            int iG = eVar.g(str, d40Var.f397059i, d40Var.f397060m, this.f320940n, false);
            if (jL > qm2.e.f338088b) {
                this.f320936g.setZipTime((int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
                if (iG == 0) {
                    this.f320936g.setZipRetCode(1);
                } else {
                    this.f320936g.setZipRetCode(2);
                }
            }
            if (!TextUtils.isEmpty(this.f320941o.f396130h) || this.f320941o.f396126d.size() > 1 || this.f320941o.f396133n.f395297e.size() > 0 || this.f320941o.f396133n.f395298f) {
                ((o2) ((jb0.v) n0.c(jb0.v.class))).Ia(this.f320938i);
            }
            i16 = iG;
        } else {
            m2.j(hVar.f320960i, "remuxer failed " + this.f320935f + " localId:" + this.f320933d.f320959h.field_localId, null);
            g0.INSTANCE.B(1718L, 2L, 1L);
            FinderMediaReportObject finderMediaReportObject2 = this.f320936g;
            long j17 = this.f320937h;
            boolean z17 = x8.f182599a;
            finderMediaReportObject2.setRemuxTime((int) (SystemClock.elapsedRealtime() - j17));
            i16 = -1;
            this.f320936g.setRemuxRetCode(-1);
        }
        f0Var.f292775d = i16;
        Object obj2 = this.f320942p;
        kotlin.jvm.internal.c0 c0Var = this.f320943q;
        synchronized (obj2) {
            c0Var.f292771d = true;
            obj2.notify();
        }
        return oh5.f0.f319900a;
    }
}

package om2;

import android.os.SystemClock;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderMediaReportObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import kotlin.jvm.internal.f0;

/* loaded from: classes13.dex */
public final class g extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ h f320948d;

    /* renamed from: e */
    public final /* synthetic */ f0 f320949e;

    /* renamed from: f */
    public final /* synthetic */ FinderMediaReportObject f320950f;

    /* renamed from: g */
    public final /* synthetic */ long f320951g;

    /* renamed from: h */
    public final /* synthetic */ String f320952h;

    /* renamed from: i */
    public final /* synthetic */ boolean f320953i;

    /* renamed from: m */
    public final /* synthetic */ f0 f320954m;

    /* renamed from: n */
    public final /* synthetic */ f0 f320955n;

    /* renamed from: o */
    public final /* synthetic */ VideoTransPara f320956o;

    /* renamed from: p */
    public final /* synthetic */ Object f320957p;

    /* renamed from: q */
    public final /* synthetic */ kotlin.jvm.internal.c0 f320958q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, f0 f0Var, FinderMediaReportObject finderMediaReportObject, long j16, String str, boolean z16, f0 f0Var2, f0 f0Var3, VideoTransPara videoTransPara, Object obj, kotlin.jvm.internal.c0 c0Var) {
        super(1);
        this.f320948d = hVar;
        this.f320949e = f0Var;
        this.f320950f = finderMediaReportObject;
        this.f320951g = j16;
        this.f320952h = str;
        this.f320953i = z16;
        this.f320954m = f0Var2;
        this.f320955n = f0Var3;
        this.f320956o = videoTransPara;
        this.f320957p = obj;
        this.f320958q = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int i16;
        int iG;
        com.tencent.mm.plugin.vlog.model.z result = (com.tencent.mm.plugin.vlog.model.z) obj;
        kotlin.jvm.internal.o.g(result, "result");
        h hVar = this.f320948d;
        hVar.f320962n = null;
        m2.j(hVar.f320960i, "buildFromFilePath: success " + result.f165721a, null);
        f0 f0Var = this.f320949e;
        if (result.f165721a) {
            FinderMediaReportObject finderMediaReportObject = this.f320950f;
            long j16 = this.f320951g;
            boolean z16 = x8.f182599a;
            finderMediaReportObject.setRemuxTime((int) (SystemClock.elapsedRealtime() - j16));
            this.f320950f.setRemuxRetCode(0);
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f320951g;
            g0 g0Var = g0.INSTANCE;
            g0Var.B(1718L, 1L, jElapsedRealtime);
            g0Var.B(1719L, 1L, jElapsedRealtime);
            long jL = w6.l(this.f320952h);
            m2.j(this.f320948d.f320960i, "remuxer succ longvideo, size:" + jL + ", cost: " + (SystemClock.elapsedRealtime() - this.f320951g) + ", path:" + this.f320952h + " localId:" + this.f320948d.f320959h.field_localId, null);
            if (!this.f320953i) {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                iG = qm2.e.f338087a.g(this.f320952h, this.f320954m.f292775d, this.f320955n.f292775d, this.f320956o, !this.f320953i);
                if (jL > qm2.e.f338088b) {
                    this.f320950f.setZipTime((int) (SystemClock.elapsedRealtime() - jElapsedRealtime2));
                    if (iG == 0) {
                        this.f320950f.setZipRetCode(1);
                    } else {
                        this.f320950f.setZipRetCode(2);
                    }
                }
            } else if (jL > qm2.e.f338088b) {
                m2.j(this.f320948d.f320960i, "remux longvideo, size out of range", null);
                g0Var.B(1719L, 101L, 1L);
                FinderFeedReportObject finderFeedReportObject = this.f320948d.f320961m.field_reportObject;
                if (finderFeedReportObject != null) {
                    finderFeedReportObject.setLongVideoSizeInvalid(1);
                }
                dl2.n.f214857a.b(this.f320948d.f320959h);
                iG = -4;
            } else {
                i16 = 0;
            }
            i16 = iG;
        } else {
            m2.j(this.f320948d.f320960i, "remuxer failed longvideo localId:" + this.f320948d.f320959h.field_localId, null);
            fk2.a0 a0Var = fk2.a0.f230200a;
            a0Var.a(true);
            a0Var.a(true);
            FinderMediaReportObject finderMediaReportObject2 = this.f320950f;
            long j17 = this.f320951g;
            boolean z17 = x8.f182599a;
            finderMediaReportObject2.setRemuxTime((int) (SystemClock.elapsedRealtime() - j17));
            i16 = -1;
            this.f320950f.setRemuxRetCode(-1);
        }
        f0Var.f292775d = i16;
        Object obj2 = this.f320957p;
        kotlin.jvm.internal.c0 c0Var = this.f320958q;
        synchronized (obj2) {
            c0Var.f292771d = true;
            obj2.notifyAll();
        }
        return oh5.f0.f319900a;
    }
}

package pm2;

import android.os.SystemClock;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.vlog.model.z;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderMediaReportObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import fk2.g4;
import im2.e0;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.f0;

/* loaded from: classes13.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f328827d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f328828e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderMediaReportObject f328829f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f328830g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f328831h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f328832i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ f0 f328833m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ f0 f328834n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ VideoTransPara f328835o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f328836p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ c0 f328837q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar, f0 f0Var, FinderMediaReportObject finderMediaReportObject, long j16, String str, boolean z16, f0 f0Var2, f0 f0Var3, VideoTransPara videoTransPara, Object obj, c0 c0Var) {
        super(1);
        this.f328827d = fVar;
        this.f328828e = f0Var;
        this.f328829f = finderMediaReportObject;
        this.f328830g = j16;
        this.f328831h = str;
        this.f328832i = z16;
        this.f328833m = f0Var2;
        this.f328834n = f0Var3;
        this.f328835o = videoTransPara;
        this.f328836p = obj;
        this.f328837q = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int i16;
        int iG;
        z result = (z) obj;
        kotlin.jvm.internal.o.g(result, "result");
        m2.j("Finder.LogPost.FinderMediaProcessStage", "buildFromFilePath: success " + result.f165721a, null);
        f fVar = this.f328827d;
        fVar.f328839i = null;
        e0.f270956a.d(result, fVar.f328838h);
        f0 f0Var = this.f328828e;
        if (result.f165721a) {
            this.f328829f.setRemuxTime((int) (SystemClock.elapsedRealtime() - this.f328830g));
            i16 = 0;
            this.f328829f.setRemuxRetCode(0);
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f328830g;
            g0 g0Var = g0.INSTANCE;
            g0Var.B(1253L, 1L, jElapsedRealtime);
            g0Var.B(1523L, 1L, jElapsedRealtime);
            long jL = w6.l(this.f328831h);
            m2.j("Finder.LogPost.FinderMediaProcessStage", "remuxer succ longvideo, size:" + jL + ", cost: " + (SystemClock.elapsedRealtime() - this.f328830g) + ", path:" + this.f328831h + " localId:" + this.f328827d.f328838h.getLocalId(), null);
            if (!this.f328832i) {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                iG = qm2.e.f338087a.g(this.f328831h, this.f328833m.f292775d, this.f328834n.f292775d, this.f328835o, !this.f328832i);
                if (jL > qm2.e.f338088b) {
                    this.f328829f.setZipTime((int) (SystemClock.elapsedRealtime() - jElapsedRealtime2));
                    if (iG == 0) {
                        this.f328829f.setZipRetCode(1);
                    } else {
                        this.f328829f.setZipRetCode(2);
                    }
                }
            } else if (jL > qm2.e.f338088b) {
                m2.j("Finder.LogPost.FinderMediaProcessStage", "remux longvideo, size out of range", null);
                g0Var.B(1523L, 101L, 1L);
                FinderFeedReportObject finderFeedReportObject = this.f328827d.f328838h.field_reportObject;
                if (finderFeedReportObject != null) {
                    finderFeedReportObject.setLongVideoSizeInvalid(1);
                }
                f fVar2 = this.f328827d;
                fVar2.getClass();
                dl2.t.f214868a.l(fVar2.f328838h);
                iG = -4;
            }
            i16 = iG;
        } else {
            m2.j("Finder.LogPost.FinderMediaProcessStage", "remuxer failed longvideo localId:" + this.f328827d.f328838h.getLocalId() + ", isCancel:" + result.f165723c, null);
            g4 g4Var = g4.f230341a;
            g4Var.a(true);
            g4Var.a(true);
            this.f328829f.setRemuxTime((int) (SystemClock.elapsedRealtime() - this.f328830g));
            i16 = -1;
            this.f328829f.setRemuxRetCode(-1);
        }
        f0Var.f292775d = i16;
        Object obj2 = this.f328836p;
        c0 c0Var = this.f328837q;
        synchronized (obj2) {
            c0Var.f292771d = true;
            obj2.notifyAll();
        }
        return oh5.f0.f319900a;
    }
}

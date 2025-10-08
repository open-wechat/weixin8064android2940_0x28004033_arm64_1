package sm2;

import android.os.SystemClock;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.vlog.model.z;
import com.tencent.mm.protocal.protobuf.FinderMediaReportObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import f12.o2;
import jb0.v;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.q;
import wq4.c40;
import wq4.d40;

/* loaded from: classes13.dex */
public final class b extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f357440d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c f357441e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f357442f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderMediaReportObject f357443g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f357444h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d40 f357445i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ VideoTransPara f357446m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ c40 f357447n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Object f357448o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ c0 f357449p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(f0 f0Var, c cVar, long j16, FinderMediaReportObject finderMediaReportObject, String str, d40 d40Var, VideoTransPara videoTransPara, c40 c40Var, Object obj, c0 c0Var) {
        super(1);
        this.f357440d = f0Var;
        this.f357441e = cVar;
        this.f357442f = j16;
        this.f357443g = finderMediaReportObject;
        this.f357444h = str;
        this.f357445i = d40Var;
        this.f357446m = videoTransPara;
        this.f357447n = c40Var;
        this.f357448o = obj;
        this.f357449p = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iG;
        z result = (z) obj;
        kotlin.jvm.internal.o.g(result, "result");
        f0 f0Var = this.f357440d;
        if (result.f165721a) {
            FinderMediaReportObject finderMediaReportObject = this.f357443g;
            long j16 = this.f357442f;
            boolean z16 = x8.f182599a;
            finderMediaReportObject.setRemuxTime((int) (SystemClock.elapsedRealtime() - j16));
            this.f357443g.setRemuxRetCode(0);
            g0.INSTANCE.B(1253L, 1L, SystemClock.elapsedRealtime() - this.f357442f);
            m2.j("LogPost.MvMediaProcessStage", "remuxer succ, cost: " + (SystemClock.elapsedRealtime() - this.f357442f) + ", path:" + this.f357444h + " localId:" + this.f357441e.f357450h.getLocalId(), null);
            long jL = w6.l(this.f357444h);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            qm2.e eVar = qm2.e.f338087a;
            String str = this.f357444h;
            d40 d40Var = this.f357445i;
            iG = eVar.g(str, d40Var.f397059i, d40Var.f397060m, this.f357446m, false);
            a20 a20Var = a20.f118939a;
            if (jL > a20Var.i1() && a20Var.k() != 1) {
                this.f357443g.setZipTime((int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
                if (iG == 0) {
                    this.f357443g.setZipRetCode(1);
                } else {
                    this.f357443g.setZipRetCode(2);
                }
            }
            if (!TextUtils.isEmpty(this.f357447n.f396130h) || this.f357447n.f396126d.size() > 1 || this.f357447n.f396133n.f395297e.size() > 0 || this.f357447n.f396133n.f395298f) {
                ((o2) ((v) n0.c(v.class))).Ia(this.f357444h);
            }
        } else {
            StringBuilder sb6 = new StringBuilder("remuxer failed localId:");
            sb6.append(this.f357441e.f357450h.getLocalId());
            sb6.append(", cost:");
            long j17 = this.f357442f;
            boolean z17 = x8.f182599a;
            sb6.append(SystemClock.elapsedRealtime() - j17);
            m2.j("LogPost.MvMediaProcessStage", sb6.toString(), null);
            g0.INSTANCE.B(1253L, 2L, 1L);
            this.f357443g.setRemuxTime((int) (SystemClock.elapsedRealtime() - this.f357442f));
            iG = -1;
            this.f357443g.setRemuxRetCode(-1);
        }
        f0Var.f292775d = iG;
        Object obj2 = this.f357448o;
        c0 c0Var = this.f357449p;
        synchronized (obj2) {
            c0Var.f292771d = true;
            obj2.notify();
        }
        return oh5.f0.f319900a;
    }
}

package pm2;

import android.os.SystemClock;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.vlog.model.z;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderMediaReportObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import f12.o2;
import im2.e0;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.f0;
import wq4.c40;
import wq4.d40;

/* loaded from: classes13.dex */
public final class c extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f328812d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f328813e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f328814f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderMediaReportObject f328815g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f328816h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f328817i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d40 f328818m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ VideoTransPara f328819n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ c40 f328820o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ Object f328821p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ c0 f328822q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar, f0 f0Var, int i16, FinderMediaReportObject finderMediaReportObject, long j16, String str, d40 d40Var, VideoTransPara videoTransPara, c40 c40Var, Object obj, c0 c0Var) {
        super(1);
        this.f328812d = fVar;
        this.f328813e = f0Var;
        this.f328814f = i16;
        this.f328815g = finderMediaReportObject;
        this.f328816h = j16;
        this.f328817i = str;
        this.f328818m = d40Var;
        this.f328819n = videoTransPara;
        this.f328820o = c40Var;
        this.f328821p = obj;
        this.f328822q = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int i16;
        z result = (z) obj;
        kotlin.jvm.internal.o.g(result, "result");
        f fVar = this.f328812d;
        fVar.f328839i = null;
        fVar.f328838h.getLocalId();
        e0.f270956a.d(result, this.f328812d.f328838h);
        f0 f0Var = this.f328813e;
        if (result.f165721a) {
            this.f328815g.setRemuxTime((int) (SystemClock.elapsedRealtime() - this.f328816h));
            boolean z16 = false;
            this.f328815g.setRemuxRetCode(0);
            g0.INSTANCE.B(1253L, 1L, SystemClock.elapsedRealtime() - this.f328816h);
            m2.j("Finder.LogPost.FinderMediaProcessStage", "remuxer succ " + this.f328814f + ", cost: " + (SystemClock.elapsedRealtime() - this.f328816h) + ", path:" + this.f328817i + " localId:" + this.f328812d.f328838h.getLocalId(), null);
            long jL = w6.l(this.f328817i);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            qm2.e eVar = qm2.e.f338087a;
            String str = this.f328817i;
            d40 d40Var = this.f328818m;
            int iG = eVar.g(str, d40Var.f397059i, d40Var.f397060m, this.f328819n, false);
            if (jL > qm2.e.f338088b) {
                this.f328815g.setZipTime((int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
                if (iG == 0) {
                    this.f328815g.setZipRetCode(1);
                } else {
                    this.f328815g.setZipRetCode(2);
                }
            }
            if (!TextUtils.isEmpty(this.f328820o.f396130h) || this.f328820o.f396126d.size() > 1 || this.f328820o.f396133n.f395297e.size() > 0 || this.f328820o.f396133n.f395298f) {
                FinderFeedReportObject finderFeedReportObject = this.f328812d.f328838h.field_reportObject;
                Integer numValueOf = finderFeedReportObject != null ? Integer.valueOf(finderFeedReportObject.getEnterScene()) : null;
                if ((numValueOf != null && numValueOf.intValue() == 16) || (numValueOf != null && numValueOf.intValue() == 27)) {
                    z16 = true;
                }
                if (!z16) {
                    ((o2) ((jb0.v) n0.c(jb0.v.class))).Ia(this.f328817i);
                }
            }
            i16 = iG;
        } else {
            m2.j("Finder.LogPost.FinderMediaProcessStage", "remuxer failed " + this.f328814f + " localId:" + this.f328812d.f328838h.getLocalId() + " isCancel:" + result.f165723c, null);
            g0.INSTANCE.B(1253L, 2L, 1L);
            this.f328815g.setRemuxTime((int) (SystemClock.elapsedRealtime() - this.f328816h));
            i16 = -1;
            this.f328815g.setRemuxRetCode(-1);
        }
        f0Var.f292775d = i16;
        Object obj2 = this.f328821p;
        c0 c0Var = this.f328822q;
        synchronized (obj2) {
            c0Var.f292771d = true;
            obj2.notify();
        }
        return oh5.f0.f319900a;
    }
}

package om2;

import android.os.SystemClock;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.finder.storage.a20;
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
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ f0 f321016d;

    /* renamed from: e */
    public final /* synthetic */ x f321017e;

    /* renamed from: f */
    public final /* synthetic */ long f321018f;

    /* renamed from: g */
    public final /* synthetic */ FinderMediaReportObject f321019g;

    /* renamed from: h */
    public final /* synthetic */ String f321020h;

    /* renamed from: i */
    public final /* synthetic */ d40 f321021i;

    /* renamed from: m */
    public final /* synthetic */ VideoTransPara f321022m;

    /* renamed from: n */
    public final /* synthetic */ c40 f321023n;

    /* renamed from: o */
    public final /* synthetic */ Object f321024o;

    /* renamed from: p */
    public final /* synthetic */ kotlin.jvm.internal.c0 f321025p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(f0 f0Var, x xVar, long j16, FinderMediaReportObject finderMediaReportObject, String str, d40 d40Var, VideoTransPara videoTransPara, c40 c40Var, Object obj, kotlin.jvm.internal.c0 c0Var) {
        super(1);
        this.f321016d = f0Var;
        this.f321017e = xVar;
        this.f321018f = j16;
        this.f321019g = finderMediaReportObject;
        this.f321020h = str;
        this.f321021i = d40Var;
        this.f321022m = videoTransPara;
        this.f321023n = c40Var;
        this.f321024o = obj;
        this.f321025p = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iG;
        com.tencent.mm.plugin.vlog.model.z result = (com.tencent.mm.plugin.vlog.model.z) obj;
        kotlin.jvm.internal.o.g(result, "result");
        f0 f0Var = this.f321016d;
        if (result.f165721a) {
            FinderMediaReportObject finderMediaReportObject = this.f321019g;
            long j16 = this.f321018f;
            boolean z16 = x8.f182599a;
            finderMediaReportObject.setRemuxTime((int) (SystemClock.elapsedRealtime() - j16));
            this.f321019g.setRemuxRetCode(0);
            g0.INSTANCE.B(1718L, 1L, SystemClock.elapsedRealtime() - this.f321018f);
            m2.j(this.f321017e.f321027i, "remuxer succ, cost: " + (SystemClock.elapsedRealtime() - this.f321018f) + ", path:" + this.f321020h + " localId:" + this.f321017e.f321026h.field_localId, null);
            long jL = w6.l(this.f321020h);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            qm2.e eVar = qm2.e.f338087a;
            String str = this.f321020h;
            d40 d40Var = this.f321021i;
            iG = eVar.g(str, d40Var.f397059i, d40Var.f397060m, this.f321022m, false);
            a20 a20Var = a20.f118939a;
            if (jL > a20Var.i1() && a20Var.k() != 1) {
                this.f321019g.setZipTime((int) (SystemClock.elapsedRealtime() - jElapsedRealtime));
                if (iG == 0) {
                    this.f321019g.setZipRetCode(1);
                } else {
                    this.f321019g.setZipRetCode(2);
                }
            }
            if (!TextUtils.isEmpty(this.f321023n.f396130h) || this.f321023n.f396126d.size() > 1 || this.f321023n.f396133n.f395297e.size() > 0 || this.f321023n.f396133n.f395298f) {
                ((o2) ((jb0.v) n0.c(jb0.v.class))).Ia(this.f321020h);
            }
        } else {
            String str2 = this.f321017e.f321027i;
            StringBuilder sb6 = new StringBuilder("remuxer failed localId:");
            sb6.append(this.f321017e.f321026h.field_localId);
            sb6.append(", cost:");
            long j17 = this.f321018f;
            boolean z17 = x8.f182599a;
            sb6.append(SystemClock.elapsedRealtime() - j17);
            m2.j(str2, sb6.toString(), null);
            g0.INSTANCE.B(1718L, 2L, 1L);
            this.f321019g.setRemuxTime((int) (SystemClock.elapsedRealtime() - this.f321018f));
            iG = -1;
            this.f321019g.setRemuxRetCode(-1);
        }
        f0Var.f292775d = iG;
        Object obj2 = this.f321024o;
        kotlin.jvm.internal.c0 c0Var = this.f321025p;
        synchronized (obj2) {
            c0Var.f292771d = true;
            obj2.notify();
        }
        return oh5.f0.f319900a;
    }
}

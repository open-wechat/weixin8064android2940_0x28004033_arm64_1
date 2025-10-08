package n05;

import com.tencent.mm.autogen.mmdata.rpt.TopSessionInfoReportStruct;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import nt0.e2;
import nt0.n8;

/* loaded from: classes7.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Collection f308059d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f308060e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f308061f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f308062g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f308063h;

    public a(Collection collection, long j16, long j17, long j18, String str) {
        this.f308059d = collection;
        this.f308060e = j16;
        this.f308061f = j17;
        this.f308062g = j18;
        this.f308063h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j16;
        Iterator it = this.f308059d.iterator();
        long j17 = 0;
        long j18 = 0;
        long j19 = 0;
        long j26 = 0;
        long j27 = 0;
        long j28 = 0;
        long j29 = 0;
        while (it.hasNext()) {
            Iterator it5 = it;
            p3 p3Var = (p3) it.next();
            long j36 = j29;
            if (((q3) n8.b().s()).L(p3Var)) {
                if (d3.K3(p3Var.l1())) {
                    j29 = 1;
                } else {
                    if (o.b(this.f308063h, p3Var.l1())) {
                        j29 = j36;
                        j28 = 1;
                    } else {
                        j29 = j36;
                    }
                }
                long j37 = j28;
                int iB = e2.b(p3Var.l1());
                if (iB == 1 || iB == 2) {
                    j16 = 1;
                    j17++;
                } else if (iB == 3 || iB == 4) {
                    j16 = 1;
                    j18++;
                } else if (iB != 6) {
                    j16 = 1;
                } else {
                    j16 = 1;
                    j19++;
                }
                if (p3Var.g1() > 0 || p3Var.i1() > 0) {
                    j26 += j16;
                }
                j28 = j37;
            } else {
                if (p3Var.g1() > 0 || p3Var.i1() > 0) {
                    j27++;
                }
                j29 = j36;
            }
            it = it5;
        }
        TopSessionInfoReportStruct topSessionInfoReportStruct = new TopSessionInfoReportStruct();
        topSessionInfoReportStruct.f58394d = j17;
        topSessionInfoReportStruct.f58395e = j18;
        topSessionInfoReportStruct.f58396f = j19;
        topSessionInfoReportStruct.f58397g = j26;
        topSessionInfoReportStruct.f58398h = j27;
        topSessionInfoReportStruct.f58399i = this.f308060e;
        topSessionInfoReportStruct.f58400j = this.f308061f;
        topSessionInfoReportStruct.f58401k = j28;
        topSessionInfoReportStruct.f58402l = j29;
        topSessionInfoReportStruct.k();
        r4.H(a3.e()).putLong("top_session_info_report", this.f308062g);
    }
}

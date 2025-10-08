package y40;

import com.tencent.mm.autogen.mmdata.rpt.MsgRefactorReportStruct;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.storage.i8;
import v55.n;
import v55.p;

/* loaded from: classes7.dex */
public final class a implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f429452d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f429453e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i8 f429454f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g73.f f429455g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p f429456h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f429457i;

    public a(String str, b bVar, i8 i8Var, g73.f fVar, p pVar, String str2) {
        this.f429452d = str;
        this.f429453e = bVar;
        this.f429454f = i8Var;
        this.f429455g = fVar;
        this.f429456h = pVar;
        this.f429457i = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        String str;
        v55.m mVar;
        String str2 = this.f429452d;
        if (this.f429453e.f429458d.add(z2.a(str2))) {
            MsgRefactorReportStruct msgRefactorReportStruct = new MsgRefactorReportStruct();
            msgRefactorReportStruct.p("c2c_write_old_path");
            msgRefactorReportStruct.s(str2);
            msgRefactorReportStruct.q(z.f182620e);
            i8 i8Var = this.f429454f;
            g73.f fVar = this.f429455g;
            p pVar = this.f429456h;
            if ((i8Var == null || (string = i8Var.V0()) == null) && (fVar == null || (string = fVar.getString(fVar.f236587d + 3)) == null)) {
                string = pVar != null ? pVar.f378950a : null;
            }
            msgRefactorReportStruct.f56375h = msgRefactorReportStruct.b("msgTalker", string, true);
            msgRefactorReportStruct.f56374g = i8Var != null ? i8Var.getType() : fVar != null ? fVar.getInteger(fVar.f236587d + 4) : 0;
            long jP0 = 0;
            msgRefactorReportStruct.f56376i = i8Var != null ? i8Var.getMsgId() : fVar != null ? fVar.getLong(fVar.f236587d + 0) : pVar != null ? pVar.f378951b : 0L;
            if (i8Var != null) {
                jP0 = i8Var.P0();
            } else if (fVar != null) {
                jP0 = fVar.getLong(fVar.f236587d + 1);
            } else if (pVar != null) {
                jP0 = pVar.f378952c;
            }
            msgRefactorReportStruct.f56377j = jP0;
            msgRefactorReportStruct.r(this.f429457i);
            if ((i8Var == null || (str = n.a(i8Var).f378946d) == null) && ((fVar == null || (str = n.b(fVar).f378946d) == null) && (pVar == null || (mVar = pVar.f378955f) == null || (str = mVar.f378946d) == null))) {
                str = "";
            }
            msgRefactorReportStruct.f56379l = msgRefactorReportStruct.b("str2", str, true);
            msgRefactorReportStruct.k();
        }
    }
}

package ms0;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.mm.autogen.mmdata.rpt.MaaSCreationReportStruct;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import wk5.i0;

/* loaded from: classes6.dex */
public final class f {

    /* renamed from: a */
    public static final f f306478a = new f();

    /* renamed from: b */
    public static final x0 f306479b = y0.a(p1.f293216c.plus(r3.a(null, 1, null)));

    /* renamed from: c */
    public static MaaSCreationReportStruct f306480c = new MaaSCreationReportStruct();

    /* renamed from: d */
    public static q2 f306481d;

    public final void a(MJError error) {
        o.g(error, "error");
        f306480c.f56073k = error.f29625ec.getErrorCode();
        MaaSCreationReportStruct maaSCreationReportStruct = f306480c;
        String message = error.message;
        o.f(message, "message");
        maaSCreationReportStruct.f56074l = maaSCreationReportStruct.b("exportResultErrorMessage", i0.r(message, ",", ";", false), true);
    }
}

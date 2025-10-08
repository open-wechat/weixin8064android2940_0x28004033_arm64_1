package gl0;

import android.content.Context;
import android.os.Build;

/* loaded from: classes11.dex */
public final class y extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final y f254248d = new y();

    public y() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str;
        String str2;
        u0 reportStage = (u0) obj;
        kotlin.jvm.internal.o.g(reportStage, "$this$reportStage");
        a3 a3VarA = a3.f254075d.a();
        if (!a3VarA.m()) {
            str = "0";
            if (a3VarA.k()) {
                p1 p1VarA = p1.f254161d.a();
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                p1VarA.getClass();
                if (!com.tencent.mm.booter.o.f(context)) {
                    str2 = "supported NO: ignoreBattOpt=false";
                } else if (a3VarA.g()) {
                    str2 = "supported YES: hasDebugger";
                } else if (Build.VERSION.SDK_INT >= 30 && !a3VarA.j()) {
                    str2 = "supported NO: forced splash logo";
                } else if (!a3VarA.l()) {
                    str2 = "supported NO: ban model";
                }
            } else {
                str2 = "supported NO: disabled";
            }
            reportStage.f254230a = ph5.c0.i(str, str2);
            return oh5.f0.f319900a;
        }
        str = "1";
        str2 = "";
        reportStage.f254230a = ph5.c0.i(str, str2);
        return oh5.f0.f319900a;
    }
}

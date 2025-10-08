package f1;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import java.util.List;

/* loaded from: classes12.dex */
public final class d4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f225002d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e4 f225003e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f225004f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(z1 z1Var, e4 e4Var, kotlin.jvm.internal.c0 c0Var) {
        super(1);
        this.f225002d = z1Var;
        this.f225003e = e4Var;
        this.f225004f = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        g5 g5Var;
        g1.p0 commandExecutionContext = (g1.p0) obj;
        kotlin.jvm.internal.o.g(commandExecutionContext, "$this$commandExecutionContext");
        int iOrdinal = this.f225002d.ordinal();
        w2.d dVar = commandExecutionContext.f234852g;
        d5 d5Var = commandExecutionContext.f234876i;
        w2.k1 k1Var = commandExecutionContext.f234848c;
        kotlin.jvm.internal.c0 c0Var = this.f225004f;
        c3.e0 e0Var = null;
        e4 e4Var = this.f225003e;
        g1.i1 i1Var = commandExecutionContext.f234850e;
        switch (iOrdinal) {
            case 0:
                i1Var.f234845a = null;
                if (dVar.f388478d.length() > 0) {
                    if (!w2.m1.b(commandExecutionContext.f234851f)) {
                        if (!commandExecutionContext.e()) {
                            int iE = w2.m1.e(commandExecutionContext.f234851f);
                            commandExecutionContext.w(iE, iE);
                            break;
                        } else {
                            int iF = w2.m1.f(commandExecutionContext.f234851f);
                            commandExecutionContext.w(iF, iF);
                            break;
                        }
                    } else {
                        commandExecutionContext.g();
                        break;
                    }
                }
                break;
            case 1:
                i1Var.f234845a = null;
                if (dVar.f388478d.length() > 0) {
                    if (!w2.m1.b(commandExecutionContext.f234851f)) {
                        if (!commandExecutionContext.e()) {
                            int iF2 = w2.m1.f(commandExecutionContext.f234851f);
                            commandExecutionContext.w(iF2, iF2);
                            break;
                        } else {
                            int iE2 = w2.m1.e(commandExecutionContext.f234851f);
                            commandExecutionContext.w(iE2, iE2);
                            break;
                        }
                    } else {
                        commandExecutionContext.o();
                        break;
                    }
                }
                break;
            case 2:
                commandExecutionContext.p();
                break;
            case 3:
                commandExecutionContext.h();
                break;
            case 4:
                commandExecutionContext.j();
                break;
            case 5:
                commandExecutionContext.m();
                break;
            case 6:
                commandExecutionContext.u();
                break;
            case 7:
                commandExecutionContext.r();
                break;
            case 8:
                commandExecutionContext.s();
                break;
            case 9:
                commandExecutionContext.t();
                break;
            case 10:
                if ((dVar.f388478d.length() > 0) && k1Var != null) {
                    int iF3 = commandExecutionContext.f(k1Var, -1);
                    commandExecutionContext.w(iF3, iF3);
                    break;
                }
                break;
            case 11:
                if ((dVar.f388478d.length() > 0) && k1Var != null) {
                    int iF4 = commandExecutionContext.f(k1Var, 1);
                    commandExecutionContext.w(iF4, iF4);
                    break;
                }
                break;
            case 12:
                if ((dVar.f388478d.length() > 0) && d5Var != null) {
                    int iY = commandExecutionContext.y(d5Var, -1);
                    commandExecutionContext.w(iY, iY);
                    break;
                }
                break;
            case 13:
                if ((dVar.f388478d.length() > 0) && d5Var != null) {
                    int iY2 = commandExecutionContext.y(d5Var, 1);
                    commandExecutionContext.w(iY2, iY2);
                    break;
                }
                break;
            case 14:
                i1Var.f234845a = null;
                if (dVar.f388478d.length() > 0) {
                    commandExecutionContext.w(0, 0);
                    break;
                }
                break;
            case 15:
                commandExecutionContext.q();
                break;
            case 16:
                e4Var.f225013b.d(false);
                break;
            case 17:
                e4Var.f225013b.l();
                break;
            case 18:
                e4Var.f225013b.f();
                break;
            case 19:
                List listX = commandExecutionContext.x(x3.f225376d);
                if (listX != null) {
                    e4Var.a(listX);
                    break;
                }
                break;
            case 20:
                List listX2 = commandExecutionContext.x(y3.f225409d);
                if (listX2 != null) {
                    e4Var.a(listX2);
                    break;
                }
                break;
            case 21:
                List listX3 = commandExecutionContext.x(z3.f225436d);
                if (listX3 != null) {
                    e4Var.a(listX3);
                    break;
                }
                break;
            case 22:
                List listX4 = commandExecutionContext.x(a4.f224950d);
                if (listX4 != null) {
                    e4Var.a(listX4);
                    break;
                }
                break;
            case 23:
                List listX5 = commandExecutionContext.x(b4.f224960d);
                if (listX5 != null) {
                    e4Var.a(listX5);
                    break;
                }
                break;
            case 24:
                List listX6 = commandExecutionContext.x(c4.f224972d);
                if (listX6 != null) {
                    e4Var.a(listX6);
                    break;
                }
                break;
            case 25:
                i1Var.f234845a = null;
                if (dVar.f388478d.length() > 0) {
                    commandExecutionContext.w(0, dVar.f388478d.length());
                    break;
                }
                break;
            case 26:
                commandExecutionContext.g();
                commandExecutionContext.v();
                break;
            case 27:
                commandExecutionContext.o();
                commandExecutionContext.v();
                break;
            case 28:
                if ((dVar.f388478d.length() > 0) && k1Var != null) {
                    int iF5 = commandExecutionContext.f(k1Var, -1);
                    commandExecutionContext.w(iF5, iF5);
                }
                commandExecutionContext.v();
                break;
            case 29:
                if ((dVar.f388478d.length() > 0) && k1Var != null) {
                    int iF6 = commandExecutionContext.f(k1Var, 1);
                    commandExecutionContext.w(iF6, iF6);
                }
                commandExecutionContext.v();
                break;
            case 30:
                if ((dVar.f388478d.length() > 0) && d5Var != null) {
                    int iY3 = commandExecutionContext.y(d5Var, -1);
                    commandExecutionContext.w(iY3, iY3);
                }
                commandExecutionContext.v();
                break;
            case 31:
                if ((dVar.f388478d.length() > 0) && d5Var != null) {
                    int iY4 = commandExecutionContext.y(d5Var, 1);
                    commandExecutionContext.w(iY4, iY4);
                }
                commandExecutionContext.v();
                break;
            case 32:
                i1Var.f234845a = null;
                if (dVar.f388478d.length() > 0) {
                    commandExecutionContext.w(0, 0);
                }
                commandExecutionContext.v();
                break;
            case 33:
                commandExecutionContext.q();
                commandExecutionContext.v();
                break;
            case 34:
                commandExecutionContext.h();
                commandExecutionContext.v();
                break;
            case 35:
                commandExecutionContext.p();
                commandExecutionContext.v();
                break;
            case 36:
                commandExecutionContext.j();
                commandExecutionContext.v();
                break;
            case 37:
                commandExecutionContext.m();
                commandExecutionContext.v();
                break;
            case 38:
                commandExecutionContext.u();
                commandExecutionContext.v();
                break;
            case 39:
                commandExecutionContext.r();
                commandExecutionContext.v();
                break;
            case 40:
                commandExecutionContext.s();
                commandExecutionContext.v();
                break;
            case 41:
                commandExecutionContext.t();
                commandExecutionContext.v();
                break;
            case 42:
                i1Var.f234845a = null;
                if (dVar.f388478d.length() > 0) {
                    int iC = w2.m1.c(commandExecutionContext.f234851f);
                    commandExecutionContext.w(iC, iC);
                    break;
                }
                break;
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                if (!e4Var.f225016e) {
                    e4Var.a(ph5.b0.c(new c3.a("\n", 1)));
                    break;
                } else {
                    c0Var.f292771d = false;
                    break;
                }
            case 44:
                if (!e4Var.f225016e) {
                    e4Var.a(ph5.b0.c(new c3.a("\t", 1)));
                    break;
                } else {
                    c0Var.f292771d = false;
                    break;
                }
            case 45:
                h5 h5Var = e4Var.f225019h;
                if (h5Var != null) {
                    h5Var.a(c3.e0.a(commandExecutionContext.f234875h, dVar, commandExecutionContext.f234851f, null, 4, null));
                }
                h5 h5Var2 = e4Var.f225019h;
                if (h5Var2 != null) {
                    g5 g5Var2 = h5Var2.f225060b;
                    if (g5Var2 != null && (g5Var = g5Var2.f225049a) != null) {
                        h5Var2.f225060b = g5Var;
                        h5Var2.f225062d -= g5Var2.f225050b.f19282a.f388478d.length();
                        h5Var2.f225061c = new g5(h5Var2.f225061c, g5Var2.f225050b);
                        e0Var = g5Var.f225050b;
                    }
                    if (e0Var != null) {
                        e4Var.f225021j.invoke(e0Var);
                        break;
                    }
                }
                break;
            case 46:
                h5 h5Var3 = e4Var.f225019h;
                if (h5Var3 != null) {
                    g5 g5Var3 = h5Var3.f225061c;
                    if (g5Var3 != null) {
                        h5Var3.f225061c = g5Var3.f225049a;
                        h5Var3.f225060b = new g5(h5Var3.f225060b, g5Var3.f225050b);
                        h5Var3.f225062d += g5Var3.f225050b.f19282a.f388478d.length();
                        e0Var = g5Var3.f225050b;
                    }
                    if (e0Var != null) {
                        e4Var.f225021j.invoke(e0Var);
                        break;
                    }
                }
                break;
        }
        return oh5.f0.f319900a;
    }
}

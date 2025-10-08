package y42;

import android.content.Context;
import android.graphics.Point;
import com.tencent.mm.plugin.finder.viewmodel.component.ki;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;

/* loaded from: classes2.dex */
public final class o1 implements b32.h1 {

    /* renamed from: a */
    public final /* synthetic */ ki f429659a;

    /* renamed from: b */
    public final /* synthetic */ Context f429660b;

    /* renamed from: c */
    public final /* synthetic */ l0 f429661c;

    /* renamed from: d */
    public final /* synthetic */ c75.s0 f429662d;

    public o1(ki kiVar, Context context, l0 l0Var, c75.s0 s0Var) {
        this.f429659a = kiVar;
        this.f429660b = context;
        this.f429661c = l0Var;
        this.f429662d = s0Var;
    }

    public int a() {
        int i16;
        Context context = this.f429660b;
        int iC = nk.c(context == null ? a3.f181960a : context);
        Point pointB = nk.b(a3.f181960a);
        int i17 = pointB.x;
        int i18 = pointB.y;
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (z16) {
            i16 = i18 - iC;
        } else {
            if (i18 >= i17) {
                i17 = i18;
            }
            i16 = i17 - iC;
        }
        return (int) (i16 * eo2.a.f222480a.a(context));
    }

    public void b(di5.a listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        n1 n1Var = new n1(listener);
        bo2.q qVar = this.f429659a.f126902d;
        if (qVar == null) {
            return;
        }
        qVar.setOnDrawerDetach(n1Var);
    }
}

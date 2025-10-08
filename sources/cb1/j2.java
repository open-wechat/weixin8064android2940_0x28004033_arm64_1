package cb1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public final class j2 implements View.OnClickListener {

    /* renamed from: d */
    public View.OnClickListener f21576d;

    /* renamed from: e */
    public AppBrandRuntime f21577e;

    public j2(View.OnClickListener onClickListener, AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f21576d = onClickListener;
        this.f21577e = runtime;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/page/capsulebar/OptionBtnClickListenerHooker", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        z0 z0Var = z0.f21722e;
        q1 q1Var = this.f21577e.f70493y.f21688f;
        f2 f2Var = q1Var.f21649f;
        if (f2Var.f21535a > 0) {
            r1 r1VarE = q1Var.e(f2Var);
            kotlin.jvm.internal.o.d(r1VarE);
            i16 = r1VarE.f21659e | 0;
        } else {
            i16 = 0;
        }
        if (this.f21577e.f70493y.b().k() != Integer.MIN_VALUE) {
            i16 |= a1.e(this.f21577e.f70493y.b().k()).f21730d;
        }
        if ((this.f21577e.f70493y.d().f85780e != null) && this.f21577e.f70493y.b().d() != Integer.MIN_VALUE) {
            int iD = this.f21577e.f70493y.b().d();
            i16 |= (iD == 1 ? z0.f21727m : iD == 0 ? z0.f21728n : z0.f21722e).f21730d;
        }
        this.f21577e.a1(i16);
        View.OnClickListener onClickListener = this.f21576d;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/page/capsulebar/OptionBtnClickListenerHooker", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package r93;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;

/* loaded from: classes9.dex */
public final class n0 implements c93.d {

    /* renamed from: a */
    public final /* synthetic */ Object f343602a;

    /* renamed from: b */
    public final /* synthetic */ u0 f343603b;

    public n0(Object obj, u0 u0Var) {
        this.f343602a = obj;
        this.f343603b = u0Var;
    }

    @Override // c93.d
    public void c(Bitmap bitmap, int i16) {
        u0 u0Var = this.f343603b;
        m0 m0Var = u0Var.f343635h;
        int i17 = u0Var.f343634g;
        m0Var.removeMessages(i17);
        m0Var.sendEmptyMessageDelayed(i17, i17);
        m0Var.removeMessages(0);
        m0Var.sendEmptyMessageDelayed(0, u0Var.f343633f);
        Object obj = this.f343602a;
        if (obj instanceof c93.d) {
            c93.d.b((c93.d) obj, bitmap, 0, 2, null);
        }
    }

    @Override // c93.d
    public void e(Bitmap bitmap, boolean z16, int i16) {
        Object obj = this.f343602a;
        if (obj instanceof c93.d) {
            c93.d.d((c93.d) obj, bitmap, false, 0, 6, null);
        }
        u0 u0Var = this.f343603b;
        u0Var.L3();
        u0Var.getRootView().setTranslationX(0.0f);
        Context context = u0Var.getRootView().getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((MultiTaskUIC) zVar.a((AppCompatActivity) context).a(MultiTaskUIC.class)).G3(false);
    }

    @Override // c93.d
    public void f(int i16) {
        Object obj = this.f343602a;
        if (obj instanceof c93.d) {
            c93.d.a((c93.d) obj, 0, 1, null);
        }
        u0 u0Var = this.f343603b;
        u0Var.L3();
        Context context = u0Var.getRootView().getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((MultiTaskUIC) zVar.a((AppCompatActivity) context).a(MultiTaskUIC.class)).G3(true);
    }
}

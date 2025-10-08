package i25;

import ah0.v;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.k0;
import bv4.n0;
import com.tencent.mm.ui.mmec.NewCardPackageTipPreference;
import dz0.s7;
import dz0.u7;
import dz0.x7;
import kotlin.jvm.internal.o;
import pp2.w8;

/* loaded from: classes9.dex */
public final class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NewCardPackageTipPreference f266488d;

    public b(NewCardPackageTipPreference newCardPackageTipPreference) {
        this.f266488d = newCardPackageTipPreference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w8 w8Var = (w8) n0.c(w8.class);
        NewCardPackageTipPreference newCardPackageTipPreference = this.f266488d;
        k0 k0VarSa = ((x7) w8Var).sa(new a(newCardPackageTipPreference));
        Context context = newCardPackageTipPreference.Q1;
        o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        v.V(new s7((AppCompatActivity) context, k0VarSa));
        Context context2 = newCardPackageTipPreference.Q1;
        o.e(context2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        v.V(new u7((AppCompatActivity) context2, k0VarSa));
    }
}

package ei2;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import dz0.qa;
import f12.a1;
import s65.n0;
import yc2.d0;
import yc2.u1;

/* loaded from: classes3.dex */
public final class k extends n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p f221559a;

    public k(p pVar) {
        this.f221559a = pVar;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        String string;
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            qa qaVar = (qa) bv4.n0.c(qa.class);
            u1 u1Var = u1.f434603z;
            Activity context = this.f221559a.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            jz jzVar = (jz) zVar.a((AppCompatActivity) context).a(jz.class);
            if (jzVar == null || (string = Integer.valueOf(jzVar.f126830m).toString()) == null) {
                string = "";
            }
            ((a1) qaVar).aa(new d0(null, null, 0, "", 0L, 0L, u1Var, string, 0, "", null, false, false, 0, null, null, null, null, 0L, null, 0, 0L, 0, null, null, null, 67107840, null));
        }
    }
}

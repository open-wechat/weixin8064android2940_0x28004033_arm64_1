package db3;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import c75.s0;
import com.tencent.mm.plugin.mv.ui.uic.e1;
import com.tencent.mm.plugin.mv.ui.uic.q7;
import com.tencent.mm.plugin.mv.ui.view.z3;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b0 f209814d;

    /* renamed from: e */
    public final /* synthetic */ e f209815e;

    /* renamed from: f */
    public final /* synthetic */ s0 f209816f;

    public v(b0 b0Var, e eVar, s0 s0Var) {
        this.f209814d = b0Var;
        this.f209815e = eVar;
        this.f209816f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$initMvInfo$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b0 b0Var = this.f209814d;
        AppCompatActivity activity = b0Var.f209769e;
        kotlin.jvm.internal.o.g(activity, "activity");
        z3 z3Var = ((e1) d05.z.f207384a.a(activity).a(e1.class)).f142294g;
        if (z3Var.isShowing()) {
            z3Var.dismiss();
        }
        e eVar = this.f209815e;
        xa3.u musicMv = eVar.f209781d;
        kotlin.jvm.internal.o.g(musicMv, "musicMv");
        int i16 = musicMv.f421979p;
        boolean z16 = true;
        if (i16 != 1 && i16 != 4) {
            z16 = false;
        }
        if (z16) {
            AppCompatActivity activity2 = b0Var.f209769e;
            kotlin.jvm.internal.o.g(activity2, "activity");
            c1 c1VarA = d05.z.f207384a.a(activity2).a(q7.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            ((q7) c1VarA).B3(this.f209816f, eVar.f209781d, 2);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$initMvInfo$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

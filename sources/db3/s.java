package db3;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import c75.s0;
import com.tencent.mm.plugin.mv.ui.uic.e1;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b0 f209804d;

    /* renamed from: e */
    public final /* synthetic */ e f209805e;

    /* renamed from: f */
    public final /* synthetic */ s0 f209806f;

    public s(b0 b0Var, e eVar, s0 s0Var) {
        this.f209804d = b0Var;
        this.f209805e = eVar;
        this.f209806f = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$initMvInfo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b0 b0Var = this.f209804d;
        AppCompatActivity activity = b0Var.f209769e;
        kotlin.jvm.internal.o.g(activity, "activity");
        c1 c1VarA = d05.z.f207384a.a(activity).a(e1.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        e eVar = this.f209805e;
        ((e1) c1VarA).D3(eVar.f209781d, 0L, new r(eVar, b0Var, this.f209806f));
        ie0.a.h(this, "com/tencent/mm/plugin/mv/ui/convert/MvItemConvert$initMvInfo$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

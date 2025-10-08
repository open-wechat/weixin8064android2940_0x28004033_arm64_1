package vl3;

import android.view.View;
import c75.s0;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class z implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f0 f384361d;

    /* renamed from: e */
    public final /* synthetic */ s0 f384362e;

    /* renamed from: f */
    public final /* synthetic */ g f384363f;

    public z(f0 f0Var, s0 s0Var, g gVar) {
        this.f384361d = f0Var;
        this.f384362e = s0Var;
        this.f384363f = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ringtone/data/RingtoneVideoConverter$bindFinderRingBack$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f0 f0Var = this.f384361d;
        s0 s0Var = this.f384362e;
        ah0.v.K("MicroMsg.RingtoneConverter", true, new y(f0Var, s0Var));
        f0Var.f384320h.invoke(Integer.valueOf(s0Var.getAdapterPosition()), this.f384363f);
        ie0.a.h(this, "com/tencent/mm/plugin/ringtone/data/RingtoneVideoConverter$bindFinderRingBack$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

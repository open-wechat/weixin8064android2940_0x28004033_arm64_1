package vl3;

import android.view.View;
import c75.s0;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class v implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ f0 f384351d;

    /* renamed from: e */
    public final /* synthetic */ s0 f384352e;

    /* renamed from: f */
    public final /* synthetic */ g f384353f;

    public v(f0 f0Var, s0 s0Var, g gVar) {
        this.f384351d = f0Var;
        this.f384352e = s0Var;
        this.f384353f = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ringtone/data/RingtoneVideoConverter$bindFinderRingBack$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f384351d.f384318f.invoke(Integer.valueOf(this.f384352e.getAdapterPosition()), this.f384353f);
        ie0.a.h(this, "com/tencent/mm/plugin/ringtone/data/RingtoneVideoConverter$bindFinderRingBack$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

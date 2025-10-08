package vl3;

import android.view.View;
import c75.s0;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k f384330d;

    /* renamed from: e */
    public final /* synthetic */ s0 f384331e;

    /* renamed from: f */
    public final /* synthetic */ g f384332f;

    public h(k kVar, s0 s0Var, g gVar) {
        this.f384330d = kVar;
        this.f384331e = s0Var;
        this.f384332f = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ringtone/data/RingtoneConverter$bindFinderRingBack$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f384330d.f384339g.invoke(Integer.valueOf(this.f384331e.getAdapterPosition()), this.f384332f);
        ie0.a.h(this, "com/tencent/mm/plugin/ringtone/data/RingtoneConverter$bindFinderRingBack$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package vl3;

import android.view.View;
import c75.s0;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f384333d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f384334e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g f384335f;

    public i(k kVar, s0 s0Var, g gVar) {
        this.f384333d = kVar;
        this.f384334e = s0Var;
        this.f384335f = gVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ringtone/data/RingtoneConverter$bindFinderRingBack$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f384333d.f384338f.invoke(Integer.valueOf(this.f384334e.getAdapterPosition()), this.f384335f);
        ie0.a.h(this, "com/tencent/mm/plugin/ringtone/data/RingtoneConverter$bindFinderRingBack$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

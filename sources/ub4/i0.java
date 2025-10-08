package ub4;

import android.view.View;
import java.util.ArrayList;
import wq4.vp;

/* loaded from: classes7.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f371937d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f371938e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g1 f371939f;

    public i0(k0 k0Var, int i16, g1 g1Var) {
        this.f371937d = k0Var;
        this.f371938e = i16;
        this.f371939f = g1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        di5.p itemClickListener;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView$EditorCaptionAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k0 k0Var = this.f371937d;
        ArrayList arrayList2 = k0Var.f371944f;
        int i16 = this.f371938e;
        if (!((vp) arrayList2.get(i16)).f412715g && (itemClickListener = this.f371939f.getItemClickListener()) != null) {
            Integer numValueOf = Integer.valueOf(k0Var.f371942d);
            Object obj = k0Var.f371944f.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            itemClickListener.invoke(numValueOf, obj);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/caption/EditorTextCaptionView$EditorCaptionAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

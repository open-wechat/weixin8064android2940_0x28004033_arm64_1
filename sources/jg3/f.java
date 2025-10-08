package jg3;

import android.view.View;
import di5.q;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import wq4.yk;

/* loaded from: classes3.dex */
public final class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f279833d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yk f279834e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f279835f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f279836g;

    public f(i iVar, yk ykVar, int i16, int i17) {
        this.f279833d = iVar;
        this.f279834e = ykVar;
        this.f279835f = i16;
        this.f279836g = i17;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/menu/BizProfileMenuAdapter$onBindViewHolder$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q qVar = this.f279833d.f279842e;
        if (qVar != null) {
            yk data = this.f279834e;
            o.f(data, "$data");
            qVar.invoke(data, Integer.valueOf(this.f279835f), Integer.valueOf(this.f279836g));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/menu/BizProfileMenuAdapter$onBindViewHolder$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

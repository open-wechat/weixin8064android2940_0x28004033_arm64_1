package wc2;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f390514d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f390515e;

    public r(v vVar, int i16) {
        this.f390514d = vVar;
        this.f390515e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/quota/widget/RestrictConsumeManagerListWidget$ItemAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v vVar = this.f390514d;
        LinkedList linkedList = vVar.f390526n;
        Iterator it = linkedList.iterator();
        int i16 = 0;
        while (true) {
            boolean zHasNext = it.hasNext();
            int i17 = this.f390515e;
            if (!zHasNext) {
                vVar.f390527o.notifyDataSetChanged();
                vVar.a();
                vVar.f390523h.invoke(Long.valueOf(((t) linkedList.get(i17)).f390518a));
                ie0.a.h(this, "com/tencent/mm/plugin/finder/live/quota/widget/RestrictConsumeManagerListWidget$ItemAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            Object next = it.next();
            int i18 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            ((t) next).f390519b = i16 == i17;
            i16 = i18;
        }
    }
}

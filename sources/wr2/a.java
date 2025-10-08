package wr2;

import android.view.View;
import as2.l1;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yr2.c f416788d;

    public a(yr2.c cVar) {
        this.f416788d = cVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/forcenotify/convert/BaseMsgCardConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        yr2.c cVar = this.f416788d;
        cVar.i();
        ArrayList arrayList2 = l1.I.a().f8960q;
        Iterator it = arrayList2.iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            } else if (o.b(((yr2.c) it.next()).f438946d, cVar.f438946d)) {
                break;
            } else {
                i16++;
            }
        }
        if (i16 != 0 || arrayList2.size() <= 1) {
            l1.I.a().l(cVar.f438946d);
        } else {
            l1.I.a().p(i16 + 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/forcenotify/convert/BaseMsgCardConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

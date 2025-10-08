package jk3;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import ph5.c0;

/* loaded from: classes12.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f280658d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f280659e;

    public l(m mVar, int i16) {
        this.f280658d = mVar;
        this.f280659e = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/ui/editor/view/EditorTextColorAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVar = this.f280658d;
        int i16 = mVar.f280661e;
        int i17 = this.f280659e;
        if (i16 == i17) {
            ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/view/EditorTextColorAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        m2.j("MicroMsg.EditorTextColorAdapter", "setOnClickListener >> " + mVar.f280661e + ", " + i17, null);
        View view2 = mVar.f280662f;
        if (view2 != null) {
            m.v(mVar, view2, 1.0f);
        }
        kotlin.jvm.internal.o.d(view);
        m.v(mVar, view, 1.4f);
        mVar.f280662f = view;
        mVar.f280661e = i17;
        o oVar = mVar.f280664h;
        if (oVar != null) {
            q qVar = ((p) oVar).f280667a;
            Iterator it = qVar.f280670c.iterator();
            int i18 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i19 = i18 + 1;
                if (i18 < 0) {
                    c0.p();
                    throw null;
                }
                if (i18 == i17) {
                    qVar.f280669b = i17;
                    di5.l lVar = qVar.f280672e;
                    if (lVar != null) {
                        lVar.invoke(Integer.valueOf(i17));
                    }
                }
                i18 = i19;
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/ui/editor/view/EditorTextColorAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

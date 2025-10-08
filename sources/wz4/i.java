package wz4;

import android.view.View;
import java.util.ArrayList;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class i implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ju0.j f418591d;

    public i(ju0.j jVar) {
        this.f418591d = jVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingFinderLiveMvvmView$onUpdateViewModel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        pz4.l lVar = pz4.l.f331996a;
        o.d(view);
        ju0.j jVar = this.f418591d;
        dn4.m mVar = jVar.f284224d;
        if (mVar == null) {
            mVar = new dn4.m();
        }
        jVar.getClass();
        lVar.e(view, mVar, "");
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingFinderLiveMvvmView$onUpdateViewModel$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

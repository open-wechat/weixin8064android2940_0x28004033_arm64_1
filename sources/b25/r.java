package b25;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View.OnClickListener f11424d;

    /* renamed from: e */
    public final /* synthetic */ View f11425e;

    /* renamed from: f */
    public final /* synthetic */ t f11426f;

    /* renamed from: g */
    public final /* synthetic */ String f11427g;

    public r(View.OnClickListener onClickListener, View view, t tVar, String str) {
        this.f11424d = onClickListener;
        this.f11425e = view;
        this.f11426f = tVar;
        this.f11427g = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/media/chat/live/ChatLiveBottomBarLayer$reportAndClickable$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View.OnClickListener onClickListener = this.f11424d;
        if (onClickListener != null) {
            onClickListener.onClick(this.f11425e);
        }
        a25.a aVar = this.f11426f.f11431x;
        if (aVar != null) {
            String viewId = this.f11427g;
            kotlin.jvm.internal.o.g(viewId, "viewId");
            v40.v vVar = (v40.v) bv4.n0.c(v40.v.class);
            ((u40.s) vVar).sa(aVar.f811a, aVar.f812b, 1, viewId);
        }
        ie0.a.h(this, "com/tencent/mm/ui/media/chat/live/ChatLiveBottomBarLayer$reportAndClickable$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package wz4;

import android.content.Intent;
import android.view.View;
import hl.o;
import java.util.ArrayList;
import pp2.l8;

/* loaded from: classes7.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tn4.a f418592d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f418593e;

    public j(tn4.a aVar, o oVar) {
        this.f418592d = aVar;
        this.f418593e = oVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingLocationMvvmView$initContentClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("map_view_type", 1);
        tn4.a aVar = this.f418592d;
        intent.putExtra("kwebmap_slat", aVar.y());
        intent.putExtra("kwebmap_lng", aVar.z());
        intent.putExtra("kPoiName", aVar.w());
        intent.putExtra("Kwebmap_locaion", aVar.o());
        intent.putExtra("kShowshare", false);
        intent.putExtra("key_from_type", l8.f329504h);
        oq4.l.j(this.f418593e.f262823a.getContext(), oa.b.LOCATION, ".ui.RedirectUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/mvvmview/ChattingLocationMvvmView$initContentClick$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

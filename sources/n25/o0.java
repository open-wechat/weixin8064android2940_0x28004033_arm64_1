package n25;

import android.view.View;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.d6;
import gf5.jx;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class o0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lz4.b f308497d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i8 f308498e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jx f308499f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ bn4.b f308500g;

    public o0(lz4.b bVar, i8 i8Var, jx jxVar, bn4.b bVar2) {
        this.f308497d = bVar;
        this.f308498e = i8Var;
        this.f308499f = jxVar;
        this.f308500g = bVar2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        jx jxVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/msgviewfactory/view/ForwardTingListView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        lz4.b bVar = this.f308497d;
        if (bVar.getBoolean(bVar.f25376d + 6)) {
            ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ForwardTingListView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        i8 i8Var = this.f308498e;
        if (i8Var != null && (jxVar = this.f308499f) != null) {
            if (bVar.getBoolean(bVar.f25376d + 6)) {
                ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ForwardTingListView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            } else {
                d6 d6Var = d6.f188462a;
                bn4.b bVar2 = this.f308500g;
                d6Var.b(i8Var, jxVar, bVar2.getString(bVar2.f437858d + 0));
            }
        }
        ie0.a.h(this, "com/tencent/mm/ui/msgviewfactory/view/ForwardTingListView$onUpdateViewModel$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

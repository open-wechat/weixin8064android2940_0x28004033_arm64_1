package vm2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b f384638d;

    public a(b bVar) {
        this.f384638d = bVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/upload/postui/jumpwidget/FinderBasePostJumpWidget$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b bVar = this.f384638d;
        if (bVar.f384641f != null) {
            bVar.k();
        } else {
            bVar.b();
        }
        bVar.i();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/upload/postui/jumpwidget/FinderBasePostJumpWidget$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

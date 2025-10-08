package nz4;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class d1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j1 f315649d;

    public d1(j1 j1Var) {
        this.f315649d = j1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/uic/file/FilePageLogicUIC$initOtherOpenWay$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ft4.f fVarD3 = this.f315649d.D3();
        if (fVarD3 != null) {
            fVarD3.v(new jy4.t());
        }
        ie0.a.h(this, "com/tencent/mm/ui/chatting/uic/file/FilePageLogicUIC$initOtherOpenWay$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package c75;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.h3;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class m0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f20402d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h3 f20403e;

    public m0(n0 n0Var, h3 h3Var) {
        this.f20402d = n0Var;
        this.f20403e = h3Var;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/recyclerview/RecyclerViewAdapterEx$onCreateViewHolder$7", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(motionEvent, "motionEvent");
        h3 h3VarL0 = this.f20402d.Y().l0(view);
        int adapterPosition = h3VarL0 != null ? h3VarL0.getAdapterPosition() : -1;
        n0 n0Var = this.f20402d;
        z zVar = n0Var.f20417p;
        boolean zF = zVar != null ? zVar.f(n0Var, view, adapterPosition, this.f20403e, motionEvent) : false;
        ie0.a.i(zF, this, "com/tencent/mm/view/recyclerview/RecyclerViewAdapterEx$onCreateViewHolder$7", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return zF;
    }
}

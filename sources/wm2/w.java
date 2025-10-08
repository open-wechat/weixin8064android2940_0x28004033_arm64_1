package wm2;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f393653d;

    public w(c0 c0Var) {
        this.f393653d = c0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/upload/postui/postwidget/FinderHighlightTopicWidget$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c0 c0Var = this.f393653d;
        if (c0Var.f393582o.length() == 0) {
            c0.a(c0Var);
        } else {
            c0Var.getClass();
            hp2.j.f264186a.a(c0Var.f393574d, ph5.c0.i(new hp2.f(3, 0, 0, new a0(c0Var), null, 22, null), new hp2.f(2, R.color.Red_100, 0, new b0(c0Var), null, 20, null)), null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/upload/postui/postwidget/FinderHighlightTopicWidget$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

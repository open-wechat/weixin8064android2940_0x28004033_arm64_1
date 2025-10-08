package ko2;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import pp2.f5;

/* loaded from: classes.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f292581d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f292582e;

    public a0(String str, e0 e0Var) {
        this.f292581d = str;
        this.f292582e = e0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/notice/NoticeBigCardWidget$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("finder_username", this.f292581d);
        ((f5) bv4.n0.c(f5.class)).getClass();
        b32.a1.f11528a.t(this.f292582e.f111732d, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/notice/NoticeBigCardWidget$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

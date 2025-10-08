package od2;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class u3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s3 f318608d;

    public u3(s3 s3Var) {
        this.f318608d = s3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveFastCommentAdapter$bindComment$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f318608d.f318531d.setText("");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/adapter/FinderLiveFastCommentAdapter$bindComment$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

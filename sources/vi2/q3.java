package vi2;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class q3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382363d;

    public q3(PostMainUIC postMainUIC) {
        this.f382363d = postMainUIC;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/post/PostMainUIC$initBackBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f382363d.U3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/post/PostMainUIC$initBackBtn$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

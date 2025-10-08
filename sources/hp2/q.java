package hp2;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f264240d;

    public q(t tVar) {
        this.f264240d = tVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/widget/post/PostImageWidget$refreshByIntent$2$1$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f264240d.f264162d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((PostMainUIC) zVar.a((AppCompatActivity) context).a(PostMainUIC.class)).J3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/widget/post/PostImageWidget$refreshByIntent$2$1$2$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

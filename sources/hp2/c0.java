package hp2;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p0 f264159d;

    public c0(p0 p0Var) {
        this.f264159d = p0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws IOException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/widget/post/PostVideoWidget$initFakeVideoLogic$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Context context = this.f264159d.f264162d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((PostMainUIC) zVar.a((AppCompatActivity) context).a(PostMainUIC.class)).J3();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/widget/post/PostVideoWidget$initFakeVideoLogic$1$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

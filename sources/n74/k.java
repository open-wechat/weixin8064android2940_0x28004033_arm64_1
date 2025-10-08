package n74;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.plugin.ting.comment.view.TingCommentFooter;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingCommentFooter f309309d;

    public k(TingCommentFooter tingCommentFooter) {
        this.f309309d = tingCommentFooter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/comment/view/TingCommentFooter$onFinishInflate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.ImageView");
        kotlin.jvm.internal.o.e(((ImageView) view).getTag(), "null cannot be cast to non-null type kotlin.Boolean");
        TingCommentFooter.d(this.f309309d, !((Boolean) r7).booleanValue());
        ie0.a.h(this, "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter$onFinishInflate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

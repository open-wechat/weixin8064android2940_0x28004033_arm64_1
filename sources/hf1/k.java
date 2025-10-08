package hf1;

import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.plugin.audio.comment.view.BizCommentFooter;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizCommentFooter f261074d;

    public k(BizCommentFooter bizCommentFooter) {
        this.f261074d = bizCommentFooter;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/audio/comment/view/BizCommentFooter$onFinishInflate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.ImageView");
        kotlin.jvm.internal.o.e(((ImageView) view).getTag(), "null cannot be cast to non-null type kotlin.Boolean");
        BizCommentFooter.d(this.f261074d, !((Boolean) r7).booleanValue());
        ie0.a.h(this, "com/tencent/mm/plugin/audio/comment/view/BizCommentFooter$onFinishInflate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

package hf1;

import android.view.View;
import com.tencent.mm.plugin.audio.comment.view.BizCommentFooter;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class m implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizCommentFooter f261076d;

    public m(BizCommentFooter bizCommentFooter) {
        this.f261076d = bizCommentFooter;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/audio/comment/view/BizCommentFooter$onFinishInflate$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        BizCommentFooter bizCommentFooter = this.f261076d;
        bizCommentFooter.getEditText().postDelayed(new l(bizCommentFooter), 0L);
        ie0.a.i(false, this, "com/tencent/mm/plugin/audio/comment/view/BizCommentFooter$onFinishInflate$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}

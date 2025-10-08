package n74;

import android.view.View;
import com.tencent.mm.plugin.ting.comment.view.TingCommentFooter;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class n implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingCommentFooter f309312d;

    public n(TingCommentFooter tingCommentFooter) {
        this.f309312d = tingCommentFooter;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ting/comment/view/TingCommentFooter$onFinishInflate$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        TingCommentFooter tingCommentFooter = this.f309312d;
        tingCommentFooter.getEditText().postDelayed(new m(tingCommentFooter), 0L);
        ie0.a.i(false, this, "com/tencent/mm/plugin/ting/comment/view/TingCommentFooter$onFinishInflate$4", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}

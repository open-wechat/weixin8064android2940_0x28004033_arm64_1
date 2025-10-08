package nf2;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.w2;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import j42.w;
import java.util.List;

/* loaded from: classes2.dex */
public final class b implements CommentDrawerContract.CloseDrawerCallback {

    /* renamed from: a */
    public final /* synthetic */ BaseFinderFeed f310842a;

    /* renamed from: b */
    public final /* synthetic */ s0 f310843b;

    /* renamed from: c */
    public final /* synthetic */ q f310844c;

    public b(BaseFinderFeed baseFinderFeed, s0 s0Var, q qVar) {
        this.f310842a = baseFinderFeed;
        this.f310843b = s0Var;
        this.f310844c = qVar;
    }

    @Override // com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract.CloseDrawerCallback
    public void a(int i16, List data, boolean z16) {
        FinderItem finderItemH;
        kotlin.jvm.internal.o.g(data, "data");
        boolean z17 = ((Number) a20.f118939a.K().p()).intValue() == 1;
        BaseFinderFeed baseFinderFeed = this.f310842a;
        int commentCount = (!z17 || (finderItemH = cl2.k.f24702a.h(baseFinderFeed.getItemId())) == null) ? baseFinderFeed.getFeedObject().getCommentCount() : finderItemH.getCommentCount();
        int i17 = commentCount;
        s0 s0Var = this.f310843b;
        TextView textView = (TextView) s0Var.n(R.id.c6s);
        if (i17 > 0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        textView.setText(w2.g(w.j(baseFinderFeed, context) ? 1 : 2, i17));
        q qVar = this.f310844c;
        BaseFinderFeed baseFinderFeed2 = this.f310842a;
        s0 s0Var2 = this.f310843b;
        View viewN = s0Var2.n(R.id.qhs);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        View viewN2 = s0Var.n(R.id.qku);
        kotlin.jvm.internal.o.f(viewN2, "getView(...)");
        qVar.v(baseFinderFeed2, s0Var2, (TextView) viewN, viewN2, i17);
    }
}

package i24;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.ui.view.StoryCommentView;

/* loaded from: classes4.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ StoryCommentView f266452d;

    /* renamed from: e */
    public final /* synthetic */ Context f266453e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(StoryCommentView storyCommentView, Context context) {
        super(2);
        this.f266452d = storyCommentView;
        this.f266453e = context;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        x14.a comment = (x14.a) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g(comment, "comment");
        StoryCommentView storyCommentView = this.f266452d;
        if (zBooleanValue) {
            storyCommentView.C = comment.f419397a;
            storyCommentView.D = comment.f419401e;
            storyCommentView.E = storyCommentView.f162079s.f441061g.indexOf(comment);
            storyCommentView.f(5);
        } else {
            int i16 = comment.f419408l;
            Context context = this.f266453e;
            String string = i16 == 0 ? context.getResources().getString(R.string.jlm) : context.getResources().getString(R.string.jlo);
            kotlin.jvm.internal.o.d(string);
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
            r1Var.g(string);
            r1Var.n(context.getString(R.string.t0));
            r1Var.k(-65536);
            r1Var.a(true);
            r1Var.b(new p0(storyCommentView, comment));
            r1Var.o();
        }
        return oh5.f0.f319900a;
    }
}

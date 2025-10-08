package i24;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.story.ui.view.StoryMsgView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes4.dex */
public final class v1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ StoryMsgView f266471d;

    /* renamed from: e */
    public final /* synthetic */ Context f266472e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v1(StoryMsgView storyMsgView, Context context) {
        super(1);
        this.f266471d = storyMsgView;
        this.f266472e = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        x14.a it = (x14.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StoryMsgView storyMsgView = this.f266471d;
        if (storyMsgView.getCommentInputView().getInputType() != -1) {
            storyMsgView.getCommentInputView().b();
        } else {
            String strE = v14.w.f377876t.e();
            String str = it.f419397a;
            if (x8.D0(strE, str)) {
                int i16 = it.f419408l;
                Context context = this.f266472e;
                String string = i16 == 0 ? context.getResources().getString(R.string.jln) : context.getResources().getString(R.string.jlo);
                kotlin.jvm.internal.o.d(string);
                com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(context);
                r1Var.g(string);
                r1Var.n(context.getString(R.string.t0));
                r1Var.k(-65536);
                r1Var.a(true);
                r1Var.b(new u1(storyMsgView, it));
                r1Var.o();
            } else {
                storyMsgView.f162134t = str;
                storyMsgView.f162136v = it.f419401e;
                storyMsgView.commentInputView.d(storyMsgView.f162139y, str, true);
                storyMsgView.commentInputView.e(0, true);
            }
        }
        return oh5.f0.f319900a;
    }
}

package i52;

import android.content.Context;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderCommentShareDialogFragment;
import com.tencent.mm.ui.widget.dialog.i1;
import qo4.w1;
import tw4.g4;
import tw4.o4;

/* loaded from: classes2.dex */
public final class j implements o4 {

    /* renamed from: d */
    public final /* synthetic */ FinderCommentShareDialogFragment f267075d;

    /* renamed from: e */
    public final /* synthetic */ Context f267076e;

    /* renamed from: f */
    public final /* synthetic */ i1 f267077f;

    public j(FinderCommentShareDialogFragment finderCommentShareDialogFragment, Context context, i1 i1Var) {
        this.f267075d = finderCommentShareDialogFragment;
        this.f267076e = context;
        this.f267077f = i1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        w1 w1Var = this.f267075d.f104294m;
        if (w1Var != null) {
            kotlin.jvm.internal.o.d(g4Var);
            ((com.tencent.mm.pluginsdk.forward.m) w1Var).aa(this.f267076e, g4Var, this.f267077f);
        }
    }
}

package ov2;

import com.tencent.mm.R;
import com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI;
import tw4.g4;
import tw4.o4;

/* loaded from: classes6.dex */
public final class l0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostCommentDialogUI f322652d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f322653e;

    public l0(PostCommentDialogUI postCommentDialogUI, String str) {
        this.f322652d = postCommentDialogUI;
        this.f322653e = str;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        Object obj = u3.j.f369215a;
        g4Var.d(1001, u3.f.a(this.f322652d, R.color.a2y), this.f322653e);
    }
}

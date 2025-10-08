package ov2;

import com.tencent.mm.plugin.game.luggage.ui.circle.PostCommentDialogUI;

/* loaded from: classes6.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ PostCommentDialogUI f322620d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(PostCommentDialogUI postCommentDialogUI) {
        super(0);
        this.f322620d = postCommentDialogUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f322620d.getIntent().getStringExtra("game_center_input_view_type");
        return stringExtra == null ? "" : stringExtra;
    }
}

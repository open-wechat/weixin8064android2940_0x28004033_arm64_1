package com.tencent.mm.plugin.emoji.ui;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class y0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiEditorActivity f93031d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(EmojiEditorActivity emojiEditorActivity, Continuation continuation) {
        super(2, continuation);
        this.f93031d = emojiEditorActivity;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y0(this.f93031d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((y0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        EmojiEditorActivity emojiEditorActivity = this.f93031d;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = emojiEditorActivity.B;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        return tw4.e1.i(emojiEditorActivity, R.string.bw5, R.string.bw6);
    }
}

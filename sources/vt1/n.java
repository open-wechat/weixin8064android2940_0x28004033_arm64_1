package vt1;

import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTrimView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class n extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f386041d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f386042e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(s sVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f386041d = sVar;
        this.f386042e = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f386041d, this.f386042e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        n nVar = (n) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        nVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        EmojiEditorTrimView emojiEditorTrimView = this.f386041d.f386050h;
        if (emojiEditorTrimView == null) {
            kotlin.jvm.internal.o.o("trimView");
            throw null;
        }
        emojiEditorTrimView.f92136r = emojiEditorTrimView.d(this.f386042e) - emojiEditorTrimView.f92124J;
        emojiEditorTrimView.invalidate();
        return f0.f319900a;
    }
}

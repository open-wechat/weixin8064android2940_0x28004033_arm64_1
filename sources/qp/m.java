package qp;

import android.content.Context;
import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338638d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f338639e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r3 f338640f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(EmojiDebugUI emojiDebugUI, kotlin.jvm.internal.f0 f0Var, r3 r3Var) {
        super(0);
        this.f338638d = emojiDebugUI;
        this.f338639e = f0Var;
        this.f338640f = r3Var;
    }

    @Override // di5.a
    public Object invoke() {
        co.a.makeText((Context) this.f338638d, (CharSequence) ("added " + this.f338639e.f292775d), 0).show();
        this.f338640f.dismiss();
        return oh5.f0.f319900a;
    }
}

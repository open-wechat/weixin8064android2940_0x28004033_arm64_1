package qp;

import com.tencent.mm.R;
import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes4.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f338625d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338626e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f338627f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(r3 r3Var, EmojiDebugUI emojiDebugUI, kotlin.jvm.internal.f0 f0Var) {
        super(0);
        this.f338625d = r3Var;
        this.f338626e = emojiDebugUI;
        this.f338627f = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        this.f338625d.setMessage(this.f338626e.getString(R.string.c0d) + ' ' + this.f338627f.f292775d);
        return oh5.f0.f319900a;
    }
}

package qp;

import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes4.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f338630d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338631e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f338632f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f338633g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f338634h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ r3 f338635i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(kotlin.jvm.internal.c0 c0Var, EmojiDebugUI emojiDebugUI, int i16, kotlin.jvm.internal.f0 f0Var, Object obj, r3 r3Var) {
        super(1);
        this.f338630d = c0Var;
        this.f338631e = emojiDebugUI;
        this.f338632f = i16;
        this.f338633g = f0Var;
        this.f338634h = obj;
        this.f338635i = r3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f338630d.f292771d = !((Boolean) obj).booleanValue();
        m2.j(this.f338631e.e, "addEmoji: " + this.f338632f + ", " + this.f338630d.f292771d, null);
        kotlin.jvm.internal.f0 f0Var = this.f338633g;
        f0Var.f292775d = f0Var.f292775d + 1;
        ah0.v.V(new k(this.f338635i, this.f338631e, f0Var));
        Object obj2 = this.f338634h;
        synchronized (obj2) {
            obj2.notifyAll();
        }
        return oh5.f0.f319900a;
    }
}

package qp;

import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.List;

/* loaded from: classes4.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f338643d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338644e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f338645f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f338646g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f338647h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f338648i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ r3 f338649m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(List list, EmojiDebugUI emojiDebugUI, kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.c0 c0Var2, Object obj, kotlin.jvm.internal.f0 f0Var, r3 r3Var) {
        super(0);
        this.f338643d = list;
        this.f338644e = emojiDebugUI;
        this.f338645f = c0Var;
        this.f338646g = c0Var2;
        this.f338647h = obj;
        this.f338648i = f0Var;
        this.f338649m = r3Var;
    }

    @Override // di5.a
    public Object invoke() {
        int size = this.f338643d.size();
        for (int i16 = 0; i16 < size; i16++) {
            m2.j(this.f338644e.e, "addEmoji: start " + i16 + ' ' + ((String) this.f338643d.get(i16)), null);
            EmojiDebugUI emojiDebugUI = this.f338644e;
            String str = (String) this.f338643d.get(i16);
            l lVar = new l(this.f338645f, this.f338644e, i16, this.f338648i, this.f338647h, this.f338649m);
            emojiDebugUI.getClass();
            new jq.b(0, 4, ph5.b0.c(str)).j().H(new p(emojiDebugUI, str, lVar));
            if (this.f338645f.f292771d || this.f338646g.f292771d) {
                break;
            }
            Object obj = this.f338647h;
            synchronized (obj) {
                obj.wait();
            }
        }
        ah0.v.V(new m(this.f338644e, this.f338648i, this.f338649m));
        return oh5.f0.f319900a;
    }
}

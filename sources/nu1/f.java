package nu1;

import com.tencent.mm.plugin.emoji.model.EmojiLogic;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import wq4.gg0;

/* loaded from: classes10.dex */
public final class f extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final f f314731d = new f();

    public f() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        j it = (j) obj;
        o.g(it, "it");
        gg0 gg0Var = it.f314737c;
        return String.valueOf(EmojiLogic.n(gg0Var != null ? gg0Var.D : null));
    }
}

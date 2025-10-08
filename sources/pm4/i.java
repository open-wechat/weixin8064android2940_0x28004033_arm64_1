package pm4;

import com.tencent.mm.storage.emotion.EmojiInfo;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.l;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;

/* loaded from: classes4.dex */
public final class i extends kq.j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f328932a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EmojiInfo f328933b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ g f328934c;

    public i(b bVar, EmojiInfo emojiInfo, g gVar) {
        this.f328932a = bVar;
        this.f328933b = emojiInfo;
        this.f328934c = gVar;
    }

    @Override // kq.j
    public void a(int i16, String str, dm.g gVar) {
        o0 o0Var = p1.f293214a;
        f3 f3Var = b0.f293133a;
        l.d(y0.a(f3Var), f3Var, null, new h(i16, this.f328932a, this.f328933b, this.f328934c, null), 2, null);
    }
}

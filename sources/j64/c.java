package j64;

import com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes10.dex */
public final class c extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusCardFeedUIC f277656d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f277657e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(TextStatusCardFeedUIC textStatusCardFeedUIC, e eVar) {
        super(0);
        this.f277656d = textStatusCardFeedUIC;
        this.f277657e = eVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f277656d.f163842s = !this.f277657e.f277665m;
        return f0.f319900a;
    }
}

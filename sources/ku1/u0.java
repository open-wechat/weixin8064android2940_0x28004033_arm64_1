package ku1;

import com.tencent.mm.plugin.emoji.ui.v3.model.EmojiStoreExchangeTask;
import com.tencent.wxmm.v2helper;
import rg0.j1;

/* loaded from: classes10.dex */
public final class u0 implements mu1.a0 {

    /* renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.o f294135d;

    /* renamed from: e, reason: collision with root package name */
    public final mu1.b0 f294136e;

    public u0(androidx.lifecycle.o lifecycle, mu1.b0 b0Var) {
        kotlin.jvm.internal.o.g(lifecycle, "lifecycle");
        this.f294135d = lifecycle;
        this.f294136e = b0Var;
    }

    @Override // mu1.a0
    public void p() {
    }

    @Override // mu1.a0
    public void r(String productId, String str, String str2, String str3, String str4) {
        kotlin.jvm.internal.o.g(productId, "productId");
        EmojiStoreExchangeTask emojiStoreExchangeTask = new EmojiStoreExchangeTask(productId, str, str2, str3, str4, new t0(this, productId));
        androidx.lifecycle.o lifecycle = this.f294135d;
        kotlin.jvm.internal.o.g(lifecycle, "lifecycle");
        lifecycle.a(emojiStoreExchangeTask);
        j1.n().f345592b.a(v2helper.EMethodSetNgStrength, emojiStoreExchangeTask);
        emojiStoreExchangeTask.f92997o.alive();
        emojiStoreExchangeTask.f92996n = new du1.l(emojiStoreExchangeTask.f92989d, emojiStoreExchangeTask.f92990e, emojiStoreExchangeTask.f92991f, emojiStoreExchangeTask.f92992g, emojiStoreExchangeTask.f92993h);
        j1.n().f345592b.g(emojiStoreExchangeTask.f92996n);
    }
}

package com.tencent.mm.plugin.emoji.ui.v3.model;

import androidx.lifecycle.m;
import androidx.lifecycle.v;
import androidx.lifecycle.y;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.EmotionStateChangeEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wxmm.v2helper;
import dl.u4;
import du1.l;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ku1.r0;
import ku1.s0;
import ku1.t0;
import mu1.e;
import rg0.j1;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\tBC\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b\u000b\u0010\f\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/v3/model/EmojiStoreExchangeTask;", "Landroidx/lifecycle/v;", "Lcom/tencent/mm/modelbase/u0;", "", "productId", "seriesId", "productName", "iconUrl", "panelUrl", "Lmu1/e;", "callback", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmu1/e;)V", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EmojiStoreExchangeTask implements v, u0 {

    /* renamed from: d */
    public final String f92989d;

    /* renamed from: e */
    public final String f92990e;

    /* renamed from: f */
    public final String f92991f;

    /* renamed from: g */
    public final String f92992g;

    /* renamed from: h */
    public final String f92993h;

    /* renamed from: i */
    public final e f92994i;

    /* renamed from: m */
    public final String f92995m;

    /* renamed from: n */
    public l f92996n;

    /* renamed from: o */
    public final EmojiStoreExchangeTask$mEmotionStateChangeListener$1 f92997o;

    public EmojiStoreExchangeTask(String productId, String str, String str2, String str3, String str4, e eVar) {
        o.g(productId, "productId");
        this.f92989d = productId;
        this.f92990e = str;
        this.f92991f = str2;
        this.f92992g = str3;
        this.f92993h = str4;
        this.f92994i = eVar;
        this.f92995m = "MicroMsg.EmojiStoreExchangeTask";
        this.f92997o = new IListener<EmotionStateChangeEvent>(b0.f50648d) { // from class: com.tencent.mm.plugin.emoji.ui.v3.model.EmojiStoreExchangeTask$mEmotionStateChangeListener$1
            public EmojiStoreExchangeTask$mEmotionStateChangeListener$1(b0 b0Var) {
                super(b0Var);
                this.__eventId = 449099204;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                EmotionStateChangeEvent event = (EmotionStateChangeEvent) iEvent;
                o.g(event, "event");
                u4 u4Var = event.f51454g;
                String str5 = u4Var.f214206a;
                EmojiStoreExchangeTask emojiStoreExchangeTask = this.f92998d;
                if (!o.b(str5, emojiStoreExchangeTask.f92989d)) {
                    return false;
                }
                m2.j(emojiStoreExchangeTask.f92995m, "callback: productId:" + u4Var.f214206a + " status:" + u4Var.f214207b + " progress:" + u4Var.f214208c, null);
                int i16 = u4Var.f214207b;
                e eVar2 = emojiStoreExchangeTask.f92994i;
                if (i16 != 6) {
                    if (eVar2 == null) {
                        return false;
                    }
                    t0 t0Var = (t0) eVar2;
                    ah0.v.V(new s0(t0Var.f294129a, i16, t0Var.f294130b));
                    return false;
                }
                if (eVar2 == null) {
                    return false;
                }
                t0 t0Var2 = (t0) eVar2;
                ah0.v.V(new r0(t0Var2.f294129a, t0Var2.f294130b, u4Var.f214208c));
                return false;
            }
        };
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var instanceof l) {
            o.b(n1Var, this.f92996n);
        }
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y source, m event) {
        o.g(source, "source");
        o.g(event, "event");
        if (event == m.ON_DESTROY) {
            this.f92997o.dead();
            j1.n().f345592b.s(v2helper.EMethodSetNgStrength, this);
        }
    }

    public /* synthetic */ EmojiStoreExchangeTask(String str, String str2, String str3, String str4, String str5, e eVar, int i16, i iVar) {
        this(str, str2, str3, str4, str5, (i16 & 32) != 0 ? null : eVar);
    }
}

package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.autogen.events.HomeUITabChangeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import wq4.wr0;

/* loaded from: classes9.dex */
public final class c3 implements com.tencent.mm.app.l2 {

    /* renamed from: d, reason: collision with root package name */
    public final pp2.z8 f99624d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f99625e;

    /* renamed from: f, reason: collision with root package name */
    public final FinderRedDotExpiredHandler$mainUiIndexChangeListener$1 f99626f;

    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.finder.extension.reddot.FinderRedDotExpiredHandler$mainUiIndexChangeListener$1] */
    public c3(pp2.z8 redDotManager) {
        kotlin.jvm.internal.o.g(redDotManager, "redDotManager");
        this.f99624d = redDotManager;
        this.f99625e = new com.tencent.mm.sdk.platformtools.q3("FinderRedDotExpired");
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f99626f = new IListener<HomeUITabChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.extension.reddot.FinderRedDotExpiredHandler$mainUiIndexChangeListener$1
            {
                this.__eventId = -1095690568;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                HomeUITabChangeEvent event = (HomeUITabChangeEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                if (event.f51785g.f213766a != 2) {
                    c3.a(this.f99553d, "otherTab", "Discovery", 0L, 4, null);
                    return false;
                }
                c3 c3Var = this.f99553d;
                c3Var.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotExpiredHandler", "[checkDoSync] source=findMoreFriend delayed=0", null);
                c3Var.f99625e.postDelayed(new w2(c3Var), 0L);
                c3.a(this.f99553d, "findMoreFriend", null, 0L, 6, null);
                return false;
            }
        };
    }

    public static void a(c3 c3Var, String str, String str2, long j16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            str2 = "";
        }
        String str3 = str2;
        if ((i16 & 4) != 0) {
            j16 = 0;
        }
        c3Var.f99625e.post(new y2(str, j16, str3, c3Var));
    }

    public final String b(wr0 wr0Var) {
        kotlin.jvm.internal.o.g(wr0Var, "<this>");
        return "check_expire_interval_sec=" + wr0Var.getInteger(1) + ", check_expire_max_count=" + wr0Var.getInteger(2) + ", check_expire_valid=" + wr0Var.getInteger(0);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        a(this, "onAppBackground", "Discovery", 0L, 4, null);
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
    }
}

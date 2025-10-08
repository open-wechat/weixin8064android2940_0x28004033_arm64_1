package com.tencent.mm.ui.conversation;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class p3 extends de5.m {

    /* renamed from: d, reason: collision with root package name */
    public final Map f195078d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public int f195079e = 0;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q3 f195080f;

    public p3(q3 q3Var) {
        this.f195080f = q3Var;
    }

    public final void b() {
        this.f195079e = 0;
        Map map = this.f195078d;
        ((HashMap) map).clear();
        this.f195080f.f195121d.clear();
        for (Map.Entry entry : nt0.e2.f(1).entrySet()) {
            int iG1 = ((com.tencent.mm.storage.p3) entry.getValue()).g1();
            this.f195079e += iG1;
            ((HashMap) map).put((String) entry.getKey(), Integer.valueOf(iG1));
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationUnreadHelper", "refreshAllFromDb totalCount = " + this.f195079e, null);
    }

    public final void c(String str) {
        int iD = !nt0.e2.h(str) ? nt0.e2.d(str, nt0.b2.f314098d) : 0;
        Integer num = (Integer) ((HashMap) this.f195078d).put(str, Integer.valueOf(iD));
        this.f195079e += num == null ? iD : iD - num.intValue();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationUnreadHelper", "refreshPartialFromDb username %s, preUnread %s, unread %d", str, num, Integer.valueOf(iD));
    }

    @Override // java.util.concurrent.Callable
    public Object call() {
        Integer numValueOf;
        synchronized (this) {
            if (this.f195080f.f195121d.size() > 1 || this.f195080f.f195121d.contains(null)) {
                b();
            } else if (this.f195080f.f195121d.size() > 0) {
                String str = (String) this.f195080f.f195121d.remove(0);
                if (str == null) {
                    b();
                } else {
                    c(str);
                }
            }
            numValueOf = Integer.valueOf(this.f195079e);
        }
        return numValueOf;
    }
}

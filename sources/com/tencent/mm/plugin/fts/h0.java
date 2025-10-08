package com.tencent.mm.plugin.fts;

import com.tencent.mm.autogen.events.UpdateLanguageEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;

/* loaded from: classes9.dex */
public class h0 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final String f129215n = k2.f(a3.f181960a);

    /* renamed from: o, reason: collision with root package name */
    public boolean f129216o = false;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ d0 f129217p;

    public h0(d0 d0Var) {
        this.f129217p = d0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "CheckLanguageUpdate";
    }

    @Override // fs2.c
    public boolean i() {
        int iK = (int) this.f129217p.f129185f.k(-3L, 0L);
        int iHashCode = this.f129215n.hashCode();
        boolean z16 = iK != iHashCode;
        this.f129216o = z16;
        if (iK != 0 && z16) {
            new UpdateLanguageEvent().e();
        }
        this.f129217p.f129185f.p(-3L, iHashCode);
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{changed: %b}", Boolean.valueOf(this.f129216o));
    }
}

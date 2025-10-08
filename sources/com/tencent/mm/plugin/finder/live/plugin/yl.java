package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class yl extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ kn f109156d;

    /* renamed from: e */
    public final /* synthetic */ dm f109157e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yl(kn knVar, dm dmVar) {
        super(0);
        this.f109156d = knVar;
        this.f109157e = dmVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f109156d.E.remove(this.f109157e.f106406h);
        this.f109156d.E.offerLast(this.f109157e.f106406h);
        while (this.f109156d.E.size() > 1000) {
            String str = (String) this.f109156d.E.pollFirst();
            if (str != null) {
                kn knVar = this.f109156d;
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftQueuePlugin", "comboIdBackToLiveMap remove: comboId=".concat(str), null);
            }
        }
        return oh5.f0.f319900a;
    }
}

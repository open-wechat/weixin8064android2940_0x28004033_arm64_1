package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes.dex */
public final class e90 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f106487d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e90(di5.l lVar) {
        super(1);
        this.f106487d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        di5.l lVar = this.f106487d;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(zBooleanValue));
        }
        return oh5.f0.f319900a;
    }
}

package com.tencent.mm.plugin.finder.assist;

/* loaded from: classes.dex */
public final class h0 implements com.tencent.mm.plugin.lite.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f96710a;

    public h0(di5.l lVar) {
        this.f96710a = lVar;
    }

    @Override // com.tencent.mm.plugin.lite.r
    public final boolean onDispatch(long j16, String str, Object obj, int i16) {
        di5.l lVar;
        if (!kotlin.jvm.internal.o.b(str, "finishSetWarningWording") || (lVar = this.f96710a) == null) {
            return false;
        }
        kotlin.jvm.internal.o.d(obj);
        lVar.invoke(obj);
        return false;
    }
}

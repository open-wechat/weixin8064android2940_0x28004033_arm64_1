package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class rd implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xd f431624d;

    public rd(xd xdVar) {
        this.f431624d = xdVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public final Object emit(Object obj, Continuation continuation) {
        xd xdVar = this.f431624d;
        com.tencent.mm.sdk.platformtools.m2.j(xdVar.f432146m, "updateMsgDisplayInfo: floatMsgRowConfigChanged collect value=" + obj, null);
        xdVar.S3("floatMsgRowConfigChanged", false);
        return oh5.f0.f319900a;
    }
}

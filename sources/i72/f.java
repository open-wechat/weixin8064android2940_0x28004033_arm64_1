package i72;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class f implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f267723d;

    public f(h hVar) {
        this.f267723d = hVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        String str = (String) obj;
        com.tencent.mm.sdk.platformtools.m2.j("AnchorMicCloudController", "liveMicAutoAcceptLiveData collect sessionId " + str, null);
        if (str != null) {
            this.f267723d.P3(str);
        }
        return oh5.f0.f319900a;
    }
}

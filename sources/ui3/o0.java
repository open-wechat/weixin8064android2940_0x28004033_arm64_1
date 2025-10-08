package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.ImproveCameraKitPluginLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class o0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public long f373164d;

    /* renamed from: e */
    public int f373165e;

    /* renamed from: f */
    public final /* synthetic */ ImproveCameraKitPluginLayout f373166f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(ImproveCameraKitPluginLayout improveCameraKitPluginLayout, Continuation continuation) {
        super(2, continuation);
        this.f373166f = improveCameraKitPluginLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o0(this.f373166f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00d2  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ui3.o0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

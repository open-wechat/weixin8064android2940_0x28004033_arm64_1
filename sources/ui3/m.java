package ui3;

import android.os.Bundle;
import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitPluginLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public long f373147d;

    /* renamed from: e, reason: collision with root package name */
    public int f373148e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f373149f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ CameraKitPluginLayout f373150g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Bundle f373151h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(y yVar, CameraKitPluginLayout cameraKitPluginLayout, Bundle bundle, Continuation continuation) {
        super(2, continuation);
        this.f373149f = yVar;
        this.f373150g = cameraKitPluginLayout;
        this.f373151h = bundle;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f373149f, this.f373150g, this.f373151h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x017a  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ui3.m.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

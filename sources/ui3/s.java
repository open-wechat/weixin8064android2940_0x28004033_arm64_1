package ui3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitRecordViewLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class s extends vh5.d {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f373183d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CameraKitRecordViewLayout f373184e;

    /* renamed from: f, reason: collision with root package name */
    public int f373185f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(CameraKitRecordViewLayout cameraKitRecordViewLayout, Continuation continuation) {
        super(continuation);
        this.f373184e = cameraKitRecordViewLayout;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        this.f373183d = obj;
        this.f373185f |= Integer.MIN_VALUE;
        return this.f373184e.j(this);
    }
}

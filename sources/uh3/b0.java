package uh3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.activity.TestActivity;
import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitRecordViewLayout;

/* loaded from: classes10.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TestActivity f373002d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(TestActivity testActivity) {
        super(0);
        this.f373002d = testActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (CameraKitRecordViewLayout) this.f373002d.findViewById(R.id.r14);
    }
}

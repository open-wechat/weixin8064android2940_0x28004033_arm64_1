package k15;

import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASActivity f285705d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(VASActivity vASActivity) {
        super(0);
        this.f285705d = vASActivity;
    }

    @Override // di5.a
    public Object invoke() {
        VASActivity vASActivity = this.f285705d;
        if (vASActivity != null) {
            vASActivity.setVasFinishInterceptor(null);
        }
        if (vASActivity != null) {
            vASActivity.finish();
        }
        return oh5.f0.f319900a;
    }
}

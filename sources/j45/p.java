package j45;

import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes12.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASActivity f276842d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(VASActivity vASActivity) {
        super(0);
        this.f276842d = vASActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return this.f276842d.createVASAnimLifecycle();
    }
}

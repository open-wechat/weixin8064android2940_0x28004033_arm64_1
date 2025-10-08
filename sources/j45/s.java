package j45;

import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes12.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASActivity f276845d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(VASActivity vASActivity) {
        super(0);
        this.f276845d = vASActivity;
    }

    @Override // di5.a
    public Object invoke() {
        VASActivity vASActivity = this.f276845d;
        return new n0(vASActivity.get_activity(), vASActivity.get_fragment());
    }
}

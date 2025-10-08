package j45;

import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes.dex */
public final class l extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASActivity f276830d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(VASActivity vASActivity) {
        super(0);
        this.f276830d = vASActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f276830d.getIntent().getBooleanExtra(VASActivity.KEY_DISABLE_VAS_PAGE_ANIM, false));
    }
}

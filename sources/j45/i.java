package j45;

import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.vas.VASActivity;

/* loaded from: classes9.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VASActivity f276820d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(VASActivity vASActivity) {
        super(0);
        this.f276820d = vASActivity;
    }

    @Override // di5.a
    public Object invoke() {
        s45.f fVar = MMFragmentActivity.aReporter;
        VASActivity vASActivity = this.f276820d;
        fVar.c(vASActivity.getIntent(), System.currentTimeMillis());
        MMFragmentActivity.aReporter.a(vASActivity.getIntent());
        return oh5.f0.f319900a;
    }
}

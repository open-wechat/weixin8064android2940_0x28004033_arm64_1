package sf3;

import com.tencent.mm.plugin.profile.half_screen.permission_view.PermissionView;
import hl.u;
import kotlin.jvm.internal.q;

/* loaded from: classes13.dex */
public final class f extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ PermissionView f355712d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(PermissionView permissionView) {
        super(0);
        this.f355712d = permissionView;
    }

    @Override // di5.a
    public Object invoke() {
        return new u(this.f355712d.getRootView());
    }
}

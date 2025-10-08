package sf3;

import android.content.res.Resources;
import com.tencent.mm.plugin.profile.half_screen.permission_view.PermissionView;
import y45.u1;

/* loaded from: classes13.dex */
public final class c implements u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PermissionView f355709a;

    public c(PermissionView permissionView) {
        this.f355709a = permissionView;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) throws Resources.NotFoundException {
        this.f355709a.setNotAllowSee(z16);
    }
}

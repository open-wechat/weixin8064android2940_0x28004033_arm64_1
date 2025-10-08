package sf3;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.profile.half_screen.permission_view.PermissionView;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class a implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PermissionView f355707d;

    public a(PermissionView permissionView) {
        this.f355707d = permissionView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/half_screen/permission_view/PermissionView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        PermissionView permissionView = this.f355707d;
        if ((permissionView.permission & 8) != 0) {
            permissionView.setTalkOnly(false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/profile/half_screen/permission_view/PermissionView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

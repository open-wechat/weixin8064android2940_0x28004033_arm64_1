package rt2;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class p implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f349510d;

    public p(q qVar) {
        this.f349510d = qVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/uic/AlbumQueryPermissionUIC$checkBottomPermissionTipsForOnlyCanShowMediaPart$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        q qVar = this.f349510d;
        AppCompatActivity activity = qVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        e eVar = (e) d05.z.f207384a.a(activity).a(e.class);
        m2.j(eVar.f349426f, "markJumpingPermissionChange: ", null);
        eVar.f349430m = true;
        eVar.M3("set_allow_all_tips");
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity activity2 = qVar.getActivity();
        ((g70.f) jVar).getClass();
        pp4.u.g(activity2);
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/uic/AlbumQueryPermissionUIC$checkBottomPermissionTipsForOnlyCanShowMediaPart$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

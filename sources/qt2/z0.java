package qt2;

import android.os.Build;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class z0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rt2.e f340103d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AlbumPreviewUI f340104e;

    public z0(AlbumPreviewUI albumPreviewUI, rt2.e eVar) {
        this.f340104e = albumPreviewUI;
        this.f340103d = eVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$27", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        AlbumPreviewUI albumPreviewUI = this.f340104e;
        if (!s3.h.e(albumPreviewUI, "android.permission.WRITE_EXTERNAL_STORAGE") || ((i16 = Build.VERSION.SDK_INT) >= 34 && albumPreviewUI.getApplicationInfo().targetSdkVersion >= 34)) {
            rt2.e eVar = this.f340103d;
            com.tencent.mm.sdk.platformtools.m2.j(eVar.f349426f, "markJumpingPermissionChange: ", null);
            eVar.f349430m = true;
            eVar.M3("go_grant_purview");
            h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
            AppCompatActivity context = albumPreviewUI.getContext();
            ((g70.f) jVar).getClass();
            pp4.u.g(context);
        } else {
            albumPreviewUI.A1 = ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ga(albumPreviewUI, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 145, albumPreviewUI.getString(R.string.hht), albumPreviewUI.getString(i16 < 33 ? R.string.fip : R.string.msk));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/AlbumPreviewUI$27", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

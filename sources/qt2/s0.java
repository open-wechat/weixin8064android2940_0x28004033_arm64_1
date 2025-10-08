package qt2;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;

/* loaded from: classes10.dex */
public class s0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rt2.e f340008d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AlbumPreviewUI f340009e;

    public s0(AlbumPreviewUI albumPreviewUI, rt2.e eVar) {
        this.f340009e = albumPreviewUI;
        this.f340008d = eVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        rt2.e eVar = this.f340008d;
        com.tencent.mm.sdk.platformtools.m2.j(eVar.f349426f, "markJumpingPermissionChange: ", null);
        eVar.f349430m = true;
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        AppCompatActivity context = this.f340009e.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
    }
}

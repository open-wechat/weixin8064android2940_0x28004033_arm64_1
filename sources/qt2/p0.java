package qt2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import iw1.c0;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class p0 implements et2.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AlbumPreviewUI f339962a;

    public p0(AlbumPreviewUI albumPreviewUI) {
        this.f339962a = albumPreviewUI;
    }

    @Override // et2.o
    public boolean a() {
        return true;
    }

    @Override // et2.o
    public void b(int i16) {
        AlbumPreviewUI albumPreviewUI = this.f339962a;
        if (i16 <= 0) {
            albumPreviewUI.getClass();
        } else {
            albumPreviewUI.N = i16;
            albumPreviewUI.C7(albumPreviewUI.f130129m.F());
        }
    }

    @Override // et2.o
    public ArrayList c() {
        a aVar = this.f339962a.f130129m;
        if (aVar == null) {
            return null;
        }
        return aVar.f339701g;
    }

    @Override // et2.o
    public boolean d() {
        ((ps0.i) ((fs0.g) bv4.n0.c(fs0.g.class))).getClass();
        ps0.f fVar = ps0.f.f330434a;
        boolean z16 = !((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(c0.clicfg_sns_maas_album_tips_display_force_disable, false);
        boolean z17 = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_SNS_SERVER_VIDEO_TEMPLATE_TIPS_DISABLE_INT, 0) == 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasActivityTemplateTipServiceImpl", "checkConfigEnableDisplay: " + z16 + ' ' + z17, null);
        return z16 && z17;
    }

    @Override // et2.o
    public AppCompatActivity getActivity() {
        return this.f339962a;
    }
}

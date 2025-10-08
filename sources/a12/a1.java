package a12;

import com.tencent.mm.plugin.fav.ui.widget.FavVideoView;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import hu0.d1;
import hu0.e1;
import java.util.Objects;
import vz1.g3;
import vz1.s1;

/* loaded from: classes3.dex */
public class a1 implements mh3.t, g3, d1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavVideoView f436d;

    public a1(FavVideoView favVideoView, q0 q0Var) {
        this.f436d = favVideoView;
    }

    @Override // hu0.d1
    public void a(int i16, e1 e1Var) {
        if (Objects.equals(this.f436d.B, e1Var.f264900c)) {
            if (i16 == 1) {
                b(2, e1Var.f264905h, (int) e1Var.f264902e, (int) e1Var.f264903f);
            } else {
                if (i16 != 4) {
                    return;
                }
                b(1, e1Var.f264905h, (int) e1Var.f264902e, (int) e1Var.f264903f);
            }
        }
    }

    public void b(int i16, String str, int i17, int i18) {
        FavVideoView favVideoView = this.f436d;
        String str2 = favVideoView.f95881d;
        q3 q3Var = favVideoView.f95882e;
        if ((i16 != 3 && i16 != 2) || !w6.k(str)) {
            q3Var.post(new x0(favVideoView, i17, i18));
            return;
        }
        ((VideoPlayerTextureView) favVideoView.f95884g).stop();
        q3Var.post(new p0(favVideoView));
        favVideoView.f95891q = str;
        x3.h(new z0(this));
    }

    @Override // mh3.t
    public void b1(int i16, mh3.y yVar) {
        if (yVar != null && yVar.field_dataId.equals(this.f436d.B)) {
            b(yVar.field_status, yVar.field_path, yVar.field_offset, yVar.field_totalLen);
        }
    }

    @Override // vz1.g3
    public void r5(s1 s1Var) {
        if (s1Var == null || x8.K0(s1Var.field_dataId) || !s1Var.field_dataId.equals(this.f436d.B)) {
            return;
        }
        b(s1Var.field_status, s1Var.field_path, s1Var.field_offset, s1Var.field_totalLen);
    }
}

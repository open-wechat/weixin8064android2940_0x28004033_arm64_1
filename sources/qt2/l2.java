package qt2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.qg;

/* loaded from: classes10.dex */
public class l2 implements zy0.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ s2 f339919a;

    public l2(s2 s2Var) {
        this.f339919a = s2Var;
    }

    @Override // zy0.f
    public int a() {
        s2 s2Var = this.f339919a;
        int iC = nk.c(s2Var.f340011g);
        int i16 = qg.a(s2Var.f340011g).f196355b - iC;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageAdapter", "onGetViewMaxHeightLocation >> maxHeight: %d, navBarHeight: %d", Integer.valueOf(i16), Integer.valueOf(iC));
        return i16;
    }

    @Override // zy0.f
    public int b() throws Resources.NotFoundException {
        o2 o2Var = this.f339919a.f340020s;
        int height = 0;
        if (o2Var != null) {
            ImagePreviewUI imagePreviewUI = ((k3$$d) o2Var).f339894a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewUI", "bottomHeightGetCallback >> titleFooterVisible: %b selectItemSize: %d", Boolean.valueOf(imagePreviewUI.K), Integer.valueOf(imagePreviewUI.f130183o.size()));
            if (imagePreviewUI.K) {
                int iF = is4.a.f(imagePreviewUI, R.dimen.f36734j2);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewUI", "operateBarHeight visible its height: %d", Integer.valueOf(iF));
                if (imagePreviewUI.f130177g.getVisibility() == 0) {
                    height = imagePreviewUI.f130177g.getHeight();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewUI", "mPreviewRecyclerView visible its height: %d", Integer.valueOf(height));
                }
                height += iF;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageAdapter", "onGetLocationCallback >> heightFromCallback: %d", Integer.valueOf(height));
        return height;
    }
}

package qt2;

import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class s4 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f340029d;

    public s4(ImagePreviewUI imagePreviewUI) {
        this.f340029d = imagePreviewUI;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException, ClassNotFoundException {
        int i16;
        ImagePreviewUI imagePreviewUI = this.f340029d;
        if (imagePreviewUI.M == 6) {
            imagePreviewUI.setResult(1);
            String strI = imagePreviewUI.f130176f.i(imagePreviewUI.f130184p.intValue());
            if (!x8.K0(strI)) {
                at2.m.f9124a.c(strI, imagePreviewUI.getIntent().getIntExtra("select_type_tag", 3), imagePreviewUI.f130184p.intValue());
            }
            imagePreviewUI.finish();
        }
        Intent intent = new Intent();
        intent.putExtra("isPreviewPhoto", imagePreviewUI.getIntent().getBooleanExtra("isPreviewPhoto", false));
        ArrayList arrayListQ6 = imagePreviewUI.Q6();
        if (arrayListQ6 == null || arrayListQ6.size() != 0) {
            i16 = 0;
        } else {
            GalleryItem$MediaItem galleryItem$MediaItemK = imagePreviewUI.f130176f.k(imagePreviewUI.f130184p.intValue());
            if (!imagePreviewUI.L || imagePreviewUI.f130176f == null || galleryItem$MediaItemK == null || galleryItem$MediaItemK.getType() != 2) {
                imagePreviewUI.E.performClick();
                i16 = 300;
            } else {
                imagePreviewUI.Z6(galleryItem$MediaItemK.f130043d);
                String strI2 = imagePreviewUI.f130176f.i(imagePreviewUI.f130184p.intValue());
                if (!x8.K0(strI2)) {
                    at2.m.f9124a.c(strI2, imagePreviewUI.getIntent().getIntExtra("select_type_tag", 3), imagePreviewUI.f130184p.intValue());
                }
                i16 = 0;
            }
        }
        int i17 = ft2.p0.j().f233543f;
        if (ph5.z.D(w1.f340074b, i17)) {
            intent.putStringArrayListExtra("preview_image_list", imagePreviewUI.Q6());
            imagePreviewUI.setResult(i17, intent);
            imagePreviewUI.finish();
        }
        if (ft2.p0.j().f233543f == 34) {
            intent.putStringArrayListExtra("preview_image_list", imagePreviewUI.Q6());
            imagePreviewUI.setResult(34, intent);
            imagePreviewUI.finish();
        }
        boolean z16 = true ^ imagePreviewUI.f130189r;
        boolean z17 = imagePreviewUI.L;
        if (i16 == 0) {
            imagePreviewUI.M6(intent, z17, z16);
        } else {
            ft2.x0 x0VarM = ft2.p0.m();
            t3 t3Var = new t3(imagePreviewUI, intent, z17, z16);
            x0VarM.getClass();
            x0VarM.a().postDelayed(t3Var, i16 >= 0 ? i16 : 0);
        }
        return Boolean.TRUE;
    }
}

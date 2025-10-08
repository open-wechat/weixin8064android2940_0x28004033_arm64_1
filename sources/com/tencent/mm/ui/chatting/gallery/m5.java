package com.tencent.mm.ui.chatting.gallery;

import android.view.MenuItem;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.modelmulti.SourceImgInfo;
import com.tencent.mm.modelmulti.WxaInfo;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class m5 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189130d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f189131e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189132f;

    public m5(ImageGalleryUI imageGalleryUI, com.tencent.mm.storage.i8 i8Var, ArrayList arrayList) {
        this.f189132f = imageGalleryUI;
        this.f189130d = i8Var;
        this.f189131e = arrayList;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        SourceImgInfo sourceImgInfoL8;
        boolean z16;
        g4Var.clear();
        com.tencent.mm.storage.i8 i8Var = this.f189130d;
        boolean zL2 = i8Var.L2();
        ImageGalleryUI imageGalleryUI = this.f189132f;
        if (zL2) {
            int i16 = ImageGalleryUI.f188615m4;
            sourceImgInfoL8 = imageGalleryUI.L8(i8Var);
        } else {
            sourceImgInfoL8 = null;
        }
        if (sourceImgInfoL8 != null && sourceImgInfoL8.f67118e == 10) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            if (b32.a1.f11528a.i(imageGalleryUI.getContext(), sourceImgInfoL8.f67117d, imageGalleryUI.f188638g2, g4Var, 23)) {
                return;
            }
        }
        int i17 = ImageGalleryUI.f188615m4;
        if (imageGalleryUI.V7(2) && imageGalleryUI.Z8(imageGalleryUI.f188646i2.f448151a)) {
            w80.g2 g2Var = imageGalleryUI.T2;
            zx4.y0 y0Var = imageGalleryUI.f188646i2;
            ((ScanCodeSheetItemLogic) g2Var).e(y0Var.f448151a, y0Var.f448152b, imageGalleryUI.f188638g2, g4Var, 3);
            this.f189131e.add(9);
            return;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = imageGalleryUI.f188638g2;
        final WxaInfo wxaInfoN8 = imageGalleryUI.N8(i8Var);
        if (wxaInfoN8 == null) {
            z16 = false;
        } else {
            g4Var.q(15, wxaInfoN8.f67121e, imageGalleryUI.getString(R.string.a4l), 0, 0);
            i1Var.D = new tw4.j4() { // from class: com.tencent.mm.ui.chatting.gallery.ImageGalleryUI$$r
                @Override // tw4.j4
                public final void a(ImageView imageView, ImageView imageView2, MenuItem menuItem) {
                    int i18 = ImageGalleryUI.f188615m4;
                    imageView.setBackground(null);
                    imageView.setImageDrawable(null);
                    vu0.a aVarB = vu0.a.b();
                    String str = wxaInfoN8.f67122f;
                    wu0.f fVar = new wu0.f();
                    fVar.f417282c = true;
                    fVar.f417294o = R.raw.actionsheet_default_appbrand_icon;
                    fVar.f417299t = true;
                    aVarB.h(str, imageView, fVar.a());
                }
            };
            imageGalleryUI.z8(com.tencent.mm.plugin.appbrand.service.a0.f83454g, com.tencent.mm.plugin.appbrand.service.z.f83651e, wxaInfoN8);
            z16 = true;
        }
        if (z16) {
            return;
        }
        imageGalleryUI.getClass();
        if (((xt.s) ((vj.v6) bv4.n0.c(vj.v6.class))).aa() && imageGalleryUI.J8(i8Var) != null) {
            g4Var.g(21, imageGalleryUI.getString(R.string.nvl), R.raw.icons_outlined_subscriptions);
        }
    }
}

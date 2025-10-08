package com.tencent.mm.plugin.fav.ui;

import android.view.View;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.plugin.scanner.ImageQBarDataBean;
import com.tencent.mm.plugin.scanner.ScanCodeSheetItemLogic;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class l3 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f95562d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s3 f95563e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f95564f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FavImgGalleryUI f95565g;

    public l3(FavImgGalleryUI favImgGalleryUI, List list, s3 s3Var, List list2) {
        this.f95565g = favImgGalleryUI;
        this.f95562d = list;
        this.f95563e = s3Var;
        this.f95564f = list2;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        View viewB;
        FavImgGalleryUI favImgGalleryUI = this.f95565g;
        favImgGalleryUI.f94817i.o(null);
        g4Var.clear();
        g4Var.setHeaderTitle("");
        int i16 = 0;
        while (true) {
            List list = this.f95562d;
            if (i16 >= list.size()) {
                return;
            }
            if (((Integer) list.get(i16)).intValue() == 3) {
                com.tencent.mm.ui.widget.dialog.i1 i1Var = favImgGalleryUI.f94817i;
                favImgGalleryUI.getClass();
                s3 s3Var = this.f95563e;
                RecogQBarOfImageFileResultEvent recogQBarOfImageFileResultEvent = s3Var.f95746a;
                ArrayList arrayListA = com.tencent.mm.pluginsdk.ui.tools.i6.f181266a.a(recogQBarOfImageFileResultEvent);
                if (arrayListA.size() == 0) {
                    viewB = null;
                } else {
                    ImageQBarDataBean imageQBarDataBean = (ImageQBarDataBean) arrayListA.get(0);
                    o3 o3Var = new o3(favImgGalleryUI, recogQBarOfImageFileResultEvent, imageQBarDataBean);
                    if (!s3Var.f95747b) {
                        ((ScanCodeSheetItemLogic) favImgGalleryUI.f94824s).h(imageQBarDataBean.f149282e, imageQBarDataBean.f149281d);
                        s3Var.f95747b = true;
                    }
                    viewB = ((ScanCodeSheetItemLogic) favImgGalleryUI.f94824s).b(o3Var, imageQBarDataBean.f149282e, imageQBarDataBean.f149281d, 3);
                }
                i1Var.o(viewB);
            } else {
                g4Var.f(((Integer) list.get(i16)).intValue(), (CharSequence) this.f95564f.get(i16));
            }
            i16++;
        }
    }
}

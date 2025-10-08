package qt2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.c0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class o4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f339960d;

    public o4(ImagePreviewUI imagePreviewUI) {
        this.f339960d = imagePreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        RecordConfigProvider recordConfigProviderC;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ImagePreviewUI imagePreviewUI = this.f339960d;
        GalleryItem$MediaItem galleryItem$MediaItemK = imagePreviewUI.f130176f.k(imagePreviewUI.f130184p.intValue());
        if (galleryItem$MediaItemK != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewUI", "[mEditVideoBtnInNormalFooter click] raw:%s orignal:%s", galleryItem$MediaItemK.f130044e, galleryItem$MediaItemK.f130043d);
            String str = galleryItem$MediaItemK.f130044e;
            imagePreviewUI.f130180l1 = str;
            if (x8.K0(str) || imagePreviewUI.f130187q) {
                imagePreviewUI.f130180l1 = galleryItem$MediaItemK.f130043d;
                imagePreviewUI.f130186p1 = "";
            } else {
                imagePreviewUI.f130186p1 = galleryItem$MediaItemK.f130043d;
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImagePreviewUI", "[mEditVideoBtnInNormalFooter click] item == null mPosition:%s", imagePreviewUI.f130184p);
            imagePreviewUI.f130180l1 = imagePreviewUI.f130176f.i(imagePreviewUI.f130184p.intValue());
            long jIntValue = imagePreviewUI.f130184p.intValue();
            String str2 = imagePreviewUI.K1;
            GalleryItem$MediaItem galleryItem$MediaItemB = GalleryItem$MediaItem.b(2, jIntValue, str2, str2, "video_edit");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(galleryItem$MediaItemB);
            ft2.p0.o(arrayList2);
        }
        String str3 = x8.K0(imagePreviewUI.f130186p1) ? imagePreviewUI.f130180l1 : imagePreviewUI.f130186p1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewUI", "editVideoMaxTimeLength : %d", Integer.valueOf(imagePreviewUI.P));
        oh5.l lVarSa = ((q90.t4) ((r90.p4) bv4.n0.c(r90.p4.class))).sa();
        Object obj = lVarSa.f319907d;
        Object obj2 = lVarSa.f319908e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewUI", "edit video path:%s thumb path:%s", obj, obj2);
        String str4 = (String) obj;
        String str5 = (String) obj2;
        if (imagePreviewUI.L) {
            recordConfigProviderC = ((q90.h4) ((r90.f4) bv4.n0.c(r90.f4.class))).aa(str3, imagePreviewUI.P * 1000, str4, str5, 34, imagePreviewUI.Q6());
            recordConfigProviderC.f146474z = false;
            recordConfigProviderC.f146469u = Boolean.TRUE;
            recordConfigProviderC.f146471w = 600000;
            recordConfigProviderC.M.putBoolean("key_edit_video_remux_show_progress", ((d80.x1) ((e80.v0) bv4.n0.c(e80.v0.class))).aa());
        } else if (imagePreviewUI.f130192s1) {
            recordConfigProviderC = RecordConfigProvider.c(str3, "", "");
            ((d80.r2) ((e80.e1) bv4.n0.c(e80.e1.class))).aa(recordConfigProviderC, true);
            recordConfigProviderC.f146471w = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(c0.clicfg_imagepreview_c2c_edit_max_video_duration, 3600) * 1000;
            recordConfigProviderC.f146474z = false;
            recordConfigProviderC.f146469u = Boolean.TRUE;
            recordConfigProviderC.F = imagePreviewUI.X6();
            recordConfigProviderC.a(2, "com.tencent.mm.plugin.vlog.ui.video.EditorVideoCompositionPluginLayout");
            recordConfigProviderC.M.putBoolean("key_edit_video_remux_show_progress", ((d80.x1) ((e80.v0) bv4.n0.c(e80.v0.class))).aa());
            recordConfigProviderC.M.putBoolean("key_edit_video_need_remux_by_edit_change", true);
            recordConfigProviderC.M.putInt("KEY_TEC_REPORTRemuxHevcEncode_SCENE", 2);
        } else {
            recordConfigProviderC = RecordConfigProvider.c(str3, str4, str5);
            recordConfigProviderC.f146471w = imagePreviewUI.P * 1000;
            recordConfigProviderC.F = imagePreviewUI.X6();
        }
        RecordConfigProvider recordConfigProvider = recordConfigProviderC;
        recordConfigProvider.f146462n = mu0.r.Ka().Ra();
        if (imagePreviewUI.f130200w1) {
            recordConfigProvider.M.putInt("KEY_TEC_REPORTRemuxHevcEncode_SCENE", 65);
        }
        UICustomParam uICustomParam = new UICustomParam((go.a) null);
        Map map = uICustomParam.f61692h;
        ((HashMap) map).put("plugin_filter", Boolean.TRUE);
        ((HashMap) map).put("plugin_poi", true);
        ((HashMap) map).put("plugin_tip", true);
        ((HashMap) map).put("plugin_menu", true);
        recordConfigProvider.f146463o = uICustomParam;
        if (!imagePreviewUI.f130194t1) {
            lp1.g.f299044a.j("SnsPublishProcess", "actionTrace_", 5, jp1.u.f281698f);
            imagePreviewUI.f130194t1 = true;
        }
        gi3.i.f247264a.f(imagePreviewUI.getContext(), 4370, R.anim.f34723e0, -1, recordConfigProvider, 2, 0);
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

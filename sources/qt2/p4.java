package qt2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public class p4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f339965d;

    public p4(ImagePreviewUI imagePreviewUI) {
        this.f339965d = imagePreviewUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        RecordConfigProvider recordConfigProviderC;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ImagePreviewUI imagePreviewUI = this.f339965d;
        String strI = imagePreviewUI.f130176f.i(imagePreviewUI.f130184p.intValue());
        if (x8.K0(strI)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImagePreviewUI", "get path error, position %d", imagePreviewUI.f130184p);
            ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        oh5.l lVarSa = ((q90.t4) ((r90.p4) bv4.n0.c(r90.p4.class))).sa();
        Object obj = lVarSa.f319907d;
        Object obj2 = lVarSa.f319908e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImagePreviewUI", "edit video path:%s thumb path:%s", obj, obj2);
        String str = (String) obj;
        String str2 = (String) obj2;
        if (imagePreviewUI.L) {
            recordConfigProviderC = ((q90.h4) ((r90.f4) bv4.n0.c(r90.f4.class))).aa(strI, imagePreviewUI.P * 1000, str, str2, 33, imagePreviewUI.Q6());
        } else {
            recordConfigProviderC = RecordConfigProvider.c(strI, str, str2);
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
        if (((GalleryItem$VideoMediaItem) imagePreviewUI.f130176f.k(imagePreviewUI.f130184p.intValue())).f130059w >= (imagePreviewUI.P * 1000) + 500) {
            imagePreviewUI.f130196u1 = true;
        }
        if (!imagePreviewUI.f130194t1) {
            lp1.g.f299044a.j("SnsPublishProcess", "actionTrace_", 5, jp1.u.f281698f);
            imagePreviewUI.f130194t1 = true;
        }
        gi3.i.f247264a.f(imagePreviewUI.getContext(), 4370, R.anim.f34723e0, -1, recordConfigProvider, 2, 0);
        ie0.a.h(this, "com/tencent/mm/plugin/gallery/ui/ImagePreviewUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

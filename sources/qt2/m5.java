package qt2;

import android.content.Intent;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.plugin.gallery.ui.SmartGalleryUI;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.net.URLEncoder;

/* loaded from: classes10.dex */
public class m5 implements t5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SmartGalleryUI f339932a;

    public m5(SmartGalleryUI smartGalleryUI) {
        this.f339932a = smartGalleryUI;
    }

    public void a(ft2.e2 e2Var) {
        String str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryUI", "onAlbumClick, albumId: %s, albumName: %s.", e2Var.f233391c, e2Var.f233392d);
        SmartGalleryUI smartGalleryUI = this.f339932a;
        Intent intent = new Intent(smartGalleryUI, (Class<?>) AlbumPreviewUI.class);
        intent.putExtras(smartGalleryUI.getIntent());
        intent.putExtra("send_raw_img", smartGalleryUI.f130234w);
        if (smartGalleryUI.f130229r) {
            ft2.f2 f2Var = e2Var.f233396h;
            if (f2Var == null || !f2Var.f233402a) {
                intent.putExtra("select_type_tag", 0);
            } else {
                intent.putExtra("select_type_tag", 1);
            }
        } else {
            intent.putExtra("select_type_tag", 2);
        }
        try {
            ft2.h2 h2Var = e2Var.f233390b;
            if (h2Var == null || (str = h2Var.f233422c) == null) {
                str = "";
            }
            String str2 = e2Var.f233392d;
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18269, URLEncoder.encode(str, ProtocolPackage.ServerEncoding), URLEncoder.encode(str2 != null ? str2 : "", ProtocolPackage.ServerEncoding));
        } catch (Exception unused) {
        }
        intent.putExtra("is_from_smart_gallery", true);
        String str3 = e2Var.f233392d;
        if (x8.K0(str3)) {
            str3 = e2Var.f233390b.f233422c;
        }
        intent.putExtra("title_from_smart_gallery", str3);
        intent.putExtra("album_id_from_smart_gallery", e2Var.f233391c);
        smartGalleryUI.startActivityForResult(intent, 1);
    }
}

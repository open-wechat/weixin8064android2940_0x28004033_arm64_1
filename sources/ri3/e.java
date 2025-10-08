package ri3;

import bv4.n0;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.c0;
import iw1.e0;
import kotlin.jvm.internal.o;
import v55.c1;
import v55.y;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f346385a = new e();

    public final void a(RecordConfigProvider provider) {
        o.g(provider, "provider");
        boolean zNa = false;
        int i16 = c1.f378898a.i(y.RepairerConfig_Media_PhotoImproveEdit_Int, 0);
        if (i16 == 0) {
            zNa = ((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_photo_edit_improve_enable, true);
        } else if (i16 == 1) {
            zNa = true;
        }
        m2.j("MicroMsg.ImproveEditPhotoConfig", "getPhotoEditProvider >> " + zNa, null);
        provider.M.putBoolean("key_edit_enable_emoji_search", true);
        if (zNa) {
            provider.a(1, "com.tencent.mm.plugin.recordvideo.plugin.improve_photo.ImproveBaseEditPhotoLayout");
        }
    }
}

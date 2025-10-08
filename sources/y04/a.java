package y04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import kotlin.jvm.internal.o;
import rj.k;
import wk5.n0;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f428624a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final String f428625b = z04.c.f440988a.a();

    public final void a(SnsPublishLivePhotoItem item) {
        SnsMethodCalculate.markStartTimeMs("deleteLivePhotoDir", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
        o.g(item, "item");
        m2.j("MicroMsg.MultiPicFileHelper", "deleteLivePhotoDir " + item.g(), null);
        String strB = b(item);
        SnsMethodCalculate.markStartTimeMs("safeDeleteDir", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
        m2.j("MicroMsg.MultiPicFileHelper", "safeDeleteDir >> " + strB, null);
        if (n0.A(strB, "draft", false, 2, null) && !n0.y(strB, "DCIM", true)) {
            m2.j("MicroMsg.MultiPicFileHelper", "delete dir ret >> " + w6.g(strB, true), null);
        }
        SnsMethodCalculate.markEndTimeMs("safeDeleteDir", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
        SnsMethodCalculate.markEndTimeMs("deleteLivePhotoDir", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
    }

    public final String b(SnsPublishLivePhotoItem snsPublishLivePhotoItem) {
        SnsMethodCalculate.markStartTimeMs("getLivePhotoDir", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
        String str = f428625b + snsPublishLivePhotoItem.g() + '/';
        if (!w6.k(str)) {
            m2.j("MicroMsg.MultiPicFileHelper", "create sns draft livePhoto dir:" + str + " result:" + w6.v(str), null);
        }
        SnsMethodCalculate.markEndTimeMs("getLivePhotoDir", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
        return str;
    }

    public final String c(SnsPublishLivePhotoItem item) {
        SnsMethodCalculate.markStartTimeMs("getLivePhotoParsePath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
        o.g(item, "item");
        String strB = b(item);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(strB);
        sb6.append("pre_temp_sns_live_photo_parse_");
        StringBuilder sb7 = new StringBuilder();
        String strB2 = item.b();
        o.d(strB2);
        sb7.append(strB2);
        sb7.append(System.currentTimeMillis());
        byte[] bytes = sb7.toString().getBytes(wk5.c.f393260a);
        o.f(bytes, "getBytes(...)");
        sb6.append(k.g(bytes));
        String string = sb6.toString();
        SnsMethodCalculate.markEndTimeMs("getLivePhotoParsePath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
        return string;
    }

    public final long d(String fromPath, String toPath) {
        SnsMethodCalculate.markStartTimeMs("safeCopyFile", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
        o.g(fromPath, "fromPath");
        o.g(toPath, "toPath");
        m2.j("MicroMsg.MultiPicFileHelper", "copyFile >> fromPath: " + fromPath + " toPath: " + toPath, null);
        if (n0.y(fromPath, "draft", false)) {
            m2.s("MicroMsg.MultiPicFileHelper", "is already copy", null);
            SnsMethodCalculate.markEndTimeMs("safeCopyFile", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
            return -1L;
        }
        long jD = w6.d(fromPath, toPath, false);
        SnsMethodCalculate.markEndTimeMs("safeCopyFile", "com.tencent.mm.plugin.sns.ui.widget.multi_image.util.MultiPicFileHelper");
        return jD;
    }
}

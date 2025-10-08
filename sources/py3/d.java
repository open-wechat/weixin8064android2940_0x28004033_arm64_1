package py3;

import android.graphics.BitmapFactory;
import android.util.Size;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public q2 f331869a;

    /* renamed from: b, reason: collision with root package name */
    public final x0 f331870b = y0.a(p1.f293216c.plus(r3.a(null, 1, null)));

    public final Size a(String path) throws IOException {
        SnsMethodCalculate.markStartTimeMs("getThumbSize", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader");
        o.g(path, "path");
        if (!w6.k(path)) {
            Size size = new Size(0, 0);
            SnsMethodCalculate.markEndTimeMs("getThumbSize", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader");
            return size;
        }
        BitmapFactory.Options optionsJ0 = x.j0(path);
        Size size2 = optionsJ0 != null ? new Size(optionsJ0.outWidth, optionsJ0.outHeight) : new Size(0, 0);
        SnsMethodCalculate.markEndTimeMs("getThumbSize", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader");
        return size2;
    }

    public final void b(ImageView targetView, String str) {
        SnsMethodCalculate.markStartTimeMs("loadImage", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader");
        o.g(targetView, "targetView");
        m2.j("MicroMsg.SnsCmtFooterImageLoader", "loadImage >> path: " + str, null);
        q2 q2Var = this.f331869a;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        targetView.post(new c(str, targetView, this));
        SnsMethodCalculate.markEndTimeMs("loadImage", "com.tencent.mm.plugin.sns.ui.comment.emoticon.util.SnsCmtFooterImageLoader");
    }
}

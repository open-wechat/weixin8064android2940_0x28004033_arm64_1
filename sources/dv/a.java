package dv;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import e80.f1;
import wk5.n0;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f216180a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final String f216181b = q7.b("bizcache") + "/media_tmp/";

    public final String a(f1 mediaItem) {
        kotlin.jvm.internal.o.g(mediaItem, "mediaItem");
        String strB = b(mediaItem);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(strB);
        sb6.append("_parse_");
        StringBuilder sb7 = new StringBuilder();
        String str = mediaItem.f219648b;
        kotlin.jvm.internal.o.d(str);
        sb7.append(str);
        sb7.append(System.currentTimeMillis());
        byte[] bytes = sb7.toString().getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        sb6.append(rj.k.g(bytes));
        sb6.append(".mp4");
        return sb6.toString();
    }

    public final String b(f1 f1Var) {
        String str = f216181b + f1Var.f219657k + '/';
        if (!w6.k(str)) {
            m2.j("MicroMsg.BizFlutterSelectPhotoFileHelper", "create biz livePhoto dir:" + str + " result:" + w6.v(str), null);
        }
        return str;
    }

    public final long c(String fromPath, String toPath) {
        kotlin.jvm.internal.o.g(fromPath, "fromPath");
        kotlin.jvm.internal.o.g(toPath, "toPath");
        m2.j("MicroMsg.BizFlutterSelectPhotoFileHelper", "copyFile >> fromPath: " + fromPath + " toPath: " + toPath, null);
        if (!n0.y(fromPath, f216181b, false)) {
            return w6.d(fromPath, toPath, false);
        }
        m2.s("MicroMsg.BizFlutterSelectPhotoFileHelper", "is already copy", null);
        return -1L;
    }
}

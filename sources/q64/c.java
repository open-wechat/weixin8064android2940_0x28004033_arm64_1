package q64;

import com.tencent.mm.sdk.platformtools.m2;
import dm.m;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f333499a = new c();

    /* JADX WARN: Removed duplicated region for block: B:10:0x0059 A[PHI: r7
  0x0059: PHI (r7v6 float) = (r7v3 float), (r7v5 float) binds: [B:9:0x0057, B:15:0x0065] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.os.Bundle a(android.content.Context r6, int r7, int r8) {
        /*
            r5 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r6, r0)
            boolean r0 = r6 instanceof android.app.Activity
            if (r0 == 0) goto Lf
            android.app.Activity r6 = (android.app.Activity) r6
            android.content.Context r6 = r6.getBaseContext()
        Lf:
            android.content.res.Resources r0 = r6.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r0 = r0.widthPixels
            android.content.res.Resources r6 = r6.getResources()
            android.util.DisplayMetrics r6 = r6.getDisplayMetrics()
            int r6 = r6.heightPixels
            int r6 = java.lang.Math.min(r0, r6)
            float r0 = (float) r8
            r1 = 1065353216(0x3f800000, float:1.0)
            float r0 = r0 * r1
            float r2 = (float) r7
            float r0 = r0 / r2
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            android.widget.ImageView$ScaleType r3 = android.widget.ImageView.ScaleType.CENTER_CROP
            int r3 = r3.ordinal()
            java.lang.String r4 = "scaleType"
            r2.putInt(r4, r3)
            int r7 = r7 - r8
            int r7 = java.lang.Math.abs(r7)
            r8 = 10
            java.lang.String r3 = "height"
            java.lang.String r4 = "width"
            if (r7 > r8) goto L53
            r2.putInt(r4, r6)
            r2.putInt(r3, r6)
            goto L70
        L53:
            r7 = 1058013184(0x3f100000, float:0.5625)
            int r8 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r8 >= 0) goto L5b
        L59:
            r0 = r7
            goto L67
        L5b:
            int r7 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r7 >= 0) goto L60
            goto L67
        L60:
            r7 = 1068009609(0x3fa88889, float:1.3166667)
            int r8 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r8 >= 0) goto L59
        L67:
            r2.putInt(r4, r6)
            float r6 = (float) r6
            float r6 = r6 * r0
            int r6 = (int) r6
            r2.putInt(r3, r6)
        L70:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: q64.c.a(android.content.Context, int, int):android.os.Bundle");
    }

    public final b b(String mediaId, String url, String path, int i16, String fileFormat, String urlToken, String str, String str2, m mVar, String tag) {
        o.g(mediaId, "mediaId");
        o.g(url, "url");
        o.g(path, "path");
        o.g(fileFormat, "fileFormat");
        o.g(urlToken, "urlToken");
        o.g(tag, "tag");
        b bVar = new b();
        bVar.f214947d = "task_TPPlayUtil";
        bVar.field_mediaId = mediaId;
        bVar.D1 = url.concat(urlToken);
        bVar.A = 60;
        bVar.B = 60;
        bVar.f214980y1 = 1;
        bVar.W = 8;
        bVar.field_requestVideoFormat = i16;
        bVar.field_fullpath = path;
        bVar.Z = 4;
        bVar.Y = 4;
        bVar.P1 = str;
        bVar.T1 = mVar;
        bVar.Q1 = true;
        bVar.R1 = true;
        bVar.O1 = str2;
        bVar.V1 = fileFormat;
        bVar.W1 = url;
        bVar.X1 = urlToken;
        m2.j(tag, "[createVideoPlayCDNTask] finder video, reqFormat=" + i16 + " fileFormat=" + fileFormat + ", decodeKey=" + str + ' ' + urlToken + " mediaId=" + mediaId + " url=" + bVar.D1 + ' ', null);
        return bVar;
    }
}

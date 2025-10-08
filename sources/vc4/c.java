package vc4;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.WindowManager;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.vfs.w6;
import iw1.d0;
import iw1.e0;
import java.io.IOException;
import kotlin.jvm.internal.o;
import lt2.i;
import oy1.e;
import tb4.l0;
import y10.s0;

/* loaded from: classes10.dex */
public final class c {

    /* renamed from: a */
    public static final c f380935a = new c();

    /* renamed from: b */
    public static final float f380936b = ((e) ((e0) n0.c(e0.class))).ma(d0.clicfg_finder_full_screen_inside_radio, 1.7777778f);

    public final float a(Context context, float f16) {
        o.g(context, "context");
        Object systemService = context.getSystemService("window");
        o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        return (f16 * displayMetrics.density) / context.getResources().getDisplayMetrics().density;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0089, code lost:
    
        r6 = r6 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(java.lang.String r10) {
        /*
            r9 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.o.g(r10, r0)
            java.lang.Class<iw1.e0> r0 = iw1.e0.class
            bv4.m r0 = bv4.n0.c(r0)
            iw1.e0 r0 = (iw1.e0) r0
            iw1.d0 r1 = iw1.d0.clicfg_finder_jumpe_check_gop_size
            oy1.e r0 = (oy1.e) r0
            r2 = 1
            boolean r0 = r0.Na(r1, r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r3 = "getGOPSize path:"
            r1.<init>(r3)
            r1.append(r10)
            java.lang.String r3 = " enable:"
            r1.append(r3)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "MicroMsg.FinderEditUtil"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r3, r1, r4)
            boolean r1 = com.tencent.mm.vfs.w6.k(r10)
            r5 = 0
            if (r1 != 0) goto L3c
            if (r0 == 0) goto L3c
            return r5
        L3c:
            fo.c r0 = new fo.c
            r0.<init>()
            r0.k(r10)     // Catch: java.lang.Throwable -> L98 java.lang.Exception -> L9d
            int r1 = r0.d()     // Catch: java.lang.Throwable -> L98 java.lang.Exception -> L9d
            r6 = r5
        L49:
            if (r6 >= r1) goto L71
            android.media.MediaFormat r7 = r0.e(r6)     // Catch: java.lang.Throwable -> L98 java.lang.Exception -> L9d
            java.lang.String r8 = "getTrackFormat(...)"
            kotlin.jvm.internal.o.f(r7, r8)     // Catch: java.lang.Throwable -> L98 java.lang.Exception -> L9d
            java.lang.String r8 = "mime"
            java.lang.String r7 = r7.getString(r8)     // Catch: java.lang.Throwable -> L98 java.lang.Exception -> L9d
            java.lang.String r8 = "video"
            if (r7 == 0) goto L67
            boolean r7 = wk5.n0.y(r7, r8, r5)     // Catch: java.lang.Throwable -> L98 java.lang.Exception -> L9d
            if (r7 != r2) goto L67
            r7 = r2
            goto L68
        L67:
            r7 = r5
        L68:
            if (r7 == 0) goto L6e
            r0.i(r6)     // Catch: java.lang.Throwable -> L98 java.lang.Exception -> L9d
            goto L71
        L6e:
            int r6 = r6 + 1
            goto L49
        L71:
            r1 = 102400(0x19000, float:1.43493E-40)
            java.nio.ByteBuffer r1 = java.nio.ByteBuffer.allocate(r1)     // Catch: java.lang.Throwable -> L98 java.lang.Exception -> L9d
            r6 = r5
        L79:
            int r7 = r0.f(r1, r5)     // Catch: java.lang.Exception -> L96 java.lang.Throwable -> L98
            if (r7 <= 0) goto L92
            android.media.MediaExtractor r7 = r0.f232252a     // Catch: java.lang.Exception -> L96 java.lang.Throwable -> L98
            int r7 = r7.getSampleFlags()     // Catch: java.lang.Exception -> L96 java.lang.Throwable -> L98
            if (r7 != r2) goto L8c
            if (r6 <= 0) goto L8c
            int r6 = r6 + 1
            goto L92
        L8c:
            int r6 = r6 + 1
            r0.a()     // Catch: java.lang.Exception -> L96 java.lang.Throwable -> L98
            goto L79
        L92:
            r0.g()
            goto La1
        L96:
            r5 = r6
            goto L9d
        L98:
            r10 = move-exception
            r0.g()
            throw r10
        L9d:
            r0.g()
            r6 = r5
        La1:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "path:"
            r0.<init>(r1)
            r0.append(r10)
            java.lang.String r10 = "  gop:"
            r0.append(r10)
            r0.append(r6)
            java.lang.String r10 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r10, r4)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: vc4.c.b(java.lang.String):int");
    }

    public final float c() {
        return l0.f363172a.a() ? 1.3333334f : 1.1666666f;
    }

    public final void d(String source, String dst) {
        o.g(source, "source");
        o.g(dst, "dst");
        ((x10.e0) ((s0) n0.c(s0.class))).getClass();
        i.f300429a.a(source, dst);
    }

    public final void e(long j16, int i16, Bitmap bitmap, String path) throws IOException {
        o.g(bitmap, "bitmap");
        o.g(path, "path");
        x.z0(bitmap, i16, Bitmap.CompressFormat.JPEG, path, false);
        for (int i17 = 0; j16 > 0 && w6.l(path) > j16 && i16 > 0 && i17 <= 5; i17++) {
            i16 -= 5;
            x.z0(bitmap, i16, Bitmap.CompressFormat.JPEG, path, false);
        }
        m2.j("MicroMsg.FinderEditUtil", "makePhotoSizeConformity  maxSize:" + j16 + "  compressQuality:" + i16 + " size:" + w6.k(path), null);
    }

    public final void f(View view) {
        o.g(view, "<this>");
        view.post(new b(view));
    }
}

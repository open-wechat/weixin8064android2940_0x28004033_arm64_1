package ki3;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class e1 implements r2 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f290012d;

    /* renamed from: e, reason: collision with root package name */
    public final String f290013e;

    /* renamed from: f, reason: collision with root package name */
    public Bitmap f290014f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f290015g;

    public e1(ImageView bgView, ui3.z status) {
        kotlin.jvm.internal.o.g(bgView, "bgView");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290012d = bgView;
        this.f290013e = "MicroMsg.EditVideoBgPlugin";
        this.f290015g = bgView.getContext();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(fn0.b r10, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider r11) {
        /*
            r9 = this;
            android.content.Context r0 = r9.f290015g
            java.lang.String r1 = "info"
            kotlin.jvm.internal.o.g(r10, r1)
            java.lang.String r1 = r9.f290013e
            java.lang.String r2 = "initLogic"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)
            r1 = 0
            if (r11 == 0) goto L1b
            java.lang.Boolean r2 = r11.f146466r
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.o.b(r2, r4)
            goto L1c
        L1b:
            r2 = r1
        L1c:
            if (r2 == 0) goto Lad
            kk3.e0 r2 = kk3.e0.f290924a
            java.lang.String r4 = r10.d()
            kk3.d0 r2 = r2.a(r4)
            if (r2 == 0) goto Lad
            r4 = 1
            int r5 = r2.f290913b
            int r6 = r2.f290912a
            int r2 = r2.f290915d
            if (r2 == 0) goto L3b
            r7 = 180(0xb4, float:2.52E-43)
            if (r2 != r7) goto L38
            goto L3b
        L38:
            if (r5 <= r6) goto L3f
            goto L3d
        L3b:
            if (r6 <= r5) goto L3f
        L3d:
            r2 = r4
            goto L40
        L3f:
            r2 = r1
        L40:
            if (r2 == 0) goto La3
            int r11 = r11.F
            r2 = 3
            if (r11 != r2) goto La3
            yw4.j r11 = new yw4.j     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L72
            r11.<init>(r0)     // Catch: java.lang.Throwable -> L70 java.lang.Exception -> L72
            java.lang.String r2 = r10.f231923a     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9b
            int r10 = r10.f231926d     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9b
            long r5 = (long) r10     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9b
            r7 = 1000(0x3e8, double:4.94E-321)
            long r5 = r5 * r7
            android.graphics.Bitmap r10 = s63.d.q(r2, r5)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9b
            android.graphics.Bitmap r10 = ah0.v.Q(r10)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9b
            if (r10 == 0) goto L6a
            r2 = 1101004800(0x41a00000, float:20.0)
            r11.b(r10, r2)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9b
            r9.f290014f = r10     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9b
            android.widget.ImageView r2 = r9.f290012d     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9b
            r2.setImageBitmap(r10)     // Catch: java.lang.Exception -> L6e java.lang.Throwable -> L9b
        L6a:
            r11.destroy()
            goto L92
        L6e:
            r10 = move-exception
            goto L74
        L70:
            r10 = move-exception
            goto L9d
        L72:
            r10 = move-exception
            r11 = r3
        L74:
            java.lang.String r2 = "MicroMsg.EditVideoPlayPlugin"
            java.lang.String r5 = "rsblur exception"
            java.lang.Object[] r6 = new java.lang.Object[r1]     // Catch: java.lang.Throwable -> L9b
            com.tencent.mm.sdk.platformtools.m2.n(r2, r10, r5, r6)     // Catch: java.lang.Throwable -> L9b
            int r10 = com.tencent.mm.sdk.platformtools.m2.g()     // Catch: java.lang.Throwable -> L9b
            if (r10 < r4) goto L8d
            java.lang.String r10 = "RenderScript Exception"
            android.widget.Toast r10 = co.a.makeText(r0, r10, r1)     // Catch: java.lang.Throwable -> L9b
            r10.show()     // Catch: java.lang.Throwable -> L9b
        L8d:
            r9.f290014f = r3     // Catch: java.lang.Throwable -> L9b
            if (r11 == 0) goto L92
            goto L6a
        L92:
            yi3.h r10 = yi3.h.f437076a
            com.tencent.mm.autogen.mmdata.rpt.StoryDoPublishStruct r10 = yi3.h.f437079d
            r0 = 2
            r10.D = r0
            goto Lad
        L9b:
            r10 = move-exception
            r3 = r11
        L9d:
            if (r3 == 0) goto La2
            r3.destroy()
        La2:
            throw r10
        La3:
            r9.f290014f = r3
            yi3.h r10 = yi3.h.f437076a
            com.tencent.mm.autogen.mmdata.rpt.StoryDoPublishStruct r10 = yi3.h.f437079d
            r0 = 1
            r10.D = r0
        Lad:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ki3.e1.a(fn0.b, com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider):void");
    }

    public final String b() {
        String string;
        if (this.f290014f == null) {
            return null;
        }
        kk3.c0 c0Var = kk3.c0.f290904a;
        String strValueOf = String.valueOf(System.currentTimeMillis());
        if (strValueOf == null) {
            string = "";
        } else {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(((String) ((oh5.n) kk3.c0.f290907d).getValue()) + strValueOf + ".p");
            sb6.append(".blurt");
            string = sb6.toString();
        }
        com.tencent.mm.sdk.platformtools.x.z0(this.f290014f, 100, Bitmap.CompressFormat.JPEG, string, false);
        return string;
    }

    @Override // ki3.r2
    public void release() {
        Bitmap bitmap = this.f290014f;
        boolean z16 = false;
        if (bitmap != null && !bitmap.isRecycled()) {
            z16 = true;
        }
        if (z16) {
            Bitmap bitmap2 = this.f290014f;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            this.f290014f = null;
        }
    }

    @Override // ki3.r2
    public void reset() {
        ImageView imageView = this.f290012d;
        imageView.setBackgroundColor(imageView.getContext().getResources().getColor(R.color.a9e));
    }
}

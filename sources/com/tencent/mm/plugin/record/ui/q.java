package com.tencent.mm.plugin.record.ui;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.tencent.mm.graphics.MMBitmapFactory$Options;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.t2;
import com.tencent.mm.vfs.w6;
import com.tencent.tavkit.component.TAVPlayer;
import wq4.zk0;

/* loaded from: classes7.dex */
public final class q extends oh3.b2 implements e0 {

    /* renamed from: f, reason: collision with root package name */
    public final v f146242f;

    /* renamed from: g, reason: collision with root package name */
    public final String f146243g;

    public q(v forwardLogic) {
        kotlin.jvm.internal.o.g(forwardLogic, "forwardLogic");
        this.f146242f = forwardLogic;
        this.f146243g = "MicroMsg.ForwardRecordImageServiceProxy";
    }

    @Override // com.tencent.mm.plugin.record.ui.e0
    public Bitmap a(d0 args) throws Throwable {
        int i16;
        int i17;
        kotlin.jvm.internal.o.g(args, "args");
        zk0 zk0Var = args.f146151a;
        int i18 = zk0Var.I;
        if (i18 != 2 && i18 != 4) {
            return i(zk0Var, args.f146153c, args.f146152b);
        }
        String str = zk0Var.W;
        if (!w6.k(str)) {
            return null;
        }
        rj.j jVar = this.f319635e;
        Bitmap bitmap = (Bitmap) ((mn0.h) jVar).get(str);
        if (bitmap != null) {
            return bitmap;
        }
        MMBitmapFactory$Options mMBitmapFactory$Options = new MMBitmapFactory$Options();
        ((BitmapFactory.Options) mMBitmapFactory$Options).inJustDecodeBounds = true;
        Bitmap bitmapD = com.tencent.mm.graphics.e.d(str, mMBitmapFactory$Options);
        String str2 = this.f146243g;
        if (bitmapD != null) {
            m2.j(str2, "bitmap recycled %s", bitmapD);
            bitmapD.recycle();
        }
        boolean z16 = t2.c(((BitmapFactory.Options) mMBitmapFactory$Options).outWidth, ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight) && ((BitmapFactory.Options) mMBitmapFactory$Options).outWidth > 480;
        boolean z17 = t2.e(((BitmapFactory.Options) mMBitmapFactory$Options).outWidth, ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight) && ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight > 480;
        if (z16 || z17) {
            int i19 = ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight;
            i16 = ((BitmapFactory.Options) mMBitmapFactory$Options).outWidth;
            i17 = i19;
        } else {
            i17 = TAVPlayer.VIDEO_PLAYER_HEIGHT;
            i16 = 960;
        }
        int iA = com.tencent.mm.sdk.platformtools.l.a(str);
        if (iA == 90 || iA == 270) {
            int i26 = i16;
            i16 = i17;
            i17 = i26;
        }
        Bitmap bitmapO = com.tencent.mm.sdk.platformtools.x.O(str, i17, i16, false);
        if (bitmapO != null) {
            Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapO, iA);
            ((mn0.h) jVar).put(str, bitmapS0);
            return bitmapS0;
        }
        m2.e(str2, "extractThumbNail fail, temBmp is null, filePath = " + str, null);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0060  */
    @Override // com.tencent.mm.plugin.record.ui.e0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.graphics.Bitmap b(com.tencent.mm.plugin.record.ui.c0 r11) throws java.lang.Throwable {
        /*
            r10 = this;
            java.lang.String r0 = "args"
            kotlin.jvm.internal.o.g(r11, r0)
            wq4.zk0 r0 = r11.f146138a
            java.lang.String r0 = r0.V
            boolean r1 = com.tencent.mm.vfs.w6.k(r0)
            r2 = 0
            r3 = 0
            r4 = 1
            if (r1 != 0) goto L77
            com.tencent.mm.plugin.record.ui.v r0 = r10.f146242f
            r0.getClass()
            wq4.zk0 r11 = r11.f146138a
            java.lang.String r1 = "dataItem"
            kotlin.jvm.internal.o.f(r11, r1)
            xn4.h r1 = oh3.x2.d(r11)
            ls.k r5 = new ls.k
            java.lang.String r6 = "Preview"
            r5.<init>(r6, r1, r4)
            java.lang.Class<hs.c0> r6 = hs.c0.class
            bv4.m r6 = bv4.n0.c(r6)
            hs.c0 r6 = (hs.c0) r6
            gs.s r6 = (gs.s) r6
            java.lang.String r5 = r6.Fa(r5)
            oh5.g r6 = com.tencent.mm.plugin.record.ui.v.f146270c
            oh5.n r6 = (oh5.n) r6
            java.lang.Object r6 = r6.getValue()
            java.util.HashSet r6 = (java.util.HashSet) r6
            boolean r6 = r6.add(r5)
            if (r6 == 0) goto L60
            java.lang.String r6 = r11.V
            if (r6 == 0) goto L53
            boolean r6 = wk5.n0.K(r6)
            r6 = r6 ^ r4
            if (r6 != r4) goto L53
            r2 = r4
        L53:
            if (r2 == 0) goto L60
            com.tencent.mm.plugin.record.ui.s r2 = new com.tencent.mm.plugin.record.ui.s
            r2.<init>(r5, r1, r11, r3)
            com.tencent.mm.sdk.coroutines.LifecycleScope r11 = r0.f146272b
            us4.i.d(r11, r3, r2, r4, r3)
            goto L76
        L60:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            r11.append(r5)
            java.lang.String r0 = " already download"
            r11.append(r0)
            java.lang.String r11 = r11.toString()
            java.lang.String r0 = "MicroMsg.AppMsg.ForwardRecordMsgDataLogic"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r11, r3)
        L76:
            return r3
        L77:
            com.tencent.mm.graphics.MMBitmapFactory$Options r1 = new com.tencent.mm.graphics.MMBitmapFactory$Options
            r1.<init>()
            r1.inJustDecodeBounds = r4
            android.graphics.Bitmap r5 = com.tencent.mm.graphics.e.d(r0, r1)
            java.lang.String r6 = r10.f146243g
            if (r5 == 0) goto L92
            java.lang.String r7 = "bitmap recycle %s"
            java.lang.Object[] r8 = new java.lang.Object[]{r5}
            com.tencent.mm.sdk.platformtools.m2.j(r6, r7, r8)
            r5.recycle()
        L92:
            int r5 = r1.outHeight
            int r7 = r1.outWidth
            int r8 = r11.f146141d
            if (r7 <= r8) goto La1
            int r5 = r1.outHeight
            int r5 = r5 * r8
            int r7 = r1.outWidth
            int r5 = r5 / r7
            r7 = r8
        La1:
            int r7 = java.lang.Math.max(r4, r7)
            int r4 = java.lang.Math.max(r4, r5)
            int r11 = r11.f146141d
            if (r7 <= r11) goto Lb4
            int r4 = r1.outHeight
            int r4 = r4 * r11
            int r1 = r1.outWidth
            int r4 = r4 / r1
            r7 = r11
        Lb4:
            int r11 = com.tencent.mm.sdk.platformtools.l.a(r0)
            r1 = 90
            if (r11 == r1) goto Lc1
            r1 = 270(0x10e, float:3.78E-43)
            if (r11 == r1) goto Lc1
            goto Lc4
        Lc1:
            r9 = r7
            r7 = r4
            r4 = r9
        Lc4:
            android.graphics.Bitmap r1 = com.tencent.mm.sdk.platformtools.x.O(r0, r4, r7, r2)
            if (r1 != 0) goto Ldc
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r1 = "extractThumbNail fail, temBmp is null, filePath = "
            r11.<init>(r1)
            r11.append(r0)
            java.lang.String r11 = r11.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r6, r11, r3)
            return r3
        Ldc:
            float r11 = (float) r11
            android.graphics.Bitmap r11 = com.tencent.mm.sdk.platformtools.x.s0(r1, r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.record.ui.q.b(com.tencent.mm.plugin.record.ui.c0):android.graphics.Bitmap");
    }

    @Override // com.tencent.mm.plugin.record.ui.e0
    public void c(b0 args) throws Throwable {
        int i16;
        int i17;
        kotlin.jvm.internal.o.g(args, "args");
        zk0 zk0Var = args.f146129b;
        int i18 = zk0Var.I;
        if (i18 != 2 && i18 != 4) {
            e(args.f146128a, zk0Var, args.f146131d, args.f146130c, args.f146132e, args.f146133f, args.f146134g);
            return;
        }
        String str = zk0Var.W;
        if (w6.k(str)) {
            rj.j jVar = this.f319635e;
            Bitmap bitmap = (Bitmap) ((mn0.h) jVar).get(str);
            if (bitmap != null) {
                args.f146128a.setImageBitmap(bitmap);
                return;
            }
            MMBitmapFactory$Options mMBitmapFactory$Options = new MMBitmapFactory$Options();
            ((BitmapFactory.Options) mMBitmapFactory$Options).inJustDecodeBounds = true;
            Bitmap bitmapD = com.tencent.mm.graphics.e.d(str, mMBitmapFactory$Options);
            String str2 = this.f146243g;
            if (bitmapD != null) {
                m2.j(str2, "bitmap recycled %s", bitmapD);
                bitmapD.recycle();
            }
            boolean z16 = t2.c(((BitmapFactory.Options) mMBitmapFactory$Options).outWidth, ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight) && ((BitmapFactory.Options) mMBitmapFactory$Options).outWidth > 480;
            boolean z17 = t2.e(((BitmapFactory.Options) mMBitmapFactory$Options).outWidth, ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight) && ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight > 480;
            if (z16 || z17) {
                int i19 = ((BitmapFactory.Options) mMBitmapFactory$Options).outHeight;
                i16 = ((BitmapFactory.Options) mMBitmapFactory$Options).outWidth;
                i17 = i19;
            } else {
                i17 = TAVPlayer.VIDEO_PLAYER_HEIGHT;
                i16 = 960;
            }
            int iA = com.tencent.mm.sdk.platformtools.l.a(str);
            if (iA == 90 || iA == 270) {
                int i26 = i16;
                i16 = i17;
                i17 = i26;
            }
            Bitmap bitmapO = com.tencent.mm.sdk.platformtools.x.O(str, i17, i16, false);
            if (bitmapO != null) {
                Bitmap bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapO, iA);
                ((mn0.h) jVar).put(str, bitmapS0);
                args.f146128a.setImageBitmap(bitmapS0);
            } else {
                m2.e(str2, "extractThumbNail fail, temBmp is null, filePath = " + str, null);
                args.f146128a.setImageResource(args.f146132e);
            }
        }
    }
}

package com.tencent.mm.plugin.sns.ui.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.Size;
import com.tencent.mm.autogen.events.SnsCommentUpdateEvent;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import dl.kv;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import wq4.lv5;
import wq4.mv5;
import wq4.q84;
import wq4.s84;
import wq4.tv5;
import wq4.uu5;

/* loaded from: classes4.dex */
public final class n2 implements com.tencent.mm.plugin.sns.model.i0 {

    /* renamed from: d */
    public static final n2 f161365d;

    /* renamed from: e */
    public static final HashMap f161366e;

    static {
        n2 n2Var = new n2();
        f161365d = n2Var;
        f161366e = new HashMap();
        com.tencent.mm.plugin.sns.model.m0 m0VarZb = l4.Zb();
        m0VarZb.getClass();
        SnsMethodCalculate.markStartTimeMs("addDownLoadEndListenerImpl", "com.tencent.mm.plugin.sns.model.DownloadManager");
        ((CopyOnWriteArraySet) m0VarZb.f154689j).add(n2Var);
        SnsMethodCalculate.markEndTimeMs("addDownLoadEndListenerImpl", "com.tencent.mm.plugin.sns.model.DownloadManager");
        l4.Na().f154494l = n2Var;
    }

    public static final boolean a(mv5 mv5Var) {
        SnsMethodCalculate.markStartTimeMs("commentHasNormalContent", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        boolean zL = mv5Var != null ? f161365d.l(mv5Var) : false;
        SnsMethodCalculate.markEndTimeMs("commentHasNormalContent", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        return zL;
    }

    public static final boolean b(mv5 mv5Var) {
        SnsMethodCalculate.markStartTimeMs("commentIsEmoticonComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        boolean z16 = false;
        if ((mv5Var != null ? f161365d.m(mv5Var) : false) && my3.a.f307780a.b()) {
            z16 = true;
        }
        SnsMethodCalculate.markEndTimeMs("commentIsEmoticonComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        return z16;
    }

    public static final boolean c(mv5 mv5Var) {
        SnsMethodCalculate.markStartTimeMs("commentIsEmoticonCommentWithoutCheckConfig", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        boolean zM = mv5Var != null ? f161365d.m(mv5Var) : false;
        SnsMethodCalculate.markEndTimeMs("commentIsEmoticonCommentWithoutCheckConfig", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        return zM;
    }

    public static final boolean d(mv5 mv5Var) {
        SnsMethodCalculate.markStartTimeMs("commentIsImageComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        boolean z16 = false;
        if (mv5Var != null ? f161365d.n(mv5Var) : false) {
            SnsMethodCalculate.markStartTimeMs("canBrowseCmtImg", "com.tencent.mm.plugin.sns.ui.comment.emoticon.config.SnsCmtEmoticonConfig");
            boolean z17 = my3.a.f307783d || my3.a.f307784e;
            SnsMethodCalculate.markEndTimeMs("canBrowseCmtImg", "com.tencent.mm.plugin.sns.ui.comment.emoticon.config.SnsCmtEmoticonConfig");
            if (z17) {
                z16 = true;
            }
        }
        SnsMethodCalculate.markEndTimeMs("commentIsImageComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        return z16;
    }

    public static final boolean e(mv5 mv5Var) {
        SnsMethodCalculate.markStartTimeMs("commentIsImageCommentWithoutCheckConfig", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        boolean zN = mv5Var != null ? f161365d.n(mv5Var) : false;
        SnsMethodCalculate.markEndTimeMs("commentIsImageCommentWithoutCheckConfig", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        return zN;
    }

    /* JADX WARN: Removed duplicated region for block: B:263:0x03cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void k(android.content.Context r23, java.lang.String r24, wq4.mv5 r25, android.text.SpannableStringBuilder r26, com.tencent.mm.plugin.sns.ui.widget.m r27) {
        /*
            Method dump skipped, instructions count: 1599
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.widget.n2.k(android.content.Context, java.lang.String, wq4.mv5, android.text.SpannableStringBuilder, com.tencent.mm.plugin.sns.ui.widget.m):void");
    }

    public static final mv5 p(com.tencent.mm.plugin.sns.storage.q1 q1Var) {
        SnsMethodCalculate.markStartTimeMs("snsCommentToSnsCommentInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        mv5 mv5VarR = q1Var != null ? f161365d.r(q1Var) : new mv5();
        SnsMethodCalculate.markEndTimeMs("snsCommentToSnsCommentInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        return mv5VarR;
    }

    public final int f(int i16) {
        SnsMethodCalculate.markStartTimeMs("dp2px", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, i16);
        SnsMethodCalculate.markEndTimeMs("dp2px", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        return iB;
    }

    public final Bitmap g(Bitmap bitmap, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("getCropThumbBitmap", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (i16 == i17) {
            if (height > width) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(width));
                arrayList.add(Integer.valueOf(width));
                arrayList.add(Integer.valueOf((height - width) / 2));
                arrayList.add(0);
                arrayList.add(bitmap);
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/widget/SnsCommentMediaLoadManager", "getCropThumbBitmap", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/sns/ui/widget/SnsCommentMediaLoadManager", "getCropThumbBitmap", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
                SnsMethodCalculate.markEndTimeMs("getCropThumbBitmap", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
                return bitmapCreateBitmap;
            }
            if (height >= width) {
                SnsMethodCalculate.markEndTimeMs("getCropThumbBitmap", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
                return bitmap;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(height));
            arrayList2.add(Integer.valueOf(height));
            arrayList2.add(0);
            arrayList2.add(Integer.valueOf((width - height) / 2));
            arrayList2.add(bitmap);
            Object obj2 = new Object();
            Collections.reverse(arrayList2);
            ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/widget/SnsCommentMediaLoadManager", "getCropThumbBitmap", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap((Bitmap) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue(), ((Integer) arrayList2.get(2)).intValue(), ((Integer) arrayList2.get(3)).intValue(), ((Integer) arrayList2.get(4)).intValue());
            ie0.a.e(obj2, bitmapCreateBitmap2, "com/tencent/mm/plugin/sns/ui/widget/SnsCommentMediaLoadManager", "getCropThumbBitmap", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            kotlin.jvm.internal.o.f(bitmapCreateBitmap2, "createBitmap(...)");
            SnsMethodCalculate.markEndTimeMs("getCropThumbBitmap", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
            return bitmapCreateBitmap2;
        }
        if (i16 > i17) {
            if (width <= height) {
                SnsMethodCalculate.markEndTimeMs("getCropThumbBitmap", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
                return bitmap;
            }
            int i18 = (int) ((height * 4.0d) / 3);
            if (width <= i18) {
                SnsMethodCalculate.markEndTimeMs("getCropThumbBitmap", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
                return bitmap;
            }
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(Integer.valueOf(height));
            arrayList3.add(Integer.valueOf(i18));
            arrayList3.add(0);
            arrayList3.add(Integer.valueOf((width - i18) / 2));
            arrayList3.add(bitmap);
            Object obj3 = new Object();
            Collections.reverse(arrayList3);
            ie0.a.d(obj3, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/widget/SnsCommentMediaLoadManager", "getCropThumbBitmap", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap((Bitmap) arrayList3.get(0), ((Integer) arrayList3.get(1)).intValue(), ((Integer) arrayList3.get(2)).intValue(), ((Integer) arrayList3.get(3)).intValue(), ((Integer) arrayList3.get(4)).intValue());
            ie0.a.e(obj3, bitmapCreateBitmap3, "com/tencent/mm/plugin/sns/ui/widget/SnsCommentMediaLoadManager", "getCropThumbBitmap", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            kotlin.jvm.internal.o.f(bitmapCreateBitmap3, "createBitmap(...)");
            SnsMethodCalculate.markEndTimeMs("getCropThumbBitmap", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
            return bitmapCreateBitmap3;
        }
        if (height <= width) {
            SnsMethodCalculate.markEndTimeMs("getCropThumbBitmap", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
            return bitmap;
        }
        int i19 = (int) ((width * 4.0d) / 3);
        if (height <= i19) {
            SnsMethodCalculate.markEndTimeMs("getCropThumbBitmap", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
            return bitmap;
        }
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList4.add(Integer.valueOf(i19));
        arrayList4.add(Integer.valueOf(width));
        arrayList4.add(Integer.valueOf((height - i19) / 2));
        arrayList4.add(0);
        arrayList4.add(bitmap);
        Object obj4 = new Object();
        Collections.reverse(arrayList4);
        ie0.a.d(obj4, arrayList4.toArray(), "com/tencent/mm/plugin/sns/ui/widget/SnsCommentMediaLoadManager", "getCropThumbBitmap", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap4 = Bitmap.createBitmap((Bitmap) arrayList4.get(0), ((Integer) arrayList4.get(1)).intValue(), ((Integer) arrayList4.get(2)).intValue(), ((Integer) arrayList4.get(3)).intValue(), ((Integer) arrayList4.get(4)).intValue());
        ie0.a.e(obj4, bitmapCreateBitmap4, "com/tencent/mm/plugin/sns/ui/widget/SnsCommentMediaLoadManager", "getCropThumbBitmap", "(Landroid/graphics/Bitmap;II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap4, "createBitmap(...)");
        SnsMethodCalculate.markEndTimeMs("getCropThumbBitmap", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        return bitmapCreateBitmap4;
    }

    public final Drawable h(Context context, int i16, Size size) {
        SnsMethodCalculate.markStartTimeMs("getDefaultThumbDrawable", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        Resources resources = context.getResources();
        int i17 = k1.f161314g;
        int width = size.getWidth();
        int height = size.getHeight();
        SnsMethodCalculate.markStartTimeMs("getThumbBitmap", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentDefaultThumbView$Companion");
        k1 k1Var = new k1(context, i16, width, height);
        k1Var.measure(width, height);
        k1Var.layout(0, 0, width, height);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        WeakHashMap weakHashMap = g4.o1.f235921a;
        if (!g4.a1.c(k1Var)) {
            throw new IllegalStateException("View needs to be laid out before calling drawToBitmap()");
        }
        int width2 = k1Var.getWidth();
        int height2 = k1Var.getHeight();
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(height2));
        arrayList.add(Integer.valueOf(width2));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "androidx/core/view/ViewKt", "drawToBitmap", "(Landroid/view/View;Landroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "androidx/core/view/ViewKt", "drawToBitmap", "(Landroid/view/View;Landroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.translate(-k1Var.getScrollX(), -k1Var.getScrollY());
        k1Var.draw(canvas);
        SnsMethodCalculate.markEndTimeMs("getThumbBitmap", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentDefaultThumbView$Companion");
        BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, bitmapCreateBitmap);
        bitmapDrawable.setBounds(0, 0, size.getWidth(), size.getHeight());
        SnsMethodCalculate.markEndTimeMs("getDefaultThumbDrawable", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        return bitmapDrawable;
    }

    public final Drawable i(Context context, Bitmap bitmap, float f16) {
        SnsMethodCalculate.markStartTimeMs("getRoundedBitmapDrawable", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        y3.i iVar = new y3.i(context.getResources(), bitmap);
        iVar.f428838d.setAntiAlias(true);
        iVar.c(f16);
        SnsMethodCalculate.markEndTimeMs("getRoundedBitmapDrawable", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        return iVar;
    }

    public final String j(mv5 mv5Var) {
        String str;
        SnsMethodCalculate.markStartTimeMs("getUniqueKey", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        kotlin.jvm.internal.o.g(mv5Var, "<this>");
        if (m(mv5Var)) {
            str = mv5Var.f405210m + '-' + mv5Var.f405209i + "-emoji-" + ((tv5) mv5Var.f405218u.getFirst()).f411099d;
        } else if (n(mv5Var)) {
            str = mv5Var.f405210m + '-' + mv5Var.f405209i + "-image-" + ((lv5) mv5Var.A.getFirst()).f404465t;
        } else {
            str = mv5Var.f405210m + '-' + mv5Var.f405209i + "-normal";
        }
        SnsMethodCalculate.markEndTimeMs("getUniqueKey", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        return str;
    }

    public final boolean l(mv5 mv5Var) {
        SnsMethodCalculate.markStartTimeMs("hasNormalContent", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        kotlin.jvm.internal.o.g(mv5Var, "<this>");
        String str = mv5Var.f405208h;
        boolean z16 = !(str == null || str.length() == 0);
        SnsMethodCalculate.markEndTimeMs("hasNormalContent", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m(wq4.mv5 r5) {
        /*
            r4 = this;
            java.lang.String r0 = "isEmoticonComment"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.o.g(r5, r2)
            int r2 = r5.f405222y
            r3 = 1
            if (r2 != r3) goto L20
            java.util.LinkedList r5 = r5.f405218u
            java.lang.String r2 = "SnsEmojiInfo"
            kotlin.jvm.internal.o.f(r5, r2)
            boolean r5 = r5.isEmpty()
            r5 = r5 ^ r3
            if (r5 == 0) goto L20
            goto L21
        L20:
            r3 = 0
        L21:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.widget.n2.m(wq4.mv5):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean n(wq4.mv5 r5) {
        /*
            r4 = this;
            java.lang.String r0 = "isImageComment"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.o.g(r5, r2)
            int r2 = r5.f405222y
            r3 = 2
            if (r2 != r3) goto L22
            java.util.LinkedList r5 = r5.A
            java.lang.String r2 = "SnsCommentImageInfo"
            kotlin.jvm.internal.o.f(r5, r2)
            boolean r5 = r5.isEmpty()
            r2 = 1
            r5 = r5 ^ r2
            if (r5 == 0) goto L22
            goto L23
        L22:
            r2 = 0
        L23:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.widget.n2.n(wq4.mv5):boolean");
    }

    public final void o(SpannableStringBuilder spannableStringBuilder, mv5 mv5Var, Drawable drawable, di5.p pVar) {
        SnsMethodCalculate.markStartTimeMs("setSpan", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        spannableStringBuilder.append(" ");
        o04.d dVar = new o04.d(drawable, 2);
        SnsMethodCalculate.markStartTimeMs("setCommentSpecialType", "com.tencent.mm.plugin.sns.ui.view.VerticalAlignAlphaImageSpan");
        dVar.f315874e = true;
        SnsMethodCalculate.markEndTimeMs("setCommentSpecialType", "com.tencent.mm.plugin.sns.ui.view.VerticalAlignAlphaImageSpan");
        spannableStringBuilder.setSpan(dVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        m2 m2Var = new m2(pVar);
        m2Var.setTag(mv5Var);
        m2Var.setNeedDealOverflowOffset(false);
        spannableStringBuilder.setSpan(m2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
        SnsMethodCalculate.markEndTimeMs("setSpan", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onImageFinish(String str, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        SnsMethodCalculate.markEndTimeMs("onImageFinish", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSetbg() {
        SnsMethodCalculate.markStartTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        SnsMethodCalculate.markEndTimeMs("onSetbg", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onSightFinish(String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        SnsMethodCalculate.markEndTimeMs("onSightFinish", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
    }

    @Override // com.tencent.mm.plugin.sns.model.h0
    public void onThumbFinish(String str) {
        SnsMethodCalculate.markStartTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        HashSet hashSet = (HashSet) kotlin.jvm.internal.m0.c(f161366e).remove(str);
        if (hashSet == null) {
            SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsCommentMediaLoadManager", "onThumbFinish id:" + str, null);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            h2 h2Var = (h2) it.next();
            SnsCommentUpdateEvent snsCommentUpdateEvent = new SnsCommentUpdateEvent();
            h2Var.getClass();
            SnsMethodCalculate.markStartTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadItem");
            SnsMethodCalculate.markEndTimeMs("getSnsId", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadItem");
            kv kvVar = snsCommentUpdateEvent.f52144g;
            kvVar.f213448a = h2Var.f161292a;
            n2 n2Var = f161365d;
            SnsMethodCalculate.markStartTimeMs("getComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadItem");
            SnsMethodCalculate.markEndTimeMs("getComment", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadItem");
            kvVar.f213449b = n2Var.j(h2Var.f161293b);
            snsCommentUpdateEvent.e();
        }
        SnsMethodCalculate.markEndTimeMs("onThumbFinish", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
    }

    public final q84 q(lv5 lv5Var) {
        SnsMethodCalculate.markStartTimeMs("toMedia", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        kotlin.jvm.internal.o.g(lv5Var, "<this>");
        q84 q84Var = new q84();
        String str = lv5Var.f404465t;
        if ((str == null || str.length() == 0) && !TextUtils.isEmpty(lv5Var.f404452d)) {
            String Url = lv5Var.f404452d;
            kotlin.jvm.internal.o.f(Url, "Url");
            if (!wk5.n0.y(Url, "http", false)) {
                q84Var.f408099d = "sns_cmt_local_" + lv5Var.f404452d;
                q84Var.f408102g = lv5Var.f404452d;
                SnsMethodCalculate.markEndTimeMs("toMedia", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
                return q84Var;
            }
        }
        String MediaId = lv5Var.f404465t;
        kotlin.jvm.internal.o.f(MediaId, "MediaId");
        if (wk5.n0.y(MediaId, "sns_cmt_local_", false)) {
            q84Var.f408099d = lv5Var.f404465t;
            q84Var.f408102g = lv5Var.f404452d;
            SnsMethodCalculate.markEndTimeMs("toMedia", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
            return q84Var;
        }
        q84Var.f408099d = lv5Var.f404465t;
        q84Var.f408124w = lv5Var.f404466u;
        s84 s84Var = new s84();
        s84Var.f409681d = lv5Var.f404454f;
        s84Var.f409682e = lv5Var.f404455g;
        s84Var.f409683f = lv5Var.f404457i;
        q84Var.f408109p = s84Var;
        q84Var.f408102g = lv5Var.f404452d;
        q84Var.G = lv5Var.f404453e;
        q84Var.I = lv5Var.f404461p;
        String EncIdx = lv5Var.f404462q;
        kotlin.jvm.internal.o.f(EncIdx, "EncIdx");
        q84Var.H = Integer.parseInt(EncIdx);
        q84Var.f408104i = lv5Var.f404459n;
        q84Var.f408098J = lv5Var.f404460o;
        q84Var.L = lv5Var.f404463r;
        String ThumbEncIdx = lv5Var.f404464s;
        kotlin.jvm.internal.o.f(ThumbEncIdx, "ThumbEncIdx");
        q84Var.K = Integer.parseInt(ThumbEncIdx);
        SnsMethodCalculate.markEndTimeMs("toMedia", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        return q84Var;
    }

    public final mv5 r(com.tencent.mm.plugin.sns.storage.q1 q1Var) {
        SnsMethodCalculate.markStartTimeMs("toSnsCommentInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        kotlin.jvm.internal.o.g(q1Var, "<this>");
        uu5 uu5Var = new uu5();
        uu5Var.parseFrom(q1Var.field_curActionBuf);
        mv5 mv5Var = new mv5();
        mv5Var.f405210m = uu5Var.f411975p;
        mv5Var.f405215r = uu5Var.f411978s;
        mv5Var.A = uu5Var.B;
        mv5Var.f405223z = uu5Var.A;
        mv5Var.f405218u = uu5Var.f411982w;
        mv5Var.f405219v = uu5Var.f411983x;
        mv5Var.f405222y = uu5Var.f411985z;
        mv5Var.f405211n = uu5Var.f411974o;
        mv5Var.f405214q = uu5Var.f411977r;
        mv5Var.f405209i = uu5Var.f411972m;
        mv5Var.f405217t = uu5Var.f411980u;
        mv5Var.f405208h = uu5Var.f411973n;
        SnsMethodCalculate.markEndTimeMs("toSnsCommentInfo", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentMediaLoadManager");
        return mv5Var;
    }
}

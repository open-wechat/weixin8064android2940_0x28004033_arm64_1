package r35;

import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f341866a = new n();

    /* JADX WARN: Removed duplicated region for block: B:19:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0092 -> B:26:0x0095). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(android.graphics.Canvas r10, android.view.View r11, kotlin.coroutines.Continuation r12) {
        /*
            r9 = this;
            boolean r0 = r12 instanceof r35.l
            if (r0 == 0) goto L13
            r0 = r12
            r35.l r0 = (r35.l) r0
            int r1 = r0.f341861m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f341861m = r1
            goto L18
        L13:
            r35.l r0 = new r35.l
            r0.<init>(r9, r12)
        L18:
            java.lang.Object r12 = r0.f341859h
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f341861m
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L44
            if (r2 != r4) goto L3c
            java.lang.Object r10 = r0.f341858g
            r35.h r10 = (r35.h) r10
            java.lang.Object r11 = r0.f341857f
            java.util.Iterator r11 = (java.util.Iterator) r11
            java.lang.Object r2 = r0.f341856e
            android.graphics.Canvas r2 = (android.graphics.Canvas) r2
            java.lang.Object r5 = r0.f341855d
            r35.n r5 = (r35.n) r5
            kotlin.ResultKt.throwOnFailure(r12)
            r8 = r12
            r12 = r10
            r10 = r2
            r2 = r8
            goto L95
        L3c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L44:
            kotlin.ResultKt.throwOnFailure(r12)
            float r12 = r11.getX()
            int r12 = (int) r12
            float r2 = r11.getY()
            int r2 = (int) r2
            java.util.List r12 = r9.b(r11, r12, r2)
            r11.draw(r10)
            boolean r11 = r12.isEmpty()
            r11 = r11 ^ r4
            if (r11 == 0) goto Laa
            java.util.ArrayList r12 = (java.util.ArrayList) r12
            java.util.Iterator r11 = r12.iterator()
            r5 = r9
        L66:
            boolean r12 = r11.hasNext()
            if (r12 == 0) goto Laa
            java.lang.Object r12 = r11.next()
            r35.h r12 = (r35.h) r12
            if (r12 == 0) goto L66
            android.view.SurfaceView r2 = r12.f341844a
            if (r2 == 0) goto L66
            r0.f341855d = r5
            r0.f341856e = r10
            r0.f341857f = r11
            r0.f341858g = r12
            r0.f341861m = r4
            r5.getClass()
            kotlinx.coroutines.o0 r6 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r6 = kotlinx.coroutines.internal.b0.f293133a
            r35.k r7 = new r35.k
            r7.<init>(r2, r3)
            java.lang.Object r2 = kotlinx.coroutines.l.g(r6, r7, r0)
            if (r2 != r1) goto L95
            return r1
        L95:
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            if (r2 == 0) goto L66
            boolean r6 = r2.isRecycled()
            if (r6 == 0) goto La0
            goto L66
        La0:
            int r6 = r12.f341845b
            float r6 = (float) r6
            int r12 = r12.f341846c
            float r12 = (float) r12
            r10.drawBitmap(r2, r6, r12, r3)
            goto L66
        Laa:
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: r35.n.a(android.graphics.Canvas, android.view.View, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final List b(View view, int i16, int i17) {
        ArrayList arrayList = new ArrayList();
        if (view instanceof SurfaceView) {
            arrayList.add(new h((SurfaceView) view, i16, i17));
        } else if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i18 = 0; i18 < childCount; i18++) {
                View childAt = viewGroup.getChildAt(i18);
                o.f(childAt, "getChildAt(...)");
                arrayList.addAll(b(childAt, (int) (viewGroup.getX() + i16), (int) (viewGroup.getY() + i17)));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(android.view.View r16, java.lang.Integer r17, java.lang.Integer r18, android.graphics.Bitmap.Config r19, kotlin.coroutines.Continuation r20) {
        /*
            r15 = this;
            r0 = r15
            r1 = r20
            boolean r2 = r1 instanceof r35.m
            if (r2 == 0) goto L16
            r2 = r1
            r35.m r2 = (r35.m) r2
            int r3 = r2.f341865g
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L16
            int r3 = r3 - r4
            r2.f341865g = r3
            goto L1b
        L16:
            r35.m r2 = new r35.m
            r2.<init>(r15, r1)
        L1b:
            java.lang.Object r1 = r2.f341863e
            uh5.a r3 = uh5.a.f373049d
            int r4 = r2.f341865g
            r5 = 1
            if (r4 == 0) goto L37
            if (r4 != r5) goto L2f
            java.lang.Object r2 = r2.f341862d
            android.graphics.Bitmap r2 = (android.graphics.Bitmap) r2
            kotlin.ResultKt.throwOnFailure(r1)
            goto Ld8
        L2f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L37:
            kotlin.ResultKt.throwOnFailure(r1)
            if (r17 == 0) goto L41
            int r1 = r17.intValue()
            goto L45
        L41:
            int r1 = r16.getWidth()
        L45:
            if (r18 == 0) goto L4c
            int r4 = r18.intValue()
            goto L50
        L4c:
            int r4 = r16.getHeight()
        L50:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r7 = r19
            r6.add(r7)
            java.lang.ThreadLocal r7 = je0.c.f279565a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r6.add(r4)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r6.add(r1)
            java.lang.Object r1 = new java.lang.Object
            r1.<init>()
            java.util.Collections.reverse(r6)
            java.lang.Object[] r8 = r6.toArray()
            java.lang.String r9 = "com/tencent/mm/ui/snapshot/SnapShotUtilKt"
            java.lang.String r10 = "getBitmapFromSurfaceView"
            java.lang.String r11 = "(Landroid/view/View;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/Bitmap$Config;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"
            java.lang.String r12 = "android/graphics/Bitmap_EXEC_"
            java.lang.String r13 = "createBitmap"
            java.lang.String r14 = "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;"
            r7 = r1
            ie0.a.d(r7, r8, r9, r10, r11, r12, r13, r14)
            r4 = 0
            java.lang.Object r4 = r6.get(r4)
            java.lang.Integer r4 = (java.lang.Integer) r4
            int r4 = r4.intValue()
            java.lang.Object r7 = r6.get(r5)
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            r8 = 2
            java.lang.Object r6 = r6.get(r8)
            android.graphics.Bitmap$Config r6 = (android.graphics.Bitmap.Config) r6
            android.graphics.Bitmap r4 = android.graphics.Bitmap.createBitmap(r4, r7, r6)
            java.lang.String r9 = "com/tencent/mm/ui/snapshot/SnapShotUtilKt"
            java.lang.String r10 = "getBitmapFromSurfaceView"
            java.lang.String r11 = "(Landroid/view/View;Ljava/lang/Integer;Ljava/lang/Integer;Landroid/graphics/Bitmap$Config;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"
            java.lang.String r12 = "android/graphics/Bitmap_EXEC_"
            java.lang.String r13 = "createBitmap"
            java.lang.String r14 = "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;"
            r7 = r1
            r8 = r4
            ie0.a.e(r7, r8, r9, r10, r11, r12, r13, r14)
            java.lang.String r1 = "createBitmap(...)"
            kotlin.jvm.internal.o.f(r4, r1)
            android.graphics.Canvas r1 = new android.graphics.Canvas
            r1.<init>(r4)
            android.graphics.drawable.Drawable r6 = r16.getBackground()
            if (r6 == 0) goto Lca
            r6.draw(r1)
        Lca:
            r2.f341862d = r4
            r2.f341865g = r5
            r5 = r16
            java.lang.Object r1 = r15.a(r1, r5, r2)
            if (r1 != r3) goto Ld7
            return r3
        Ld7:
            r2 = r4
        Ld8:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: r35.n.c(android.view.View, java.lang.Integer, java.lang.Integer, android.graphics.Bitmap$Config, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

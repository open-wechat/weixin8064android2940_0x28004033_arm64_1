package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.ui.widget.cropview.CropLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Stack;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.h24;
import wq4.lv0;
import wq4.o04;
import wq4.q04;
import wq4.rm6;
import wq4.tu0;
import wq4.uu0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderSelectCoverUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lcom/tencent/mm/ui/tools/w3;", "<init>", "()V", "plugin-finder-publish_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes13.dex */
public final class FinderSelectCoverUI extends MMFinderUI implements com.tencent.mm.ui.tools.w3 {
    public static int H1;
    public View A;
    public boolean A1;
    public View B;
    public qc B1;
    public SeekBar C;
    public boolean C1;
    public View D;
    public boolean D1;
    public View E;
    public boolean E1;
    public View F;
    public boolean F1;
    public ImageView G;
    public boolean G1;
    public View H;
    public View I;

    /* renamed from: J */
    public View f121021J;
    public View K;
    public TextView L;
    public TextView M;
    public View N;
    public View P;
    public l65.k R;
    public Canvas S;
    public Bitmap T;
    public Paint U;
    public boolean V;
    public int W;

    /* renamed from: p1 */
    public vj.q9 f121024p1;

    /* renamed from: q */
    public View f121025q;

    /* renamed from: q1 */
    public FrameLayout f121026q1;

    /* renamed from: r */
    public CropLayout f121027r;

    /* renamed from: r1 */
    public s65.f6 f121028r1;

    /* renamed from: s */
    public ImageView f121029s;

    /* renamed from: s1 */
    public com.tencent.mm.ui.tools.z3 f121030s1;

    /* renamed from: t */
    public View f121031t;

    /* renamed from: t1 */
    public int f121032t1;

    /* renamed from: u */
    public TextView f121033u;

    /* renamed from: u1 */
    public int f121034u1;

    /* renamed from: v */
    public WeImageView f121035v;

    /* renamed from: v1 */
    public int f121036v1;

    /* renamed from: w */
    public View f121037w;

    /* renamed from: w1 */
    public int f121038w1;

    /* renamed from: x */
    public View f121039x;

    /* renamed from: x1 */
    public xm2.l9 f121041x1;

    /* renamed from: y */
    public View f121042y;

    /* renamed from: y1 */
    public xm2.l9 f121044y1;

    /* renamed from: z */
    public View f121045z;

    /* renamed from: z1 */
    public qc f121046z1;
    public final LinkedList Q = new LinkedList();
    public final lv0 X = new lv0();
    public final uu0 Y = new uu0();
    public boolean Z = true;

    /* renamed from: p0 */
    public final oh5.g f121023p0 = oh5.h.a(ae.f121199d);

    /* renamed from: x0 */
    public final oh5.g f121040x0 = oh5.h.a(new be(this));

    /* renamed from: y0 */
    public final oh5.g f121043y0 = oh5.h.a(new ce(this));

    /* renamed from: l1 */
    public final oh5.g f121022l1 = oh5.h.a(new oe(this));

    public FinderSelectCoverUI() {
        qc qcVar = qc.f122007e;
        this.f121046z1 = qcVar;
        this.B1 = qcVar;
        this.F1 = true;
        this.G1 = true;
    }

    public static final void T6(FinderSelectCoverUI finderSelectCoverUI, float f16, int i16) {
        finderSelectCoverUI.getClass();
        boolean z16 = 1 == i16;
        Bitmap bitmapX6 = finderSelectCoverUI.X6();
        if (bitmapX6 != null) {
            int width = bitmapX6.getWidth();
            int height = bitmapX6.getHeight();
            oh5.l lVarA7 = finderSelectCoverUI.a7(height / width);
            int iIntValue = ((Number) lVarA7.f319907d).intValue();
            int iIntValue2 = ((Number) lVarA7.f319908e).intValue();
            CropLayout cropLayout = finderSelectCoverUI.f121027r;
            if (cropLayout == null) {
                kotlin.jvm.internal.o.o("cropLayout");
                throw null;
            }
            float f17 = cropLayout.getContentViewScale()[0];
            CropLayout cropLayout2 = finderSelectCoverUI.f121027r;
            if (cropLayout2 == null) {
                kotlin.jvm.internal.o.o("cropLayout");
                throw null;
            }
            finderSelectCoverUI.r7(width, height, iIntValue / f17, iIntValue2 / cropLayout2.getContentViewScale()[1], finderSelectCoverUI.Z6(bitmapX6), z16);
        }
        finderSelectCoverUI.q7(f16, i16);
        CropLayout cropLayout3 = finderSelectCoverUI.f121027r;
        if (cropLayout3 != null) {
            cropLayout3.post(new sc(finderSelectCoverUI));
        } else {
            kotlin.jvm.internal.o.o("cropLayout");
            throw null;
        }
    }

    public static final void U6(FinderSelectCoverUI finderSelectCoverUI, boolean z16, h24 h24Var, Bitmap bitmap) {
        rm6 rm6Var;
        rm6 rm6Var2;
        rm6 rm6Var3;
        rm6 rm6Var4;
        if (finderSelectCoverUI.S == null) {
            int iD7 = (int) finderSelectCoverUI.d7();
            int iB7 = (int) finderSelectCoverUI.b7();
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iB7));
            arrayList.add(Integer.valueOf(iD7));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI", "refreshThumb", "(ZLcom/tencent/mm/protocal/protobuf/LocalVideoCropInfo;Landroid/graphics/Bitmap;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI", "refreshThumb", "(ZLcom/tencent/mm/protocal/protobuf/LocalVideoCropInfo;Landroid/graphics/Bitmap;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
            finderSelectCoverUI.T = bitmapCreateBitmap;
            Bitmap bitmap2 = finderSelectCoverUI.T;
            if (bitmap2 == null) {
                kotlin.jvm.internal.o.o("thumbBitmap");
                throw null;
            }
            finderSelectCoverUI.S = new Canvas(bitmap2);
            Paint paint = new Paint(1);
            finderSelectCoverUI.U = paint;
            AppCompatActivity context = finderSelectCoverUI.getContext();
            Object obj2 = u3.j.f369215a;
            paint.setColor(u3.f.a(context, R.color.an));
            Paint paint2 = finderSelectCoverUI.U;
            if (paint2 == null) {
                kotlin.jvm.internal.o.o("thumbPaint");
                throw null;
            }
            paint2.setStyle(Paint.Style.STROKE);
            Paint paint3 = finderSelectCoverUI.U;
            if (paint3 == null) {
                kotlin.jvm.internal.o.o("thumbPaint");
                throw null;
            }
            paint3.setStrokeWidth(is4.a.b(finderSelectCoverUI.getContext(), 2));
        }
        Canvas canvas = finderSelectCoverUI.S;
        if (canvas != null) {
            canvas.drawColor(0, PorterDuff.Mode.CLEAR);
            if (!z16 || finderSelectCoverUI.V) {
                canvas.drawBitmap(bitmap, finderSelectCoverUI.W6(0, 0, bitmap.getWidth(), bitmap.getHeight(), (int) finderSelectCoverUI.d7(), (int) finderSelectCoverUI.b7()), new Rect(0, 0, (int) finderSelectCoverUI.d7(), (int) finderSelectCoverUI.b7()), (Paint) null);
            } else {
                canvas.drawBitmap(bitmap, finderSelectCoverUI.W6((h24Var == null || (rm6Var4 = (rm6) h24Var.getCustom(6)) == null) ? 0 : rm6Var4.getInteger(0), (h24Var == null || (rm6Var3 = (rm6) h24Var.getCustom(6)) == null) ? 0 : rm6Var3.getInteger(3), (h24Var == null || (rm6Var2 = (rm6) h24Var.getCustom(6)) == null) ? 0 : rm6Var2.getInteger(2), (h24Var == null || (rm6Var = (rm6) h24Var.getCustom(6)) == null) ? 0 : rm6Var.getInteger(1), (int) finderSelectCoverUI.d7(), (int) finderSelectCoverUI.b7()), new Rect(0, 0, (int) finderSelectCoverUI.d7(), (int) finderSelectCoverUI.b7()), (Paint) null);
            }
            float fB = is4.a.b(finderSelectCoverUI.getContext(), 2);
            RectF rectF = new RectF(0.0f, 0.0f, canvas.getWidth(), canvas.getHeight());
            float f16 = 2 * fB;
            Paint paint4 = finderSelectCoverUI.U;
            if (paint4 == null) {
                kotlin.jvm.internal.o.o("thumbPaint");
                throw null;
            }
            canvas.drawRoundRect(rectF, f16, f16, paint4);
        }
        finderSelectCoverUI.runOnUiThread(new ud(finderSelectCoverUI, FinderPreviewCoverUI.P.a(bitmap, finderSelectCoverUI.f121034u1, finderSelectCoverUI.f121036v1)));
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void V6(com.tencent.mm.plugin.finder.ui.FinderSelectCoverUI r11, android.graphics.Bitmap r12) {
        /*
            boolean r0 = r11.Z
            if (r0 == 0) goto L8f
            wq4.lv0 r0 = r11.X
            r1 = 2
            float r2 = r0.getFloat(r1)
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            r4 = 1
            r5 = 0
            if (r2 > 0) goto L1e
            r2 = 3
            float r2 = r0.getFloat(r2)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto L1c
            goto L1e
        L1c:
            r2 = r5
            goto L1f
        L1e:
            r2 = r4
        L1f:
            if (r2 == 0) goto L8f
            com.tencent.mm.ui.widget.cropview.CropLayout r2 = r11.f121027r
            r6 = 0
            java.lang.String r7 = "cropLayout"
            if (r2 == 0) goto L8b
            float[] r2 = r2.getContentViewScale()
            r2 = r2[r5]
            com.tencent.mm.ui.widget.cropview.CropLayout r8 = r11.f121027r
            if (r8 == 0) goto L87
            float[] r8 = r8.getContentViewScale()
            r8 = r8[r4]
            int r9 = r12.getWidth()
            float r9 = (float) r9
            float r9 = r9 * r2
            int r12 = r12.getHeight()
            float r12 = (float) r12
            float r12 = r12 * r8
            int r2 = r11.f121034u1
            int r8 = r11.f121036v1
            float r2 = (float) r2
            int r10 = (r9 > r2 ? 1 : (r9 == r2 ? 0 : -1))
            if (r10 <= 0) goto L57
            float r10 = r0.getFloat(r4)
            float r10 = r10 * r9
            float r9 = r9 - r2
            float r2 = (float) r1
            float r9 = r9 / r2
            float r10 = r10 - r9
            goto L58
        L57:
            r10 = r3
        L58:
            float r2 = (float) r8
            int r8 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r8 <= 0) goto L67
            float r0 = r0.getFloat(r5)
            float r0 = r0 * r12
            float r12 = r12 - r2
            float r1 = (float) r1
            float r12 = r12 / r1
            float r0 = r0 - r12
            goto L68
        L67:
            r0 = r3
        L68:
            int r12 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r12 != 0) goto L6e
            r12 = r4
            goto L6f
        L6e:
            r12 = r5
        L6f:
            if (r12 == 0) goto L79
            int r12 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r12 != 0) goto L76
            goto L77
        L76:
            r4 = r5
        L77:
            if (r4 != 0) goto L80
        L79:
            com.tencent.mm.ui.widget.cropview.CropLayout r12 = r11.f121027r
            if (r12 == 0) goto L83
            r12.K(r10, r0)
        L80:
            r11.Z = r5
            goto L8f
        L83:
            kotlin.jvm.internal.o.o(r7)
            throw r6
        L87:
            kotlin.jvm.internal.o.o(r7)
            throw r6
        L8b:
            kotlin.jvm.internal.o.o(r7)
            throw r6
        L8f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderSelectCoverUI.V6(com.tencent.mm.plugin.finder.ui.FinderSelectCoverUI, android.graphics.Bitmap):void");
    }

    public final Point A4() {
        return (Point) ((oh5.n) this.f121023p0).getValue();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 74;
    }

    public final Rect W6(int i16, int i17, int i18, int i19, int i26, int i27) {
        float f16;
        float f17;
        int iAbs = Math.abs(i18 - i16);
        int iAbs2 = Math.abs(i19 - i17);
        float f18 = 0.0f;
        if (iAbs * i27 > i26 * iAbs2) {
            f17 = i27 / iAbs2;
            f18 = ((iAbs * f17) - i26) * 0.5f;
            f16 = 0.0f;
        } else {
            float f19 = i26 / iAbs;
            f16 = ((iAbs2 * f19) - i27) * 0.5f;
            f17 = f19;
        }
        int i28 = (int) (f18 / f17);
        int i29 = (int) (f16 / f17);
        if (i28 < 0) {
            i28 = 0;
        }
        if (i29 < 0) {
            i29 = 0;
        }
        return new Rect(i16 + i28, i17 + i29, i18 - i28, i19 - i29);
    }

    public final Bitmap X6() {
        xm2.l9 l9VarY6 = Y6();
        if (l9VarY6 != null) {
            return l9VarY6.getBitmap();
        }
        return null;
    }

    public final xm2.l9 Y6() {
        return i7() ? this.f121044y1 : this.f121041x1;
    }

    public final Rect Z6(Bitmap bitmap) {
        int width;
        int width2 = bitmap.getWidth();
        int height = bitmap.getHeight();
        float f16 = height;
        float f17 = width2;
        float f18 = f16 / f17;
        oh5.l lVarA7 = a7(f18);
        int iIntValue = ((Number) lVarA7.f319907d).intValue();
        int iIntValue2 = ((Number) lVarA7.f319908e).intValue();
        CropLayout cropLayout = this.f121027r;
        if (cropLayout == null) {
            kotlin.jvm.internal.o.o("cropLayout");
            throw null;
        }
        float f19 = cropLayout.getContentViewScale()[0];
        CropLayout cropLayout2 = this.f121027r;
        if (cropLayout2 == null) {
            kotlin.jvm.internal.o.o("cropLayout");
            throw null;
        }
        float f26 = cropLayout2.getContentViewScale()[1];
        float f27 = iIntValue / f19;
        float f28 = iIntValue2 / f26;
        CropLayout cropLayout3 = this.f121027r;
        if (cropLayout3 == null) {
            kotlin.jvm.internal.o.o("cropLayout");
            throw null;
        }
        float f29 = (-cropLayout3.getContentViewTrans()[0]) / f19;
        CropLayout cropLayout4 = this.f121027r;
        if (cropLayout4 == null) {
            kotlin.jvm.internal.o.o("cropLayout");
            throw null;
        }
        float f36 = (-cropLayout4.getContentViewTrans()[1]) / f26;
        float f37 = 2;
        RectF rectF = new RectF((f17 - f27) / f37, (f16 - f28) / f37, (f17 + f27) / f37, (f16 + f28) / f37);
        if (rc.f122047a[this.f121046z1.ordinal()] == 2) {
            CropLayout cropLayout5 = this.f121027r;
            if (cropLayout5 == null) {
                kotlin.jvm.internal.o.o("cropLayout");
                throw null;
            }
            width = (cropLayout5.getWidth() - iIntValue) / 2;
        } else {
            if (f18 > 1.0f) {
                if (f18 < 1.3333334f) {
                    CropLayout cropLayout6 = this.f121027r;
                    if (cropLayout6 == null) {
                        kotlin.jvm.internal.o.o("cropLayout");
                        throw null;
                    }
                    width = (cropLayout6.getWidth() - iIntValue) / 2;
                }
                float f38 = f29 - rectF.left;
                Rect rect = new Rect((int) (rectF.left + f38), (int) (rectF.top + f36), (int) (rectF.right + f38), (int) (rectF.bottom + f36));
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSelectCoverUI", "scaleX:" + f19 + " scaleY:" + f26 + " translateX:" + f29 + " translateY:" + f36 + " mappedWidth:" + f27 + " mappedHeight:" + f28 + " originWidth:" + width2 + " originHeight:" + height, null);
                return rect;
            }
            width = (A4().x - iIntValue) / 2;
        }
        f29 += width / f19;
        float f382 = f29 - rectF.left;
        Rect rect2 = new Rect((int) (rectF.left + f382), (int) (rectF.top + f36), (int) (rectF.right + f382), (int) (rectF.bottom + f36));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSelectCoverUI", "scaleX:" + f19 + " scaleY:" + f26 + " translateX:" + f29 + " translateY:" + f36 + " mappedWidth:" + f27 + " mappedHeight:" + f28 + " originWidth:" + width2 + " originHeight:" + height, null);
        return rect2;
    }

    public final oh5.l a7(float f16) {
        int i16;
        int i17;
        if (rc.f122047a[this.f121046z1.ordinal()] == 2) {
            if (!(f16 == 1.0f) && f16 <= 1.0f) {
                i16 = this.f121034u1;
                i17 = this.f121036v1;
            } else {
                i16 = this.f121034u1;
                i17 = i16;
            }
        } else {
            if (f16 == 1.0f) {
                i16 = this.f121036v1;
            } else if (f16 < 1.0f) {
                i16 = this.W == 2 ? this.f121034u1 : this.f121036v1;
            } else {
                i16 = this.f121034u1;
                i17 = this.f121036v1;
            }
            i17 = i16;
        }
        return new oh5.l(Integer.valueOf(i16), Integer.valueOf(i17));
    }

    public final float b7() {
        return ((Number) ((oh5.n) this.f121040x0).getValue()).floatValue();
    }

    public final float c7() {
        return ((Number) ((oh5.n) this.f121043y0).getValue()).floatValue();
    }

    public final float d7() {
        return ((Number) ((oh5.n) this.f121022l1).getValue()).floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e7(android.graphics.Bitmap r27, android.graphics.Bitmap r28, int r29, int r30, long r31, wq4.uu0 r33, java.lang.Boolean r34) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1094
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderSelectCoverUI.e7(android.graphics.Bitmap, android.graphics.Bitmap, int, int, long, wq4.uu0, java.lang.Boolean):void");
    }

    public final void f7() {
        CropLayout cropLayout = this.f121027r;
        if (cropLayout != null) {
            cropLayout.getViewTreeObserver().addOnGlobalLayoutListener(new bd(this));
        } else {
            kotlin.jvm.internal.o.o("cropLayout");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        if (!this.C1) {
            Intent intent = new Intent();
            intent.putExtra("key_is_set_cover", false);
            intent.putExtra("RESULT_COVER_WORD_INFO_WRAP", this.Y.toByteArray());
            setResult(0, intent);
        }
        super.finish();
    }

    public final void g7(int i16, int i17) {
        float f16 = i17 / i16;
        if (rc.f122047a[this.f121046z1.ordinal()] == 2 || f16 >= 1.0f) {
            this.W = 1;
        }
        View view = this.f121031t;
        if (view == null) {
            kotlin.jvm.internal.o.o("cropWayLayout");
            throw null;
        }
        view.setOnClickListener(new ed(this, f16));
        View view2 = this.f121039x;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("addTitleLayout");
            throw null;
        }
        view2.setOnClickListener(new gd(this));
        CropLayout cropLayout = this.f121027r;
        if (cropLayout == null) {
            kotlin.jvm.internal.o.o("cropLayout");
            throw null;
        }
        cropLayout.D();
        CropLayout cropLayout2 = this.f121027r;
        if (cropLayout2 == null) {
            kotlin.jvm.internal.o.o("cropLayout");
            throw null;
        }
        cropLayout2.setEnableTouch(true);
        CropLayout cropLayout3 = this.f121027r;
        if (cropLayout3 == null) {
            kotlin.jvm.internal.o.o("cropLayout");
            throw null;
        }
        cropLayout3.setEnableScale(false);
        CropLayout cropLayout4 = this.f121027r;
        if (cropLayout4 == null) {
            kotlin.jvm.internal.o.o("cropLayout");
            throw null;
        }
        cropLayout4.setEnableOverScroll(false);
        q7(f16, this.W);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b8o;
    }

    public final void h7() {
        o04 o04Var = new o04();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("media_list_");
        if (byteArrayExtra == null) {
            o04Var = null;
        } else {
            try {
                o04Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        if (o04Var == null) {
            o04Var = new o04();
        }
        this.Q.addAll(o04Var.getList(0));
        int intExtra = getIntent().getIntExtra("cover_style", 2);
        this.W = intExtra;
        if (intExtra == 0) {
            this.W = 2;
        }
        byte[] byteArrayExtra2 = getIntent().getByteArrayExtra("cover_crop_model");
        if (byteArrayExtra2 != null) {
            this.X.parseFrom(byteArrayExtra2);
        }
        byte[] byteArrayExtra3 = getIntent().getByteArrayExtra("cover_word_info_wrap");
        if (byteArrayExtra3 != null) {
            this.Y.parseFrom(byteArrayExtra3);
        }
        this.V = getIntent().getBooleanExtra("isLongVideoPost", false);
        this.f121038w1 = getIntent().getIntExtra("key_cover_select_source", 0);
        Serializable serializableExtra = getIntent().getSerializableExtra("key_cover_scene");
        qc qcVar = serializableExtra instanceof qc ? (qc) serializableExtra : null;
        if (qcVar == null) {
            qcVar = qc.f122007e;
        }
        this.f121046z1 = qcVar;
        Serializable serializableExtra2 = getIntent().getSerializableExtra("key_last_cover_scene");
        qc qcVar2 = serializableExtra2 instanceof qc ? (qc) serializableExtra2 : null;
        if (qcVar2 == null) {
            qcVar2 = qc.f122007e;
        }
        this.B1 = qcVar2;
        if (rc.f122047a[this.f121046z1.ordinal()] != 2) {
            int dimensionPixelSize = A4().x - getContext().getResources().getDimensionPixelSize(R.dimen.bo);
            this.f121034u1 = dimensionPixelSize;
            this.f121036v1 = (dimensionPixelSize * 4) / 3;
        } else {
            this.A1 = getIntent().getBooleanExtra("key_cover_can_use_profile_cover", false);
            int dimensionPixelSize2 = A4().x - getContext().getResources().getDimensionPixelSize(R.dimen.d8);
            this.f121034u1 = dimensionPixelSize2;
            this.f121036v1 = (dimensionPixelSize2 * 3) / 4;
        }
    }

    public final boolean i7() {
        return this.f121038w1 == 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        View viewFindViewById = findViewById(R.id.eb6);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f121025q = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.ebm);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f121027r = (CropLayout) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.ebk);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f121029s = (ImageView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.ebq);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f121031t = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.ebr);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f121033u = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.ebp);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f121035v = (WeImageView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.ebo);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f121045z = viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.ebl);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.A = viewFindViewById8;
        View viewFindViewById9 = findViewById(R.id.g1z);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.B = viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.miz);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.C = (SeekBar) viewFindViewById10;
        View viewFindViewById11 = findViewById(R.id.miy);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.D = viewFindViewById11;
        viewFindViewById11.setEnabled(false);
        View view = this.D;
        if (view == null) {
            kotlin.jvm.internal.o.o("selectBtn");
            throw null;
        }
        view.setOnClickListener(new jd(this));
        View viewFindViewById12 = findViewById(R.id.s54);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.E = viewFindViewById12;
        View viewFindViewById13 = findViewById(R.id.tu6);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.F = viewFindViewById13;
        findViewById(R.id.miv).setOnClickListener(new kd(this));
        View viewFindViewById14 = findViewById(R.id.ebi);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.f121039x = viewFindViewById14;
        View viewFindViewById15 = findViewById(R.id.mix);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.f121042y = viewFindViewById15;
        View viewFindViewById16 = findViewById(R.id.ebn);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        this.f121037w = viewFindViewById16;
        View viewFindViewById17 = findViewById(R.id.o70);
        kotlin.jvm.internal.o.f(viewFindViewById17, "findViewById(...)");
        this.G = (ImageView) viewFindViewById17;
        View viewFindViewById18 = findViewById(R.id.s8i);
        kotlin.jvm.internal.o.f(viewFindViewById18, "findViewById(...)");
        this.H = viewFindViewById18;
        View viewFindViewById19 = findViewById(R.id.s8k);
        kotlin.jvm.internal.o.f(viewFindViewById19, "findViewById(...)");
        this.I = viewFindViewById19;
        View viewFindViewById20 = findViewById(R.id.s4y);
        kotlin.jvm.internal.o.f(viewFindViewById20, "findViewById(...)");
        this.f121021J = viewFindViewById20;
        View viewFindViewById21 = findViewById(R.id.ros);
        kotlin.jvm.internal.o.f(viewFindViewById21, "findViewById(...)");
        this.K = viewFindViewById21;
        viewFindViewById21.setEnabled(false);
        View view2 = this.K;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("previewBtn");
            throw null;
        }
        view2.setOnClickListener(new ld(this));
        View viewFindViewById22 = findViewById(R.id.t4m);
        kotlin.jvm.internal.o.f(viewFindViewById22, "findViewById(...)");
        this.L = (TextView) viewFindViewById22;
        View viewFindViewById23 = findViewById(R.id.t4l);
        kotlin.jvm.internal.o.f(viewFindViewById23, "findViewById(...)");
        this.M = (TextView) viewFindViewById23;
        View viewFindViewById24 = findViewById(R.id.tga);
        kotlin.jvm.internal.o.f(viewFindViewById24, "findViewById(...)");
        this.N = viewFindViewById24;
        View viewFindViewById25 = findViewById(R.id.tgb);
        kotlin.jvm.internal.o.f(viewFindViewById25, "findViewById(...)");
        this.P = viewFindViewById25;
        int iOrdinal = this.f121046z1.ordinal();
        if (iOrdinal == 2) {
            TextView textView = this.L;
            if (textView == null) {
                kotlin.jvm.internal.o.o("titleView");
                throw null;
            }
            textView.setVisibility(0);
            TextView textView2 = this.M;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("descView");
                throw null;
            }
            textView2.setVisibility(0);
            TextView textView3 = this.L;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("titleView");
                throw null;
            }
            textView3.setText(getContext().getResources().getString(R.string.nqp));
            TextView textView4 = this.M;
            if (textView4 == null) {
                kotlin.jvm.internal.o.o("descView");
                throw null;
            }
            textView4.setText(getContext().getResources().getString(R.string.nql));
        } else if (iOrdinal != 3) {
            TextView textView5 = this.L;
            if (textView5 == null) {
                kotlin.jvm.internal.o.o("titleView");
                throw null;
            }
            textView5.setVisibility(8);
            TextView textView6 = this.M;
            if (textView6 == null) {
                kotlin.jvm.internal.o.o("descView");
                throw null;
            }
            textView6.setVisibility(8);
            View view3 = this.K;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("previewBtn");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            TextView textView7 = this.L;
            if (textView7 == null) {
                kotlin.jvm.internal.o.o("titleView");
                throw null;
            }
            textView7.setVisibility(0);
            TextView textView8 = this.M;
            if (textView8 == null) {
                kotlin.jvm.internal.o.o("descView");
                throw null;
            }
            textView8.setVisibility(0);
            TextView textView9 = this.L;
            if (textView9 == null) {
                kotlin.jvm.internal.o.o("titleView");
                throw null;
            }
            textView9.setText(getContext().getResources().getString(R.string.nqq));
            TextView textView10 = this.M;
            if (textView10 == null) {
                kotlin.jvm.internal.o.o("descView");
                throw null;
            }
            textView10.setText(getContext().getResources().getString(R.string.nqn));
            int dimension = (int) getContext().getResources().getDimension(R.dimen.co);
            View view4 = this.N;
            if (view4 == null) {
                kotlin.jvm.internal.o.o("leftMask");
                throw null;
            }
            view4.getLayoutParams().width = dimension;
            View view5 = this.P;
            if (view5 == null) {
                kotlin.jvm.internal.o.o("rightMask");
                throw null;
            }
            view5.getLayoutParams().width = dimension;
            View view6 = this.B;
            if (view6 == null) {
                kotlin.jvm.internal.o.o("centerHoleView");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = view6.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            ((RelativeLayout.LayoutParams) layoutParams).setMarginStart(dimension);
            View view7 = this.B;
            if (view7 == null) {
                kotlin.jvm.internal.o.o("centerHoleView");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams2 = view7.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            ((RelativeLayout.LayoutParams) layoutParams2).setMarginEnd(dimension);
        }
        ImageView imageView = this.f121029s;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("cropBlurView");
            throw null;
        }
        imageView.getLayoutParams().width = this.f121034u1;
        ImageView imageView2 = this.f121029s;
        if (imageView2 == null) {
            kotlin.jvm.internal.o.o("cropBlurView");
            throw null;
        }
        imageView2.getLayoutParams().height = this.f121036v1;
    }

    public final void j7(boolean z16) {
        ((w00.e) bv4.n0.c(w00.e.class)).getClass();
        rj2.t tVar = rj2.t.f346601a;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        tVar.b(context, null, 1, 1, Boolean.TRUE, Integer.valueOf(z16 ? 1002 : 1001), 41);
    }

    public final void k7(boolean z16) throws IOException {
        gk.z zVar;
        qq4.q presenter;
        ul.g gVar;
        qq4.q presenter2;
        Bitmap bitmapX6 = X6();
        if (bitmapX6 == null) {
            finish();
            return;
        }
        int width = bitmapX6.getWidth();
        int height = bitmapX6.getHeight();
        oh5.l lVarA7 = a7(height / width);
        int iIntValue = ((Number) lVarA7.f319907d).intValue();
        int iIntValue2 = ((Number) lVarA7.f319908e).intValue();
        CropLayout cropLayout = this.f121027r;
        LinkedList linkedList = null;
        if (cropLayout == null) {
            kotlin.jvm.internal.o.o("cropLayout");
            throw null;
        }
        int i16 = 0;
        float f16 = cropLayout.getContentViewScale()[0];
        CropLayout cropLayout2 = this.f121027r;
        if (cropLayout2 == null) {
            kotlin.jvm.internal.o.o("cropLayout");
            throw null;
        }
        float f17 = iIntValue;
        float f18 = f17 / f16;
        float f19 = iIntValue2;
        float f26 = f19 / cropLayout2.getContentViewScale()[1];
        Rect rectZ6 = Z6(bitmapX6);
        boolean z17 = 1 == this.W;
        if (!z16) {
            r7(width, height, f18, f26, rectZ6, z17);
        }
        int i17 = a20.f118939a.f1().f66766t;
        int i18 = (int) ((f19 / f17) * i17);
        xm2.l9 l9VarY6 = Y6();
        long currentPositionMs = l9VarY6 != null ? l9VarY6.getCurrentPositionMs() : 0L;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSelectCoverUI", "save cover, size: " + i17 + ", " + i18 + " currentPosMs:" + currentPositionMs, null);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        arrayList.add(Integer.valueOf(i17));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI", "onSave", "(Z)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI", "onSave", "(Z)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawBitmap(bitmapX6, new Rect(rectZ6.left, rectZ6.top, rectZ6.right, rectZ6.bottom), new Rect(0, 0, i17, i18), (Paint) null);
        s65.f6 f6Var = this.f121028r1;
        gk.z zVar2 = (f6Var == null || (presenter2 = f6Var.getPresenter()) == null) ? null : (gk.z) ((qq4.n) presenter2).d(vj.k6.TEXT);
        if (zVar2 != null && (gVar = (ul.g) zVar2.d()) != null) {
            linkedList = new LinkedList();
            Iterator it = gVar.f373956d.iterator();
            while (it.hasNext()) {
                gf0.f fVar = (gf0.f) it.next();
                if (fVar instanceof gf0.p) {
                    linkedList.add((gf0.p) fVar);
                }
            }
            gVar.f373956d.size();
            linkedList.size();
        }
        if (linkedList == null || linkedList.isEmpty()) {
            e7(bitmapX6, bitmapCreateBitmap, i17, i18, currentPositionMs, null, Boolean.valueOf(z16));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSelectCoverUI", "gen title size %d", Integer.valueOf(linkedList.size()));
        s65.f6 f6Var2 = this.f121028r1;
        if (f6Var2 != null && (presenter = f6Var2.getPresenter()) != null) {
            ((qq4.n) presenter).w(i17, i18);
        }
        if (!z16) {
            LinkedList linkedList2 = new LinkedList();
            uu0 uu0Var = this.Y;
            uu0Var.set(0, linkedList2);
            uu0Var.set(1, new LinkedList());
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                gf0.p pVar = (gf0.p) it5.next();
                uu0Var.getList(i16).add(pVar.E.toString());
                tu0 tu0Var = new tu0();
                if (zVar2 == null || zVar2.f247723c.width() == 0 || zVar2.f247723c.height() == 0) {
                    zVar = zVar2;
                    tu0Var.set(0, Float.valueOf(0.5f));
                    tu0Var.set(1, Float.valueOf(0.5f));
                } else {
                    tu0Var.set(0, Float.valueOf(pVar.f237920m.x / zVar2.f247723c.width()));
                    tu0Var.set(1, Float.valueOf(pVar.f237920m.y / zVar2.f247723c.height()));
                    zVar = zVar2;
                }
                tu0Var.set(2, Integer.valueOf(pVar.C ? 3 : pVar.B != 0 ? 2 : 1));
                String str = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(pVar.A & 16777215)}, 1));
                kotlin.jvm.internal.o.f(str, "format(...)");
                tu0Var.set(3, str);
                String str2 = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(pVar.B & 16777215)}, 1));
                kotlin.jvm.internal.o.f(str2, "format(...)");
                tu0Var.set(4, str2);
                tu0Var.set(5, Float.valueOf(pVar.f237922o));
                tu0Var.set(6, Integer.valueOf(pVar.f237921n));
                tu0Var.set(7, pVar.E.toString());
                uu0Var.getList(1).add(tu0Var);
                zVar2 = zVar;
                it5 = it5;
                i16 = 0;
            }
            ph5.g0.t(linkedList, wc.f122217d);
            Iterator it6 = linkedList.iterator();
            while (it6.hasNext()) {
                uu0Var.getList(0).add(((gf0.p) it6.next()).E.toString());
            }
        }
        vj.q9 q9Var = this.f121024p1;
        if (q9Var != null) {
            q9Var.g(new qd(this, bitmapX6, bitmapCreateBitmap, i17, i18, currentPositionMs, z16, canvas), true);
        }
    }

    public final void l7(int i16, boolean z16) {
        l65.k kVar;
        CropLayout cropLayout = this.f121027r;
        if (cropLayout == null) {
            kotlin.jvm.internal.o.o("cropLayout");
            throw null;
        }
        xm2.l9 l9VarY6 = Y6();
        cropLayout.removeView(l9VarY6 != null ? l9VarY6.getView() : null);
        this.W = 2;
        this.f121038w1 = i16;
        CropLayout cropLayout2 = this.f121027r;
        if (cropLayout2 == null) {
            kotlin.jvm.internal.o.o("cropLayout");
            throw null;
        }
        cropLayout2.post(new sd(this));
        Float fValueOf = Float.valueOf(0.0f);
        lv0 lv0Var = this.X;
        lv0Var.set(1, fValueOf);
        lv0Var.set(0, Float.valueOf(0.0f));
        lv0Var.set(2, Float.valueOf(0.0f));
        lv0Var.set(3, Float.valueOf(0.0f));
        this.S = null;
        this.F1 = true;
        q04 q04Var = (q04) this.Q.getFirst();
        if (!j42.e0.b(q04Var) && !i7() && (kVar = this.R) != null) {
            xm2.l9 l9VarY62 = Y6();
            kVar.a(ph5.b0.c(Long.valueOf(l9VarY62 != null ? l9VarY62.getCurrentPositionMs() : 0L)), new td(this, q04Var));
        }
        if (z16) {
            h7();
        }
        m7();
    }

    /* JADX WARN: Removed duplicated region for block: B:259:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x062d  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0867  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m7() {
        /*
            Method dump skipped, instructions count: 2156
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderSelectCoverUI.m7():void");
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        s65.f6 f6Var = this.f121028r1;
        if (f6Var != null) {
            f6Var.f352472t.postDelayed(new s65.e6(f6Var, i16), 160L);
        }
    }

    public final void n7(boolean z16) {
        l7(0, z16);
        q04 q04Var = (q04) this.Q.getFirst();
        if (j42.e0.b(q04Var)) {
            return;
        }
        ((rd5.t0) rd5.t0.f344539d).g(new zd(this, q04Var));
    }

    public final void o7(int i16, Rect rect, Stack stack) {
        if (stack == null) {
            return;
        }
        Iterator it = stack.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            gf0.f fVar = (gf0.f) it.next();
            fVar.f237920m.y -= i16;
            Rect rect2 = new Rect();
            fVar.t(rect2, false);
            int i17 = rect2.top;
            int i18 = rect2.bottom;
            float f16 = i17;
            if (f16 < 0.0f) {
                fVar.f237920m.y -= f16;
            } else if (i18 > rect.height()) {
                fVar.f237920m.y -= i18 - rect.height();
            }
            fVar.y(false);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        ArrayList parcelableArrayListExtra;
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1001 || i16 == 1002) {
            GalleryItem$MediaItem galleryItem$MediaItem = (intent == null || (parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_select_mix_media_list")) == null) ? null : (GalleryItem$MediaItem) ph5.n0.X(parcelableArrayListExtra);
            if (galleryItem$MediaItem == null && i16 == 1002) {
                n7(true);
                return;
            }
            Integer numValueOf = galleryItem$MediaItem != null ? Integer.valueOf(galleryItem$MediaItem.getType()) : null;
            if (numValueOf != null && numValueOf.intValue() == 1) {
                getIntent().putExtra("key_full_cover_path", galleryItem$MediaItem.f130043d);
                l7(1, false);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        setTheme(R.style.m2);
        requestWindowFeature(1);
        super.onCreate(bundle);
        getWindow().setStatusBarColor(-16777216);
        updataStatusBarIcon(true);
        setBackBtn(new nd(this));
        h7();
        initView();
        m7();
        View viewFindViewById = findViewById(R.id.miw);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f121026q1 = (FrameLayout) viewFindViewById;
        f7();
        com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3(this);
        this.f121030s1 = z3Var;
        z3Var.f197543b = this;
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        View view = this.f121039x;
        if (view == null) {
            kotlin.jvm.internal.o.o("addTitleLayout");
            throw null;
        }
        ((kq1.a) vVar).pe(view, "cover_add_title_button");
        lq1.v vVar2 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view2 = this.f121039x;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("addTitleLayout");
            throw null;
        }
        ((kq1.a) vVar2).ae(view2, 40, 25496);
        lq1.v vVar3 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view3 = this.f121039x;
        if (view3 == null) {
            kotlin.jvm.internal.o.o("addTitleLayout");
            throw null;
        }
        oh5.l[] lVarArr = new oh5.l[4];
        fz fzVar = jz.f126821y1;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVarF = fzVar.f(context);
        lVarArr[0] = new oh5.l("behaviour_session_id", jzVarF != null ? jzVarF.f126833p : null);
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        jz jzVarF2 = fzVar.f(context2);
        lVarArr[1] = new oh5.l("finder_context_id", jzVarF2 != null ? jzVarF2.f126832o : null);
        AppCompatActivity context3 = getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        jz jzVarF3 = fzVar.f(context3);
        lVarArr[2] = new oh5.l("finder_tab_context_id", jzVarF3 != null ? jzVarF3.f126836q : null);
        AppCompatActivity context4 = getContext();
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        jz jzVarF4 = fzVar.f(context4);
        lVarArr[3] = new oh5.l("comment_scene", jzVarF4 != null ? Integer.valueOf(jzVarF4.f126830m) : null);
        ((kq1.a) vVar3).Xd(view3, ph5.c1.j(lVarArr));
        lq1.v vVar4 = (lq1.v) bv4.n0.c(lq1.v.class);
        View view4 = this.f121039x;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("addTitleLayout");
            throw null;
        }
        ((kq1.a) vVar4).da(view4, new dd(this));
        if (this.A1 && this.f121046z1 == qc.f122009g) {
            CropLayout cropLayout = this.f121027r;
            if (cropLayout != null) {
                cropLayout.getViewTreeObserver().addOnGlobalLayoutListener(new cd(this));
            } else {
                kotlin.jvm.internal.o.o("cropLayout");
                throw null;
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        xm2.l9 l9Var = this.f121041x1;
        if (l9Var != null) {
            l9Var.destroy();
        }
        l65.k kVar = this.R;
        if (kVar != null) {
            kVar.destroy();
        }
        p7();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() throws JSONException {
        super.onPause();
        View view = this.f121039x;
        if (view != null) {
            view.post(new od(this));
        } else {
            kotlin.jvm.internal.o.o("addTitleLayout");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        View view = this.f121039x;
        if (view != null) {
            view.post(new pd(this));
        } else {
            kotlin.jvm.internal.o.o("addTitleLayout");
            throw null;
        }
    }

    public final void p7() {
        qq4.q presenter;
        qq4.q presenter2;
        v65.k kVar;
        vj.n9 n9Var;
        Rect rect;
        vj.q9 q9Var = this.f121024p1;
        H1 = (q9Var == null || (n9Var = q9Var.f383283a) == null || (rect = n9Var.f383237f) == null) ? 0 : rect.top;
        s65.f6 f6Var = this.f121028r1;
        if (f6Var != null && (kVar = (v65.k) f6Var.getBaseBoardView()) != null) {
            kVar.i();
        }
        s65.f6 f6Var2 = this.f121028r1;
        gk.z zVar = (f6Var2 == null || (presenter2 = f6Var2.getPresenter()) == null) ? null : (gk.z) ((qq4.n) presenter2).d(vj.k6.TEXT);
        if (zVar == null) {
            return;
        }
        ul.g gVar = (ul.g) zVar.d();
        if (gVar != null) {
            gVar.T(true);
        }
        ul.g gVar2 = (ul.g) zVar.d();
        if (gVar2 != null) {
            gVar2.T(false);
        }
        zVar.y();
        s65.f6 f6Var3 = this.f121028r1;
        if (f6Var3 == null || (presenter = f6Var3.getPresenter()) == null) {
            return;
        }
        ((qq4.n) presenter).f339151w = false;
    }

    public final void q7(float f16, int i16) {
        int i17;
        int i18 = this.f121034u1;
        int i19 = this.f121036v1;
        int dimension = A4().y - ((int) getContext().getResources().getDimension(R.dimen.cc));
        View view = this.f121025q;
        if (view == null) {
            kotlin.jvm.internal.o.o("contentLayout");
            throw null;
        }
        view.post(new pe(this));
        View view2 = this.B;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("centerHoleView");
            throw null;
        }
        view2.getLayoutParams().height = this.f121036v1;
        CropLayout cropLayout = this.f121027r;
        if (cropLayout == null) {
            kotlin.jvm.internal.o.o("cropLayout");
            throw null;
        }
        cropLayout.getVisibilityRect().setEmpty();
        if (rc.f122047a[this.f121046z1.ordinal()] == 2) {
            ImageView imageView = this.f121029s;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("cropBlurView");
                throw null;
            }
            imageView.setVisibility(8);
            View view3 = this.f121031t;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("cropWayLayout");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI", "updateCropLayout", "(FI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI", "updateCropLayout", "(FI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (f16 > 1.0f) {
                WeImageView weImageView = this.f121035v;
                if (weImageView == null) {
                    kotlin.jvm.internal.o.o("cropWayIv");
                    throw null;
                }
                weImageView.setImageResource(R.raw.finder_icons_filled_min_window);
                int iMin = Math.min((int) (i18 * f16), dimension);
                int i26 = (iMin - i19) / 2;
                Rect rect = new Rect(0, i26, i18, i19 + i26);
                CropLayout cropLayout2 = this.f121027r;
                if (cropLayout2 == null) {
                    kotlin.jvm.internal.o.o("cropLayout");
                    throw null;
                }
                cropLayout2.getVisibilityRect().set(rect);
                CropLayout cropLayout3 = this.f121027r;
                if (cropLayout3 == null) {
                    kotlin.jvm.internal.o.o("cropLayout");
                    throw null;
                }
                cropLayout3.getLayoutParams().width = i18;
                CropLayout cropLayout4 = this.f121027r;
                if (cropLayout4 == null) {
                    kotlin.jvm.internal.o.o("cropLayout");
                    throw null;
                }
                cropLayout4.getLayoutParams().height = iMin;
            } else if (f16 <= 0.75f) {
                int iMin2 = Math.min((int) (i19 / f16), A4().x);
                int i27 = (iMin2 - i18) / 2;
                Rect rect2 = new Rect(i27, 0, i18 + i27, i19);
                CropLayout cropLayout5 = this.f121027r;
                if (cropLayout5 == null) {
                    kotlin.jvm.internal.o.o("cropLayout");
                    throw null;
                }
                cropLayout5.getVisibilityRect().set(rect2);
                CropLayout cropLayout6 = this.f121027r;
                if (cropLayout6 == null) {
                    kotlin.jvm.internal.o.o("cropLayout");
                    throw null;
                }
                cropLayout6.getLayoutParams().width = iMin2;
                CropLayout cropLayout7 = this.f121027r;
                if (cropLayout7 == null) {
                    kotlin.jvm.internal.o.o("cropLayout");
                    throw null;
                }
                cropLayout7.getLayoutParams().height = i19;
                if (f16 == 0.75f) {
                    CropLayout cropLayout8 = this.f121027r;
                    if (cropLayout8 == null) {
                        kotlin.jvm.internal.o.o("cropLayout");
                        throw null;
                    }
                    cropLayout8.setEnableTouch(false);
                }
            } else {
                int i28 = (int) (i18 * f16);
                int i29 = (i28 - i19) / 2;
                Rect rect3 = new Rect(0, i29, i18, i19 + i29);
                CropLayout cropLayout9 = this.f121027r;
                if (cropLayout9 == null) {
                    kotlin.jvm.internal.o.o("cropLayout");
                    throw null;
                }
                cropLayout9.getVisibilityRect().set(rect3);
                CropLayout cropLayout10 = this.f121027r;
                if (cropLayout10 == null) {
                    kotlin.jvm.internal.o.o("cropLayout");
                    throw null;
                }
                cropLayout10.getLayoutParams().width = i18;
                CropLayout cropLayout11 = this.f121027r;
                if (cropLayout11 == null) {
                    kotlin.jvm.internal.o.o("cropLayout");
                    throw null;
                }
                cropLayout11.getLayoutParams().height = i28;
            }
        } else {
            if (f16 <= 1.0f) {
                int i36 = A4().x;
                int i37 = (int) (A4().x * f16);
                float f17 = i36;
                float f18 = (i37 * 1.0f) / f17;
                oh5.l lVar = f18 > 1.3333334f ? new oh5.l(Integer.valueOf(i36), Integer.valueOf((int) (f17 * 1.3333334f))) : f18 < 1.0f ? new oh5.l(Integer.valueOf(i36), Integer.valueOf(i36)) : new oh5.l(Integer.valueOf(i36), Integer.valueOf(i37));
                int iIntValue = (((Number) lVar.f319908e).intValue() * i18) / ((Number) lVar.f319907d).intValue();
                CropLayout cropLayout12 = this.f121027r;
                if (cropLayout12 == null) {
                    kotlin.jvm.internal.o.o("cropLayout");
                    throw null;
                }
                cropLayout12.getLayoutParams().width = A4().x;
                if (iIntValue < i19) {
                    if (i16 == 1) {
                        ImageView imageView2 = this.f121029s;
                        if (imageView2 == null) {
                            kotlin.jvm.internal.o.o("cropBlurView");
                            throw null;
                        }
                        imageView2.setVisibility(8);
                        TextView textView = this.f121033u;
                        if (textView == null) {
                            kotlin.jvm.internal.o.o("cropWayTv");
                            throw null;
                        }
                        textView.setText(getContext().getResources().getString(R.string.cqz));
                        WeImageView weImageView2 = this.f121035v;
                        if (weImageView2 == null) {
                            kotlin.jvm.internal.o.o("cropWayIv");
                            throw null;
                        }
                        weImageView2.setImageResource(R.raw.finder_icons_filled_min_window);
                        int i38 = (A4().x - i19) / 2;
                        Rect rect4 = new Rect(i38, 0, i38 >= 0 ? i19 - i38 : i19 + i38, i19);
                        CropLayout cropLayout13 = this.f121027r;
                        if (cropLayout13 == null) {
                            kotlin.jvm.internal.o.o("cropLayout");
                            throw null;
                        }
                        cropLayout13.getVisibilityRect().set(rect4);
                    } else if (i16 == 2) {
                        ImageView imageView3 = this.f121029s;
                        if (imageView3 == null) {
                            kotlin.jvm.internal.o.o("cropBlurView");
                            throw null;
                        }
                        imageView3.setVisibility(0);
                        TextView textView2 = this.f121033u;
                        if (textView2 == null) {
                            kotlin.jvm.internal.o.o("cropWayTv");
                            throw null;
                        }
                        textView2.setText(getContext().getResources().getString(R.string.cr0));
                        WeImageView weImageView3 = this.f121035v;
                        if (weImageView3 == null) {
                            kotlin.jvm.internal.o.o("cropWayIv");
                            throw null;
                        }
                        weImageView3.setImageResource(R.raw.finder_icons_filled_max_window);
                        int i39 = (A4().x - i18) / 2;
                        Rect rect5 = new Rect(i39, 0, i18 + i39, iIntValue);
                        CropLayout cropLayout14 = this.f121027r;
                        if (cropLayout14 == null) {
                            kotlin.jvm.internal.o.o("cropLayout");
                            throw null;
                        }
                        cropLayout14.getVisibilityRect().set(rect5);
                        i19 = iIntValue;
                    }
                    View view4 = this.f121031t;
                    if (view4 == null) {
                        kotlin.jvm.internal.o.o("cropWayLayout");
                        throw null;
                    }
                    if (f16 == 1.0f) {
                        CropLayout cropLayout15 = this.f121027r;
                        if (cropLayout15 == null) {
                            kotlin.jvm.internal.o.o("cropLayout");
                            throw null;
                        }
                        cropLayout15.setEnableTouch(false);
                        i17 = 8;
                    } else {
                        i17 = 0;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(Integer.valueOf(i17));
                    Collections.reverse(arrayList2);
                    ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI", "updateCropLayout", "(FI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view4.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view4, "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI", "updateCropLayout", "(FI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    this.W = i16;
                }
            } else {
                if (f16 >= 1.3333334f) {
                    CropLayout cropLayout16 = this.f121027r;
                    if (cropLayout16 == null) {
                        kotlin.jvm.internal.o.o("cropLayout");
                        throw null;
                    }
                    cropLayout16.getLayoutParams().width = i18;
                    i19 = (int) (i18 * f16);
                    int i46 = (i19 - this.f121036v1) / 2;
                    Rect rect6 = new Rect(0, i46, i18, this.f121036v1 + i46);
                    CropLayout cropLayout17 = this.f121027r;
                    if (cropLayout17 == null) {
                        kotlin.jvm.internal.o.o("cropLayout");
                        throw null;
                    }
                    cropLayout17.getVisibilityRect().set(rect6);
                } else {
                    int i47 = (int) (i19 / f16);
                    CropLayout cropLayout18 = this.f121027r;
                    if (cropLayout18 == null) {
                        kotlin.jvm.internal.o.o("cropLayout");
                        throw null;
                    }
                    ViewGroup.LayoutParams layoutParams = cropLayout18.getLayoutParams();
                    if (i47 > A4().x) {
                        i47 = A4().x;
                    }
                    layoutParams.width = i47;
                    CropLayout cropLayout19 = this.f121027r;
                    if (cropLayout19 == null) {
                        kotlin.jvm.internal.o.o("cropLayout");
                        throw null;
                    }
                    int i48 = (cropLayout19.getLayoutParams().width - i18) / 2;
                    Rect rect7 = new Rect(i48, 0, i18 + i48, i19);
                    CropLayout cropLayout20 = this.f121027r;
                    if (cropLayout20 == null) {
                        kotlin.jvm.internal.o.o("cropLayout");
                        throw null;
                    }
                    cropLayout20.getVisibilityRect().set(rect7);
                }
                this.W = 1;
                View view5 = this.f121031t;
                if (view5 == null) {
                    kotlin.jvm.internal.o.o("cropWayLayout");
                    throw null;
                }
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view5, arrayList3.toArray(), "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI", "updateCropLayout", "(FI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/plugin/finder/ui/FinderSelectCoverUI", "updateCropLayout", "(FI)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            CropLayout cropLayout21 = this.f121027r;
            if (cropLayout21 == null) {
                kotlin.jvm.internal.o.o("cropLayout");
                throw null;
            }
            cropLayout21.getLayoutParams().height = i19;
        }
        View view6 = this.f121025q;
        if (view6 == null) {
            kotlin.jvm.internal.o.o("contentLayout");
            throw null;
        }
        view6.requestLayout();
        StringBuilder sb6 = new StringBuilder("[updateCropLayout] cropLayoutLp.width=");
        CropLayout cropLayout22 = this.f121027r;
        if (cropLayout22 == null) {
            kotlin.jvm.internal.o.o("cropLayout");
            throw null;
        }
        sb6.append(cropLayout22.getWidth());
        sb6.append(" cropLayoutLp.height=");
        CropLayout cropLayout23 = this.f121027r;
        if (cropLayout23 == null) {
            kotlin.jvm.internal.o.o("cropLayout");
            throw null;
        }
        sb6.append(cropLayout23.getHeight());
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSelectCoverUI", sb6.toString(), null);
    }

    public final void r7(int i16, int i17, float f16, float f17, Rect rect, boolean z16) {
        float f18 = i16;
        lv0 lv0Var = this.X;
        if (f18 <= f16 || i16 <= 0) {
            float f19 = i17;
            if (f19 <= f17 || i17 <= 0) {
                return;
            }
            lv0Var.set(0, Float.valueOf(rect.top / f19));
            lv0Var.set(3, Float.valueOf(f17 / f19));
            return;
        }
        float f26 = rect.left;
        int i18 = this.f121034u1;
        float f27 = i17;
        float f28 = this.f121036v1 / f27;
        if (z16 && this.f121046z1 != qc.f122009g && f27 / f18 <= 1.0f) {
            f26 += ((r10 - i18) / f28) / 2;
        }
        lv0Var.set(1, Float.valueOf(f26 / f18));
        lv0Var.set(2, Float.valueOf(f16 / f18));
    }
}

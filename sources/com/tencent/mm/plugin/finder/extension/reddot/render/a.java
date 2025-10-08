package com.tencent.mm.plugin.finder.extension.reddot.render;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.o;
import oh5.g;
import p42.b0;
import p42.e0;
import p42.f0;
import ph5.c0;
import vs4.c;
import wk5.n0;
import wk5.p0;
import y45.n;

/* loaded from: classes9.dex */
public final class a extends e0 {

    /* renamed from: f */
    public final /* synthetic */ RenderView f100098f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(RenderView renderView, Context context) {
        super(renderView, context);
        o.g(context, "context");
        this.f100098f = renderView;
    }

    public static final float k(g gVar) {
        return ((Number) gVar.getValue()).floatValue();
    }

    public static final SpannableString l(RenderView renderView, int i16, int i17, LinkedList linkedList, int i18, float f16) throws Resources.NotFoundException {
        boolean z16;
        boolean z17;
        RectF rectF;
        Canvas canvas;
        Bitmap bitmap;
        float fMeasureText;
        boolean z18;
        StringBuilder sb6 = new StringBuilder();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            sb6.append(((b0) it.next()).f324214g);
        }
        Integer numValueOf = Integer.valueOf(i16);
        Integer numValueOf2 = Integer.valueOf(i17);
        int i19 = RenderView.G;
        renderView.getClass();
        TextPaint textPaint = new TextPaint();
        textPaint.setAntiAlias(true);
        textPaint.setColor(i18);
        Iterator it5 = linkedList.iterator();
        float dimension = 0.0f;
        while (true) {
            boolean z19 = false;
            if (!it5.hasNext()) {
                break;
            }
            b0 b0Var = (b0) it5.next();
            int i26 = b0Var.f324208a;
            float f17 = b0Var.f324212e;
            if (i26 == 1) {
                renderView.f(textPaint, b0Var.f324213f);
                textPaint.setTextSize(f17);
                float fFloatValue = numValueOf2.floatValue() + (textPaint.getFontMetrics().bottom - textPaint.getFontMetrics().top) + numValueOf2.floatValue();
                if (dimension < fFloatValue) {
                    dimension = fFloatValue;
                }
            } else if (i26 == 2) {
                float fFloatValue2 = f17 + numValueOf2.floatValue();
                if (dimension < fFloatValue2) {
                    dimension = fFloatValue2;
                }
            }
            if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                z18 = true;
            } else {
                String str = z.f182616a;
                z18 = false;
            }
            if (z18 || c.a()) {
                z19 = true;
            } else {
                String str2 = z.f182616a;
            }
            if (z19) {
                m2.j(renderView.g(), "Debug createGlobalCapsuleSpan maxHeight style=" + b0Var.f324208a + " height=" + dimension, null);
            }
        }
        if (dimension == 0.0f) {
            dimension = renderView.getContext().getResources().getDimension(R.dimen.ct);
        }
        Iterator it6 = linkedList.iterator();
        float f18 = 0.0f;
        while (it6.hasNext()) {
            b0 b0Var2 = (b0) it6.next();
            textPaint.setTextSize(b0Var2.f324212e);
            Object obj = b0Var2.f324210c;
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                fMeasureText = textPaint.measureText(charSequence, 0, charSequence.length());
            } else if (obj instanceof Drawable) {
                fMeasureText = ((Drawable) obj).getBounds().width();
            }
            f18 += fMeasureText;
        }
        float fFloatValue3 = numValueOf.floatValue() + f18 + numValueOf.floatValue();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf((int) dimension));
        arrayList.add(Integer.valueOf((int) fFloatValue3));
        Object obj2 = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/plugin/finder/extension/reddot/render/RenderView", "createGlobalCapsuleSpan", "(Ljava/util/LinkedList;IFLkotlin/Pair;)Lcom/tencent/mm/ui/widget/FixImageSpan;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/finder/extension/reddot/render/RenderView", "createGlobalCapsuleSpan", "(Ljava/util/LinkedList;IFLkotlin/Pair;)Lcom/tencent/mm/ui/widget/FixImageSpan;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
        RectF rectF2 = new RectF(0.0f, 2.0f, fFloatValue3, dimension - 2.0f);
        if (!(f16 == 0.5f)) {
            dimension = renderView.f100079g;
        }
        canvas2.drawRoundRect(rectF2, dimension, dimension, textPaint);
        float fIntValue = numValueOf.intValue();
        int i27 = 0;
        for (Object obj3 : linkedList) {
            int i28 = i27 + 1;
            if (i27 < 0) {
                c0.p();
                throw null;
            }
            b0 b0Var3 = (b0) obj3;
            textPaint.setColor(b0Var3.f324211d);
            textPaint.setTextSize(b0Var3.f324212e);
            renderView.f(textPaint, b0Var3.f324213f);
            Object obj4 = b0Var3.f324210c;
            if (obj4 instanceof CharSequence) {
                CharSequence charSequence2 = (CharSequence) obj4;
                rectF = rectF2;
                canvas = canvas2;
                bitmap = bitmapCreateBitmap;
                canvas2.drawText(charSequence2, 0, charSequence2.length(), fIntValue, rectF2.centerY() + (((textPaint.getFontMetrics().bottom - textPaint.getFontMetrics().top) / 2) - textPaint.getFontMetrics().bottom), textPaint);
                fIntValue += textPaint.measureText(charSequence2, 0, charSequence2.length());
            } else {
                rectF = rectF2;
                canvas = canvas2;
                bitmap = bitmapCreateBitmap;
                if (obj4 instanceof Drawable) {
                    Drawable drawable = (Drawable) obj4;
                    float fWidth = drawable.getBounds().width() + fIntValue;
                    float f19 = 2;
                    float fHeight = ((rectF.height() - drawable.getBounds().height()) / f19) + f19;
                    drawable.setBounds(new Rect((int) fIntValue, (int) fHeight, (int) fWidth, (int) (fHeight + drawable.getBounds().height())));
                    drawable.draw(canvas);
                    fIntValue = fWidth;
                }
            }
            canvas2 = canvas;
            i27 = i28;
            rectF2 = rectF;
            bitmapCreateBitmap = bitmap;
        }
        RectF rectF3 = rectF2;
        BitmapDrawable bitmapDrawable = new BitmapDrawable(renderView.getResources(), bitmapCreateBitmap);
        bitmapDrawable.setBounds(0, 0, (int) rectF3.width(), (int) rectF3.height());
        if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str3 = z.f182616a;
            z16 = false;
        }
        if (z16 || c.a()) {
            z17 = true;
        } else {
            String str4 = z.f182616a;
            z17 = false;
        }
        if (z17) {
            m2.j(renderView.g(), "Debug createGlobalCapsuleSpan width=" + ((int) rectF3.width()) + " height=" + ((int) rectF3.height()), null);
        }
        n nVar = new n(bitmapDrawable, 1);
        SpannableString spannableString = new SpannableString(" " + ((Object) sb6));
        spannableString.setSpan(nVar, 1, sb6.length() + 1, 33);
        return spannableString;
    }

    public final boolean h(TextView textView, SpannableStringBuilder spannableStringBuilder, SpannableString spannableString, int i16) {
        float f16;
        int i17;
        a aVar;
        boolean z16 = true;
        if (spannableString.length() == 0) {
            return false;
        }
        SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder(spannableStringBuilder).append((CharSequence) spannableString);
        float desiredWidth = Layout.getDesiredWidth(spannableStringBuilderAppend, textView.getPaint());
        StringBuilder sb6 = new StringBuilder(spannableStringBuilderAppend);
        sb6.append(" maxWidth=" + i16 + ",desiredWidth=" + desiredWidth + ';');
        float f17 = (float) i16;
        if (desiredWidth <= f17) {
            spannableStringBuilder.clear();
            spannableStringBuilder.append((CharSequence) spannableStringBuilderAppend);
            aVar = this;
            z16 = false;
        } else {
            int length = spannableStringBuilderAppend.length();
            float[] fArr = new float[length];
            textView.getPaint().getTextWidths(spannableStringBuilderAppend, 0, spannableStringBuilderAppend.length(), fArr);
            double d16 = 0.0d;
            int i18 = 0;
            while (i18 < length) {
                d16 += fArr[i18];
                i18++;
                desiredWidth = desiredWidth;
            }
            float f18 = desiredWidth;
            float fMeasureText = textView.getPaint().measureText(String.valueOf('\u2026'));
            int length2 = spannableStringBuilderAppend.length();
            int length3 = spannableStringBuilderAppend.length() - 1;
            while (true) {
                if (-1 >= length3) {
                    f16 = fMeasureText;
                    i17 = length;
                    break;
                }
                i17 = length;
                d16 -= fArr[length3];
                f16 = fMeasureText;
                if (fMeasureText + d16 < i16) {
                    z16 = true;
                    length2 = length3 + 1;
                    break;
                }
                z16 = true;
                length3--;
                length = i17;
                fMeasureText = f16;
            }
            StringBuilder sb7 = new StringBuilder("ellWidth=");
            sb7.append(f16);
            sb7.append(",charWidthArray=");
            int i19 = i17;
            ArrayList arrayList = new ArrayList(i19);
            for (int i26 = 0; i26 < i19; i26++) {
                arrayList.add(Float.valueOf(fArr[i26]));
            }
            sb7.append(arrayList);
            sb7.append(",calContentWidth=");
            sb7.append(d16);
            sb7.append(",endIndex=");
            sb7.append(length2);
            sb7.append(';');
            sb6.append(sb7.toString());
            spannableStringBuilder.clear();
            spannableStringBuilder.append((CharSequence) spannableStringBuilderAppend);
            float f19 = f18;
            while (f19 > f17) {
                if (length2 <= 0 || length2 > spannableStringBuilderAppend.length()) {
                    sb6.append("endIndex=" + length2 + " invalid;");
                    break;
                }
                spannableStringBuilder.clear();
                spannableStringBuilder.append(spannableStringBuilderAppend.subSequence(0, length2));
                if ((spannableStringBuilder.length() > 0 ? z16 : false) && p0.x0(spannableStringBuilder) != '\u2026') {
                    spannableStringBuilder.append('\u2026');
                }
                float desiredWidth2 = Layout.getDesiredWidth(spannableStringBuilder, textView.getPaint());
                sb6.append("str[0," + length2 + ")=" + ((Object) spannableStringBuilder) + ",desiredWidth=" + desiredWidth2 + ';');
                length2 += -1;
                f19 = desiredWidth2;
            }
            aVar = this;
        }
        m2.j(aVar.f100098f.g(), "calContent " + ((Object) sb6) + " overWidth=" + z16, null);
        return z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:284:0x00ec  */
    /* JADX WARN: Removed duplicated region for block: B:426:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x03fd A[LOOP:1: B:408:0x039e->B:446:0x03fd, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0409  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x03fb A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int i(p42.f0 r32, p42.o0 r33) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.render.a.i(p42.f0, p42.o0):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:1015:0x0be8  */
    /* JADX WARN: Removed duplicated region for block: B:1025:0x0c02  */
    /* JADX WARN: Removed duplicated region for block: B:1029:0x0c18  */
    /* JADX WARN: Removed duplicated region for block: B:1032:0x0c23  */
    /* JADX WARN: Removed duplicated region for block: B:1033:0x0c26  */
    /* JADX WARN: Removed duplicated region for block: B:647:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:674:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:761:0x0310 A[PHI: r47
  0x0310: PHI (r47v1 p42.y) = 
  (r47v0 p42.y)
  (r47v0 p42.y)
  (r47v0 p42.y)
  (r47v3 p42.y)
  (r47v3 p42.y)
  (r47v3 p42.y)
  (r47v3 p42.y)
  (r47v3 p42.y)
  (r47v3 p42.y)
 binds: [B:755:0x02ff, B:757:0x0303, B:759:0x0307, B:748:0x02e9, B:750:0x02ed, B:752:0x02f1, B:739:0x02cf, B:741:0x02d3, B:743:0x02d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:764:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:783:0x03bc  */
    /* JADX WARN: Removed duplicated region for block: B:839:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:884:0x07c7  */
    /* JADX WARN: Removed duplicated region for block: B:949:0x0a7c  */
    /* JADX WARN: Removed duplicated region for block: B:963:0x0af1  */
    /* JADX WARN: Removed duplicated region for block: B:966:0x0afe  */
    /* JADX WARN: Removed duplicated region for block: B:972:0x0b29  */
    /* JADX WARN: Removed duplicated region for block: B:973:0x0b2e  */
    /* JADX WARN: Removed duplicated region for block: B:979:0x0b4d  */
    /* JADX WARN: Removed duplicated region for block: B:998:0x0b73  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.CharSequence j(android.widget.TextView r56, p42.f0 r57, p42.o0 r58, android.util.ArrayMap r59) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3230
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.render.a.j(android.widget.TextView, p42.f0, p42.o0, android.util.ArrayMap):java.lang.CharSequence");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0179  */
    /* JADX WARN: Type inference failed for: r18v0, types: [android.text.SpannableStringBuilder, java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [ph5.p0] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean m(android.text.SpannableStringBuilder r18, android.text.SpannableString r19, p42.f0 r20, android.widget.TextView r21) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.render.a.m(android.text.SpannableStringBuilder, android.text.SpannableString, p42.f0, android.widget.TextView):boolean");
    }

    public final void n(SpannableStringBuilder spannableStringBuilder, SpannableString spannableString, f0 f0Var, TextView textView, Integer num) {
        if (!this.f100098f.f100085p) {
            if (textView.getPaint().measureText(spannableStringBuilder, 0, spannableStringBuilder.length()) / f0Var.f324254c > 1.0f || n0.I(spannableStringBuilder, "\n", 0, false, 6, null) >= 0) {
                spannableStringBuilder.append((CharSequence) spannableString);
                return;
            } else {
                spannableStringBuilder.append("\n").append((CharSequence) spannableString);
                return;
            }
        }
        if (num != null && num.intValue() == 0) {
            if (textView.getPaint().measureText(spannableStringBuilder, 0, spannableStringBuilder.length()) / f0Var.f324254c > 1.0f || n0.I(spannableStringBuilder, "\n", 0, false, 6, null) >= 0) {
                spannableStringBuilder.append((CharSequence) spannableString);
                return;
            } else {
                spannableStringBuilder.append("\n").append((CharSequence) spannableString);
                return;
            }
        }
        if (num == null || num.intValue() != 1) {
            spannableStringBuilder.append((CharSequence) spannableString);
        } else if (n0.I(spannableStringBuilder, "\n", 0, false, 6, null) < 0) {
            spannableStringBuilder.append("\n").append((CharSequence) spannableString);
        } else {
            spannableStringBuilder.append((CharSequence) spannableString);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:378:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x05ee  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x05f0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void o(p42.f0 r24, p42.o0 r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1928
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.render.a.o(p42.f0, p42.o0):void");
    }
}

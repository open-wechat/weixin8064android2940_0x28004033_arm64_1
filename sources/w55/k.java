package w55;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.text.SpannableString;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.view.PhotoEditText;
import com.tencent.mm.view.StickerEditText;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import x90.x;

/* loaded from: classes3.dex */
public final class k extends l {

    /* renamed from: f */
    public final String f389082f;

    /* renamed from: g */
    public final int f389083g;

    /* renamed from: h */
    public final int f389084h;

    /* renamed from: i */
    public final int f389085i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context) {
        super(context);
        o.g(context, "context");
        this.f389082f = "MicroMsg.StickerTextBitmapMaker";
        this.f389083g = -2130706433;
        this.f389084h = is4.a.f(context, R.dimen.ag0);
        this.f389085i = is4.a.f(context, R.dimen.ag1);
        this.f389088b = a3.f181964e.getDimension(R.dimen.d7);
    }

    @Override // w55.l
    public PhotoEditText b() {
        StickerEditText stickerEditText = new StickerEditText(this.f389087a, null);
        stickerEditText.setBgColorAlpha(this.f389083g);
        return stickerEditText;
    }

    @Override // w55.l
    public Bitmap c(SpannableString spannableString, int i16, int i17, boolean z16, boolean z17) {
        Bitmap bitmapCreateBitmap;
        PhotoEditText photoEditTextB = b();
        int i18 = this.f389084h;
        int i19 = this.f389085i;
        photoEditTextB.setPadding(i18, i19, i18, i19);
        photoEditTextB.setTextColor(i16);
        photoEditTextB.setTextBackground(i17);
        photoEditTextB.setTextSize(1, this.f389088b);
        x xVar = (x) n0.c(x.class);
        float f16 = l.f389086e / 1.3f;
        ((w90.e) xVar).getClass();
        photoEditTextB.setText(a0.j(this.f389087a, spannableString, f16));
        photoEditTextB.setSingleLine(false);
        if (!(this.f389089c.length() > 0)) {
            photoEditTextB.setTypeface(photoEditTextB.getTypeface(), 1);
        } else if (w6.k(this.f389089c)) {
            photoEditTextB.setTypeface(Typeface.createFromFile(this.f389089c));
        } else {
            photoEditTextB.setTypeface(Typeface.DEFAULT);
        }
        if (i17 == 0 && i16 != -16777216) {
            a(photoEditTextB);
        }
        photoEditTextB.measure(0, 0);
        int measuredWidth = photoEditTextB.getMeasuredWidth();
        int measuredHeight = photoEditTextB.getMeasuredHeight();
        String str = this.f389082f;
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            m2.s(str, "create bitmap size error: " + measuredWidth + ", " + measuredHeight, null);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(1);
            arrayList.add(1);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/utils/StickerTextBitmapMaker", "drawText", "(Landroid/text/SpannableString;IIZZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/utils/StickerTextBitmapMaker", "drawText", "(Landroid/text/SpannableString;IIZZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        } else {
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(config2);
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(measuredHeight));
            arrayList2.add(Integer.valueOf(measuredWidth));
            Object obj2 = new Object();
            Collections.reverse(arrayList2);
            ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/utils/StickerTextBitmapMaker", "drawText", "(Landroid/text/SpannableString;IIZZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
            ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/utils/StickerTextBitmapMaker", "drawText", "(Landroid/text/SpannableString;IIZZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        }
        o.d(bitmapCreateBitmap);
        m2.j(str, "drawText: w,h=[" + measuredWidth + ',' + measuredHeight + "], paddingH,V=[" + i18 + ',' + i19 + "], textSize=" + this.f389088b + ", text=" + ((Object) spannableString), null);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        photoEditTextB.draw(canvas);
        canvas.save();
        canvas.translate((float) i18, (float) i19);
        photoEditTextB.getLayout().draw(canvas);
        canvas.restore();
        return bitmapCreateBitmap;
    }
}

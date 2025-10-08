package w55;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.view.PhotoEditText;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import x90.x;

/* loaded from: classes3.dex */
public class l {

    /* renamed from: e */
    public static final float f389086e;

    /* renamed from: a */
    public final Context f389087a;

    /* renamed from: b */
    public float f389088b;

    /* renamed from: c */
    public String f389089c;

    /* renamed from: d */
    public int f389090d;

    static {
        float dimension = a3.f181964e.getDimension(R.dimen.ub);
        f389086e = dimension;
        TextPaint textPaint = new TextPaint(1);
        textPaint.setStrokeCap(Paint.Cap.ROUND);
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setDither(true);
        textPaint.setTextSize(dimension);
    }

    public l(Context context) {
        o.g(context, "context");
        this.f389087a = context;
        this.f389088b = f389086e;
        this.f389089c = "";
    }

    public final void a(TextView textView) {
        o.g(textView, "textView");
        textView.setShadowLayer(is4.a.b(textView.getContext(), 3), 0.0f, is4.a.b(textView.getContext(), 1), Integer.MIN_VALUE);
    }

    public PhotoEditText b() {
        return new PhotoEditText(this.f389087a);
    }

    public Bitmap c(SpannableString spannableString, int i16, int i17, boolean z16, boolean z17) {
        if (spannableString == null) {
            return null;
        }
        PhotoEditText photoEditTextB = b();
        Context context = this.f389087a;
        int iH = is4.a.h(context, R.dimen.ua);
        photoEditTextB.setPadding(iH, 0, iH, 0);
        photoEditTextB.setTextBackground(i17);
        photoEditTextB.setTextColor(i16);
        photoEditTextB.setTextSize(Math.round(this.f389088b / context.getResources().getDisplayMetrics().density));
        x xVar = (x) n0.c(x.class);
        float f16 = f389086e / 1.3f;
        ((w90.e) xVar).getClass();
        photoEditTextB.setText(a0.j(context, spannableString, f16));
        photoEditTextB.setSingleLine(false);
        if (TextUtils.isEmpty(this.f389089c)) {
            photoEditTextB.setTypeface(photoEditTextB.getTypeface(), 1);
        } else if (w6.k(this.f389089c)) {
            photoEditTextB.setTypeface(Typeface.createFromFile(this.f389089c));
        } else {
            photoEditTextB.setTypeface(Typeface.DEFAULT);
        }
        int i18 = this.f389090d;
        if (i18 != 0) {
            photoEditTextB.setMaxWidth(i18);
        } else {
            photoEditTextB.setMaxWidth((int) (context.getResources().getDisplayMetrics().widthPixels - (context.getResources().getDimension(R.dimen.ua) * 2)));
        }
        if (i17 == 0 && i16 != -16777216 && z17) {
            a(photoEditTextB);
        }
        photoEditTextB.measure(0, 0);
        if (z16) {
            photoEditTextB.f200058g.layout(0, 0, photoEditTextB.getMeasuredWidth(), photoEditTextB.getMeasuredHeight());
        }
        photoEditTextB.setEnableStoke(z16);
        int measuredWidth = photoEditTextB.getMeasuredWidth() - iH;
        int measuredHeight = photoEditTextB.getMeasuredHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(measuredHeight));
        arrayList.add(Integer.valueOf(measuredWidth));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/utils/TextBitmapMaker", "drawText", "(Landroid/text/SpannableString;IIZZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/utils/TextBitmapMaker", "drawText", "(Landroid/text/SpannableString;IIZZ)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        photoEditTextB.getLayout().getPaint().setColor(i16);
        canvas.save();
        float f17 = iH;
        canvas.translate((-0.5f) * f17, 0.0f);
        photoEditTextB.draw(canvas);
        canvas.restore();
        canvas.save();
        canvas.translate(f17 * 0.5f, 0.0f);
        photoEditTextB.getLayout().draw(canvas);
        canvas.restore();
        return bitmapCreateBitmap;
    }
}

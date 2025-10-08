package androidx.core.graphics.drawable;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.versionedparcelable.CustomVersionedParcelable;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import y3.e;

/* loaded from: classes11.dex */
public class IconCompat extends CustomVersionedParcelable {

    /* renamed from: k */
    public static final PorterDuff.Mode f6711k = PorterDuff.Mode.SRC_IN;

    /* renamed from: a */
    public int f6712a;

    /* renamed from: b */
    public Object f6713b;

    /* renamed from: c */
    public byte[] f6714c;

    /* renamed from: d */
    public Parcelable f6715d;

    /* renamed from: e */
    public int f6716e;

    /* renamed from: f */
    public int f6717f;

    /* renamed from: g */
    public ColorStateList f6718g;

    /* renamed from: h */
    public PorterDuff.Mode f6719h;

    /* renamed from: i */
    public String f6720i;

    /* renamed from: j */
    public String f6721j;

    public IconCompat() {
        this.f6712a = -1;
        this.f6714c = null;
        this.f6715d = null;
        this.f6716e = 0;
        this.f6717f = 0;
        this.f6718g = null;
        this.f6719h = f6711k;
        this.f6720i = null;
    }

    public static Bitmap c(Bitmap bitmap, boolean z16) {
        int iMin = (int) (Math.min(bitmap.getWidth(), bitmap.getHeight()) * 0.6666667f);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(Integer.valueOf(iMin));
        arrayList.add(Integer.valueOf(iMin));
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "androidx/core/graphics/drawable/IconCompat", "createLegacyIconFromAdaptiveIcon", "(Landroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        a.e(obj, bitmapCreateBitmap, "androidx/core/graphics/drawable/IconCompat", "createLegacyIconFromAdaptiveIcon", "(Landroid/graphics/Bitmap;Z)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint(3);
        float f16 = iMin;
        float f17 = 0.5f * f16;
        float f18 = 0.9166667f * f17;
        if (z16) {
            float f19 = 0.010416667f * f16;
            paint.setColor(0);
            paint.setShadowLayer(f19, 0.0f, f16 * 0.020833334f, 1023410176);
            canvas.drawCircle(f17, f17, f18, paint);
            paint.setShadowLayer(f19, 0.0f, 0.0f, 503316480);
            canvas.drawCircle(f17, f17, f18, paint);
            paint.clearShadowLayer();
        }
        paint.setColor(-16777216);
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Matrix matrix = new Matrix();
        matrix.setTranslate((-(bitmap.getWidth() - iMin)) / 2.0f, (-(bitmap.getHeight() - iMin)) / 2.0f);
        bitmapShader.setLocalMatrix(matrix);
        paint.setShader(bitmapShader);
        canvas.drawCircle(f17, f17, f18, paint);
        canvas.setBitmap(null);
        return bitmapCreateBitmap;
    }

    public static IconCompat d(Context context, int i16) {
        context.getClass();
        return e(context.getResources(), context.getPackageName(), i16);
    }

    public static IconCompat e(Resources resources, String str, int i16) {
        str.getClass();
        if (i16 == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat = new IconCompat(2);
        iconCompat.f6716e = i16;
        if (resources != null) {
            try {
                iconCompat.f6713b = resources.getResourceName(i16);
            } catch (Resources.NotFoundException unused) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        } else {
            iconCompat.f6713b = str;
        }
        iconCompat.f6721j = str;
        return iconCompat;
    }

    public int f() {
        int i16 = this.f6712a;
        if (i16 == -1) {
            return e.a(this.f6713b);
        }
        if (i16 == 2) {
            return this.f6716e;
        }
        throw new IllegalStateException("called getResId() on " + this);
    }

    public String g() {
        int i16 = this.f6712a;
        if (i16 == -1) {
            return e.b(this.f6713b);
        }
        if (i16 == 2) {
            String str = this.f6721j;
            return (str == null || TextUtils.isEmpty(str)) ? ((String) this.f6713b).split(":", -1)[0] : this.f6721j;
        }
        throw new IllegalStateException("called getResPackage() on " + this);
    }

    public Uri h() {
        int i16 = this.f6712a;
        if (i16 == -1) {
            return e.d(this.f6713b);
        }
        if (i16 == 4 || i16 == 6) {
            return Uri.parse((String) this.f6713b);
        }
        throw new IllegalStateException("called getUri() on " + this);
    }

    public String toString() {
        String str;
        if (this.f6712a == -1) {
            return String.valueOf(this.f6713b);
        }
        StringBuilder sb6 = new StringBuilder("Icon(typ=");
        switch (this.f6712a) {
            case 1:
                str = "BITMAP";
                break;
            case 2:
                str = "RESOURCE";
                break;
            case 3:
                str = "DATA";
                break;
            case 4:
                str = "URI";
                break;
            case 5:
                str = "BITMAP_MASKABLE";
                break;
            case 6:
                str = "URI_MASKABLE";
                break;
            default:
                str = "UNKNOWN";
                break;
        }
        sb6.append(str);
        switch (this.f6712a) {
            case 1:
            case 5:
                sb6.append(" size=");
                sb6.append(((Bitmap) this.f6713b).getWidth());
                sb6.append("x");
                sb6.append(((Bitmap) this.f6713b).getHeight());
                break;
            case 2:
                sb6.append(" pkg=");
                sb6.append(this.f6721j);
                sb6.append(" id=");
                sb6.append(String.format("0x%08x", Integer.valueOf(f())));
                break;
            case 3:
                sb6.append(" len=");
                sb6.append(this.f6716e);
                if (this.f6717f != 0) {
                    sb6.append(" off=");
                    sb6.append(this.f6717f);
                    break;
                }
                break;
            case 4:
            case 6:
                sb6.append(" uri=");
                sb6.append(this.f6713b);
                break;
        }
        if (this.f6718g != null) {
            sb6.append(" tint=");
            sb6.append(this.f6718g);
        }
        if (this.f6719h != f6711k) {
            sb6.append(" mode=");
            sb6.append(this.f6719h);
        }
        sb6.append(")");
        return sb6.toString();
    }

    public IconCompat(int i16) {
        this.f6714c = null;
        this.f6715d = null;
        this.f6716e = 0;
        this.f6717f = 0;
        this.f6718g = null;
        this.f6719h = f6711k;
        this.f6720i = null;
        this.f6712a = i16;
    }
}

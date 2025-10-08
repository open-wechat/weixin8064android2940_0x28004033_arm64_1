package ao;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.TypedValue;
import com.tencent.mm.sdk.platformtools.x;
import java.io.IOException;
import java.io.InputStream;
import js4.n;

/* loaded from: classes11.dex */
public abstract class b extends BitmapFactory {

    /* renamed from: a */
    public static a f8184a;

    public static Bitmap decodeResource(Resources resources, int i16, BitmapFactory.Options options) throws Throwable {
        Bitmap bitmap;
        TypedValue typedValue;
        InputStream inputStreamOpenRawResource;
        Bitmap bitmapA;
        a aVar = f8184a;
        InputStream inputStream = null;
        Bitmap bitmapDecodeStream = null;
        InputStream inputStream2 = null;
        if (aVar != null) {
            if (((n) aVar).f284052a.g(resources, i16)) {
                bitmapA = fv4.a.a(resources, i16, options != null ? options.inDensity / 160.0f : 0.0f);
            } else {
                bitmapA = null;
            }
            if (bitmapA != null) {
                return bitmapA;
            }
        }
        boolean z16 = x.f182570a;
        try {
            typedValue = new TypedValue();
            inputStreamOpenRawResource = resources.openRawResource(i16, typedValue);
        } catch (Exception unused) {
            bitmap = null;
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            try {
                bitmapDecodeStream = BitmapFactory.decodeResourceStream(resources, typedValue, inputStreamOpenRawResource, null, options);
            } catch (Exception unused2) {
            }
            if (bitmapDecodeStream == null) {
                try {
                    bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenRawResource);
                } catch (Exception unused3) {
                    bitmap = bitmapDecodeStream;
                    inputStream2 = inputStreamOpenRawResource;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException unused4) {
                        }
                    }
                    bitmapDecodeStream = bitmap;
                    if (bitmapDecodeStream == null) {
                    }
                    return bitmapDecodeStream;
                }
            }
            if (inputStreamOpenRawResource != null) {
                try {
                    inputStreamOpenRawResource.close();
                } catch (IOException unused5) {
                }
            }
            if (bitmapDecodeStream == null || options == null) {
                return bitmapDecodeStream;
            }
            throw new IllegalArgumentException("Problem decoding into existing bitmap");
        } catch (Throwable th7) {
            th = th7;
            inputStream = inputStreamOpenRawResource;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused6) {
                }
            }
            throw th;
        }
    }
}

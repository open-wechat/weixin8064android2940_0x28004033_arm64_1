package ec4;

import ah0.v;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.util.Size;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.PhotoEditText;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.xeffect.effect.IStickerDecoder;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import xh3.n;

/* loaded from: classes3.dex */
public final class b implements IStickerDecoder {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f220456a;

    /* renamed from: b, reason: collision with root package name */
    public final int f220457b;

    /* renamed from: c, reason: collision with root package name */
    public final int f220458c;

    public b(Context context, String path) {
        Bitmap bitmapCreateBitmap;
        o.g(context, "context");
        o.g(path, "path");
        int iH = is4.a.h(context, R.dimen.f37158v2);
        PhotoEditText photoEditText = new PhotoEditText(context);
        Bitmap.Config config = Bitmap.Config.ALPHA_8;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(1);
        arrayList.add(1);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/vlog/ui/timelineeditor/emojidecoder/TextDecoder", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap2, "com/tencent/mm/plugin/vlog/ui/timelineeditor/emojidecoder/TextDecoder", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        o.f(bitmapCreateBitmap2, "createBitmap(...)");
        this.f220456a = bitmapCreateBitmap2;
        int iB = is4.a.b(context, 16);
        int iB2 = is4.a.b(context, 8);
        photoEditText.setPadding(iB, iB2, iB, iB2);
        photoEditText.setSingleLine(false);
        photoEditText.setTextSize(0, iH * 1.0f);
        try {
            JSONObject jSONObject = new JSONObject(path);
            photoEditText.setTextColor(jSONObject.optInt("font_color"));
            photoEditText.setTextBackground(jSONObject.optInt("bg_color"));
            photoEditText.setText(jSONObject.optString(MimeTypes.BASE_TYPE_TEXT));
            String strOptString = jSONObject.optString("font_style");
            o.d(strOptString);
            if (!(strOptString.length() > 0)) {
                photoEditText.setTypeface(photoEditText.getTypeface(), 1);
            } else if (w6.k(strOptString)) {
                photoEditText.setTypeface(Typeface.createFromFile(strOptString));
            } else {
                photoEditText.setTypeface(Typeface.DEFAULT);
            }
            if (jSONObject.optInt("bg_color") == 0 && jSONObject.optInt("font_color") != -16777216) {
                v.c(photoEditText);
            }
            Rect rect = n.f423882c;
            int iWidth = rect.width();
            if (iWidth > 0) {
                photoEditText.setMaxWidth(iWidth);
            }
            photoEditText.measure(0, 0);
            int iWidth2 = (photoEditText.getMeasuredWidth() <= 0 || photoEditText.getMeasuredWidth() > rect.width()) ? rect.width() : photoEditText.getMeasuredWidth();
            this.f220457b = iWidth2;
            int iHeight = (photoEditText.getMeasuredHeight() <= 0 || photoEditText.getMeasuredHeight() > rect.height()) ? rect.height() : photoEditText.getMeasuredHeight();
            this.f220458c = iHeight;
            if (iWidth2 <= 0 || iHeight <= 0) {
                Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(config2);
                arrayList2.add(1);
                arrayList2.add(1);
                Object obj2 = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/vlog/ui/timelineeditor/emojidecoder/TextDecoder", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
                ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/vlog/ui/timelineeditor/emojidecoder/TextDecoder", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            } else {
                Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(config3);
                arrayList3.add(Integer.valueOf(iHeight));
                arrayList3.add(Integer.valueOf(iWidth2));
                Object obj3 = new Object();
                Collections.reverse(arrayList3);
                ie0.a.d(obj3, arrayList3.toArray(), "com/tencent/mm/plugin/vlog/ui/timelineeditor/emojidecoder/TextDecoder", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList3.get(0)).intValue(), ((Integer) arrayList3.get(1)).intValue(), (Bitmap.Config) arrayList3.get(2));
                ie0.a.e(obj3, bitmapCreateBitmap, "com/tencent/mm/plugin/vlog/ui/timelineeditor/emojidecoder/TextDecoder", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            }
            o.d(bitmapCreateBitmap);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            photoEditText.draw(canvas);
            canvas.save();
            canvas.translate(iB, iB2);
            photoEditText.getLayout().draw(canvas);
            canvas.restore();
            this.f220456a = bitmapCreateBitmap;
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.mm.xeffect.effect.IStickerDecoder
    public void destroy() {
    }

    @Override // com.tencent.mm.xeffect.effect.IStickerDecoder
    public long duration() {
        return 1073741824L;
    }

    @Override // com.tencent.mm.xeffect.effect.IStickerDecoder
    public Bitmap getFrame() {
        return this.f220456a;
    }

    @Override // com.tencent.mm.xeffect.effect.IStickerDecoder
    public void seekTo(long j16) {
    }

    @Override // com.tencent.mm.xeffect.effect.IStickerDecoder
    public Size size() {
        return new Size(this.f220457b, this.f220458c);
    }
}

package xi1;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import rd5.t0;

/* loaded from: classes6.dex */
public final class g implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageView f423993a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f423994b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f423995c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f423996d;

    public g(ImageView imageView, String str, int i16, int i17) {
        this.f423993a = imageView;
        this.f423994b = str;
        this.f423995c = i16;
        this.f423996d = i17;
    }

    @Override // xu0.h
    public void a(String url, View view, yu0.b imageData) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(imageData, "imageData");
        h hVar = h.f423997a;
        m2.j("BizChatUtil", "onImageLoadFinish", null);
        if (imageData.f439715d == null) {
            m2.j("BizChatUtil", "imageData.bitmap == null", null);
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inSampleSize = 5;
        byte[] bArrA = com.tencent.mm.sdk.platformtools.x.a(imageData.f439715d);
        int length = bArrA.length;
        ArrayList arrayList = new ArrayList();
        arrayList.add(options);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(length));
        arrayList.add(0);
        arrayList.add(bArrA);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/biz/util/BizChatLiveUtil$setCover$1", "onImageLoadFinish", "(Ljava/lang/String;Landroid/view/View;Lcom/tencent/mm/modelimage/loader/model/Response;)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), (BitmapFactory.Options) arrayList.get(3));
        ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/plugin/biz/util/BizChatLiveUtil$setCover$1", "onImageLoadFinish", "(Ljava/lang/String;Landroid/view/View;Lcom/tencent/mm/modelimage/loader/model/Response;)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        this.f423993a.setTag(R.id.bph, this.f423994b);
        ((t0) t0.f344539d).B(new f(this.f423993a, bitmapDecodeByteArray, this.f423994b, this.f423995c, this.f423996d));
    }

    @Override // xu0.h
    public Bitmap b(String url, View view, yu0.b imageData) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(imageData, "imageData");
        Bitmap bitmap = imageData.f439715d;
        kotlin.jvm.internal.o.f(bitmap, "bitmap");
        return bitmap;
    }

    @Override // xu0.h
    public void c(String url, View view) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(view, "view");
    }
}

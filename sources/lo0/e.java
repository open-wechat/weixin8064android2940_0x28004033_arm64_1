package lo0;

import android.graphics.BitmapFactory;
import androidx.exifinterface.media.ExifInterface;
import com.tencent.mm.maas_api.MJMediaItem;
import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes6.dex */
public final class e extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f298880d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJMediaItem f298881e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(MJMediaItem mJMediaItem, Continuation continuation) {
        super(2, continuation);
        this.f298881e = mJMediaItem;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        e eVar = new e(this.f298881e, continuation);
        eVar.f298880d = obj;
        return eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        MJMediaItem mJMediaItem = this.f298881e;
        String str = mJMediaItem.f64641e;
        try {
            Result.Companion companion = Result.INSTANCE;
            ExifInterface exifInterface = new ExifInterface(str);
            boolean z16 = true;
            int attributeInt = exifInterface.getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
            int attributeInt2 = exifInterface.getAttributeInt(ExifInterface.TAG_IMAGE_WIDTH, 0);
            int attributeInt3 = exifInterface.getAttributeInt(ExifInterface.TAG_IMAGE_LENGTH, 0);
            if (attributeInt2 <= 0 || attributeInt3 <= 0) {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                ArrayList arrayList = new ArrayList();
                arrayList.add(options);
                arrayList.add(str);
                Object obj2 = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/data/beans/MCMediaFileKt$toMCImageMediaFile$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                ie0.a.e(obj2, BitmapFactory.decodeFile((String) arrayList.get(0), (BitmapFactory.Options) arrayList.get(1)), "com/tencent/mm/mj_publisher/finder/movie_composing/data/beans/MCMediaFileKt$toMCImageMediaFile$2", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                attributeInt2 = options.outWidth;
                attributeInt3 = options.outHeight;
            }
            xf.c cVar = xf.c.Image;
            if (attributeInt != 6 && attributeInt != 8) {
                z16 = false;
            }
            objM311constructorimpl = Result.m311constructorimpl(g.b(mJMediaItem, attributeInt2, attributeInt3, cVar, z16));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.e("MovieComp.MCMediaFile", "toMCMediaFile: image " + thM314exceptionOrNullimpl, thM314exceptionOrNullimpl);
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            return null;
        }
        return objM311constructorimpl;
    }
}

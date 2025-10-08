package oq0;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.util.Size;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import pq0.a0;
import pq0.x;
import pq0.y;

/* loaded from: classes12.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f321373d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJID f321374e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f321375f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, MJID mjid, String str, Continuation continuation) {
        super(2, continuation);
        this.f321373d = gVar;
        this.f321374e = mjid;
        this.f321375f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f321373d, this.f321374e, this.f321375f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IllegalArgumentException {
        Bitmap bitmap;
        Bitmap frameAtTime;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        g gVar = this.f321373d;
        MJID segmentID = this.f321374e;
        MJTime startTime = gVar.e(segmentID).getStartTime();
        Size size = gVar.f321377b;
        int width = size.getWidth();
        int height = size.getHeight();
        kotlin.jvm.internal.o.d(startTime);
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(this.f321375f);
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
        int i16 = strExtractMetadata != null ? Integer.parseInt(strExtractMetadata) : 0;
        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
        int i17 = strExtractMetadata2 != null ? Integer.parseInt(strExtractMetadata2) : 0;
        f0 f0Var = f0.f319900a;
        if (i16 <= 0 || i17 <= 0) {
            bitmap = null;
        } else {
            float f16 = i16;
            float f17 = i17;
            float fMax = Math.max(width / f16, height / f17);
            int i18 = (int) (f16 * fMax);
            int i19 = (int) (f17 * fMax);
            int i26 = (i18 - width) / 2;
            int i27 = i26 < 0 ? 0 : i26;
            int i28 = (i19 - height) / 2;
            int i29 = i28 < 0 ? 0 : i28;
            try {
                long us5 = startTime.toUs();
                je0.a aVar2 = new je0.a();
                ThreadLocal threadLocal = je0.c.f279565a;
                aVar2.c(2);
                aVar2.c(Long.valueOf(us5));
                ie0.a.d(mediaMetadataRetriever, aVar2.b(), "com/tencent/mm/mj_publisher/finder/movie_composing/timeline/thumbnail/MJCoverThumbnailProvider", "getVideoCoverThumbnailFromClipPath", "(Ljava/lang/String;IILcom/tencent/maas/model/time/MJTime;)Landroid/graphics/Bitmap;", "Undefined", "getFrameAtTime", "(JI)Landroid/graphics/Bitmap;");
                je0.c.f279565a.set(aVar2);
                frameAtTime = mediaMetadataRetriever.getFrameAtTime(((Long) aVar2.a(0)).longValue(), ((Integer) je0.c.a().a(1)).intValue());
                ie0.a.e(mediaMetadataRetriever, frameAtTime, "com/tencent/mm/mj_publisher/finder/movie_composing/timeline/thumbnail/MJCoverThumbnailProvider", "getVideoCoverThumbnailFromClipPath", "(Ljava/lang/String;IILcom/tencent/maas/model/time/MJTime;)Landroid/graphics/Bitmap;", "Undefined", "getFrameAtTime", "(JI)Landroid/graphics/Bitmap;");
                try {
                    Result.Companion companion = Result.INSTANCE;
                    mediaMetadataRetriever.release();
                    Result.m311constructorimpl(f0Var);
                } catch (Throwable th6) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m311constructorimpl(ResultKt.createFailure(th6));
                }
            } catch (Exception e16) {
                m2.e("MJCoverThumbnailProvider", "getVideoThumbnail: ", e16);
            }
            if (frameAtTime == null) {
                bitmap = null;
            } else {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(frameAtTime, i18, i19, false);
                kotlin.jvm.internal.o.f(bitmapCreateScaledBitmap, "createScaledBitmap(...)");
                ArrayList arrayList = new ArrayList();
                arrayList.add(Integer.valueOf(height));
                arrayList.add(Integer.valueOf(width));
                arrayList.add(Integer.valueOf(i29));
                arrayList.add(Integer.valueOf(i27));
                arrayList.add(bitmapCreateScaledBitmap);
                Object obj2 = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/movie_composing/timeline/thumbnail/MJCoverThumbnailProvider", "getVideoCoverThumbnailFromClipPath", "(Ljava/lang/String;IILcom/tencent/maas/model/time/MJTime;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
                ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/mj_publisher/finder/movie_composing/timeline/thumbnail/MJCoverThumbnailProvider", "getVideoCoverThumbnailFromClipPath", "(Ljava/lang/String;IILcom/tencent/maas/model/time/MJTime;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
                bitmap = bitmapCreateBitmap;
            }
        }
        ConcurrentHashMap concurrentHashMap = gVar.f321380e;
        p pVar = (p) concurrentHashMap.get(segmentID);
        if ((pVar != null ? pVar.f321409a : null) != null) {
            return f0Var;
        }
        concurrentHashMap.put(segmentID, new p(bitmap, 0));
        y yVar = (y) gVar.f321378c;
        yVar.getClass();
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        a0 a0Var = yVar.f329865a;
        kotlinx.coroutines.l.d(a0Var.f329773c, a0Var.f329774d, null, new x(a0Var, segmentID, null), 2, null);
        return f0Var;
    }
}

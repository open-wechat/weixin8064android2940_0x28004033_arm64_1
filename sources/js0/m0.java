package js0;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import com.tencent.maas.utils.MJChecksumUtils;
import com.tencent.mm.R;
import com.tencent.mm.maas_api.MJMediaItem;
import com.tencent.mm.platformtools.ExportFileUtil;
import com.tencent.mm.repairer.config.mjpublisher.RepairerConfigMJPublisherEnable;
import com.tencent.mm.repairer.config.mjpublisher.RepairerConfigMJPublisherEntryType;
import com.tencent.mm.repairer.config.mjpublisher.RepairerConfigMovieComposingEnable;
import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingAspectRatioMaxValue;
import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingCaptionPanelEnable;
import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingCaptionSentenceLengthList;
import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingCaptionUseCgi;
import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingMovieTitleDuration;
import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingNarrationLoudnessEQEnable;
import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingRecommendTitleEnable;
import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingSubtitleRecommendEnable;
import com.tencent.mm.repairer.config.mjpublisher.shoot_composing.RepairerConfigShootComposingSaveAigcToAlbumEnable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;

@cv4.b
/* loaded from: classes6.dex */
public final class m0 extends bv4.w implements zj0.h0 {

    /* renamed from: d */
    public volatile i0 f283605d = i0.f283535d;

    public boolean Ba() {
        if (!Ca(true)) {
            return false;
        }
        int iGa = ga(iw1.c0.clicfg_finder_maas_mj_publisher_entry_type, 0);
        if (iGa == 0) {
            if (v55.c1.f378898a.g(new RepairerConfigMJPublisherEntryType()) == 1) {
                return true;
            }
        } else if (iGa == 1) {
            return true;
        }
        return false;
    }

    public boolean Ca(boolean z16) {
        if (z16) {
            Ra();
        }
        if (!((f12.o2) ((jb0.v) bv4.n0.c(jb0.v.class))).ma(false)) {
            return false;
        }
        ((q7) ((zj0.n0) bv4.n0.c(zj0.n0.class))).getClass();
        if (!as0.b.f8844a.a()) {
            return false;
        }
        int iG = v55.c1.f378898a.g(new RepairerConfigMJPublisherEnable());
        if (iG != 1) {
            return iG != 2 && ga(iw1.c0.clicfg_finder_maas_mj_publisher_enable, 0) == 1;
        }
        return true;
    }

    public boolean Fa() {
        if (!zj0.h0.na(this, false, 1, null)) {
            return false;
        }
        int iG = v55.c1.f378898a.g(new RepairerConfigMovieComposingEnable());
        if (iG != 1) {
            return iG != 2 && ga(iw1.c0.clicfg_finder_maas_mj_publisher_movie_composing_enable, 0) == 1;
        }
        return true;
    }

    public boolean Ia() {
        if (zj0.h0.na(this, false, 1, null)) {
            return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigMovieComposingNarrationLoudnessEQEnable()) == 1;
        }
        return false;
    }

    public boolean Ka() {
        if (zj0.h0.na(this, false, 1, null)) {
            return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigMovieComposingRecommendTitleEnable()) == 1;
        }
        return false;
    }

    public boolean Ma() {
        if (zj0.h0.na(this, false, 1, null) && ya()) {
            return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigMovieComposingSubtitleRecommendEnable()) == 1;
        }
        return false;
    }

    public boolean Na() {
        if (zj0.h0.na(this, false, 1, null)) {
            return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigMovieComposingCaptionUseCgi()) == 1;
        }
        return false;
    }

    public void Pa() {
        if (zj0.h0.na(this, false, 1, null) && this.f283605d == i0.f283535d) {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_finder_maas_so_preload_in_feed, 1) == 1) {
                this.f283605d = i0.f283536e;
                kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new l0(this, null), 2, null);
            }
        }
    }

    public void Ra() {
        oy1.e eVar = (oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class));
        eVar.sa(iw1.c0.clicfg_finder_maas_mj_publisher_enable, 0);
        eVar.sa(iw1.c0.clicfg_finder_maas_mj_publisher_entry_type, 0);
        eVar.sa(iw1.c0.clicfg_finder_maas_mj_publisher_movie_composing_enable, 0);
    }

    public void aa(List waitSaveToAlbumList) throws IOException {
        kotlin.jvm.internal.o.g(waitSaveToAlbumList, "waitSaveToAlbumList");
        if (waitSaveToAlbumList.isEmpty()) {
            return;
        }
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigShootComposingSaveAigcToAlbumEnable()) != 1) {
            return;
        }
        Iterator it = waitSaveToAlbumList.iterator();
        while (it.hasNext()) {
            MJMediaItem mJMediaItem = (MJMediaItem) it.next();
            if (j0.f283556a[mJMediaItem.f64640d.ordinal()] == 1) {
                ArrayList arrayList = new ArrayList();
                String str = mJMediaItem.f64641e;
                arrayList.add(str);
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/mj_template/feature_service/MJPublisherFeatureServiceImpl", "addFinderWaterMarkThenSaveToAlbum", "(Ljava/util/List;)V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
                Bitmap bitmapDecodeFile = BitmapFactory.decodeFile((String) arrayList.get(0));
                ie0.a.e(obj, bitmapDecodeFile, "com/tencent/mm/mj_template/feature_service/MJPublisherFeatureServiceImpl", "addFinderWaterMarkThenSaveToAlbum", "(Ljava/util/List;)V", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;)Landroid/graphics/Bitmap;");
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                kotlin.jvm.internal.o.d(bitmapDecodeFile);
                int width = bitmapDecodeFile.getWidth();
                int height = bitmapDecodeFile.getHeight();
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(config);
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(height));
                arrayList2.add(Integer.valueOf(width));
                Object obj2 = new Object();
                Collections.reverse(arrayList2);
                ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/mj_template/feature_service/MJPublisherFeatureServiceImpl", "addFinderWaterMark", "(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
                ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/mj_template/feature_service/MJPublisherFeatureServiceImpl", "addFinderWaterMark", "(Landroid/content/Context;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                canvas.drawBitmap(bitmapDecodeFile, 0.0f, 0.0f, (Paint) null);
                Drawable drawable = context.getDrawable(R.drawable.d10);
                if (drawable != null) {
                    float width2 = bitmapDecodeFile.getWidth() / 1080.0f;
                    int width3 = (bitmapDecodeFile.getWidth() - ((int) (146 * width2))) / 2;
                    int height2 = bitmapDecodeFile.getHeight() - ((int) (37 * width2));
                    drawable.setBounds(width3, height2 - ((int) (34 * width2)), bitmapDecodeFile.getWidth() - width3, height2);
                    drawable.draw(canvas);
                }
                com.tencent.mm.sdk.platformtools.x.z0(bitmapCreateBitmap, 100, Bitmap.CompressFormat.JPEG, str, true);
                String strG = s63.d.g("jpg");
                n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
                Context context2 = com.tencent.mm.sdk.platformtools.a3.f181960a;
                ((m70.g) b0Var).getClass();
                ExportFileUtil.b(context2, str, strG);
                mt4.c.f(strG, com.tencent.mm.sdk.platformtools.a3.f181960a);
            }
        }
    }

    public String da(String path) {
        kotlin.jvm.internal.o.g(path, "path");
        try {
            Result.Companion companion = Result.INSTANCE;
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (!((Boolean) kotlinx.coroutines.l.f(null, new k0(null), 1, null)).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.e("MJPublisher", "calcFileCheckSum error: load so failed", null);
            return null;
        }
        Result.m311constructorimpl(oh5.f0.f319900a);
        try {
            String strI = com.tencent.mm.vfs.w6.i(path, false);
            if (strI != null) {
                return MJChecksumUtils.a(strI);
            }
            com.tencent.mm.sdk.platformtools.m2.e("MJPublisher", "calcVideoCheckSum error: exportPath is null", null);
            return null;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MJPublisher", "calcVideoCheckSum error: " + e16.getMessage(), null);
            return null;
        }
    }

    public Map fa() {
        Object objM311constructorimpl;
        List listB0;
        String strDb = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Db(new RepairerConfigMovieComposingCaptionSentenceLengthList());
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        kotlin.jvm.internal.o.d(strDb);
        for (String str : wk5.n0.a0(strDb, new char[]{','}, false, 0, 6, null)) {
            try {
                Result.Companion companion = Result.INSTANCE;
                listB0 = wk5.n0.b0(str, new String[]{"__"}, false, 0, 6, null);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            if (listB0.size() >= 2) {
                String str2 = (String) listB0.get(0);
                Integer numG = wk5.h0.g((String) listB0.get(1));
                if ((str2.length() > 0) && numG != null && numG.intValue() > 0) {
                    concurrentHashMap.put(str2, numG);
                }
                objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
                Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
                if (thM314exceptionOrNullimpl != null) {
                    com.tencent.mm.sdk.platformtools.m2.e("getCaptionLanguageSentenceLengthList", "sentenceLength: " + thM314exceptionOrNullimpl + ", error: " + thM314exceptionOrNullimpl.getMessage(), null);
                }
            }
        }
        return concurrentHashMap;
    }

    public final int ga(iw1.c0 c0Var, int i16) {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(c0Var, i16);
    }

    public float ma() {
        if (!zj0.h0.na(this, false, 1, null)) {
            return 0.0f;
        }
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Pa(new RepairerConfigMovieComposingAspectRatioMaxValue());
    }

    public float sa() {
        if (!zj0.h0.na(this, false, 1, null)) {
            return 0.0f;
        }
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Pa(new RepairerConfigMovieComposingMovieTitleDuration());
    }

    public boolean ya() {
        if (zj0.h0.na(this, false, 1, null)) {
            return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigMovieComposingCaptionPanelEnable()) == 1;
        }
        return false;
    }
}

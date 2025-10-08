package ii3;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public class p0 extends e {
    public final long A;
    public final int B;
    public com.tencent.mm.plugin.mmsight.segment.i C;
    public com.tencent.mm.plugin.mmsight.segment.j D;

    /* renamed from: y */
    public final String f270394y;

    /* renamed from: z */
    public final long f270395z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(c65.b lifeCycleKeeper, String videoPath, long j16, long j17, int i16) {
        super(lifeCycleKeeper, videoPath);
        kotlin.jvm.internal.o.g(lifeCycleKeeper, "lifeCycleKeeper");
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        this.f270394y = videoPath;
        this.f270395z = j16;
        this.A = j17;
        this.B = 1000;
        this.f270326j = i16;
    }

    @Override // ii3.e
    public boolean i() {
        return true;
    }

    @Override // ii3.e
    public Bitmap j(int i16) {
        m2.j(this.f270321e, "nextBitmap:" + this.f270323g[i16], null);
        com.tencent.mm.plugin.mmsight.segment.j jVar = this.D;
        Bitmap frameAtTime = jVar != null ? jVar.getFrameAtTime(this.f270323g[i16]) : null;
        if (frameAtTime != null) {
            return frameAtTime;
        }
        int i17 = this.f270330n;
        int i18 = this.f270331o;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        arrayList.add(Integer.valueOf(i17));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/model/audio/GetVideoRecommendAudioTask", "nextBitmap", "(I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/recordvideo/model/audio/GetVideoRecommendAudioTask", "nextBitmap", "(I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.d(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    @Override // ii3.e
    public void k() {
        com.tencent.mm.plugin.mmsight.segment.i iVar = this.C;
        if (iVar != null) {
            iVar.c(this.D);
        }
        com.tencent.mm.plugin.mmsight.segment.i iVar2 = this.C;
        if (iVar2 != null) {
            iVar2.b();
        }
    }

    @Override // ii3.e
    public void m() {
        int i16;
        p0 p0Var = this;
        String str = p0Var.f270394y;
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
        int iO = bVarC != null ? bVarC.f152630a : 0;
        if (iO <= 0) {
            try {
                fo.d dVar = new fo.d();
                dVar.setDataSource(str);
                iO = x8.O(dVar.extractMetadata(9), 0);
            } catch (Exception unused) {
            }
        }
        String str2 = p0Var.f270321e;
        if (iO <= 0) {
            m2.s(str2, "get video duration error! file exit: " + w6.k(str), null);
        }
        p0Var.C = new com.tencent.mm.plugin.mmsight.segment.i(3, new o0(p0Var));
        long j16 = p0Var.f270395z;
        if (j16 < 0) {
            j16 = 0;
        }
        long j17 = p0Var.A;
        if (j17 < 0) {
            j17 = iO;
        }
        long j18 = j17 - j16;
        if (j18 > 0) {
            long j19 = 100;
            p0Var = this;
            p0Var.f270323g = new int[]{(int) (j16 + j19), (int) (j18 / 2), (int) (j17 - j19)};
            i16 = iO;
        } else {
            i16 = iO;
            if (i16 > 300) {
                p0Var.f270323g = new int[]{100, i16 / 2, i16 - 100};
            }
        }
        int i17 = p0Var.f270326j;
        ei3.v vVar = ei3.v.f221696d;
        if (i17 == 10) {
            p0Var.f270325i = j17;
        } else {
            p0Var.f270325i = i16;
        }
        m2.j(str2, "videoDuration:" + i16 + ", start:" + j16 + ", end:" + j17, null);
        try {
            int i18 = p0Var.f270330n;
            int i19 = p0Var.f270331o;
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i19));
            arrayList.add(Integer.valueOf(i18));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/model/audio/GetVideoRecommendAudioTask", "onPrepareImageData", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/recordvideo/model/audio/GetVideoRecommendAudioTask", "onPrepareImageData", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
            com.tencent.mm.plugin.mmsight.segment.i iVar = p0Var.C;
            com.tencent.mm.plugin.mmsight.segment.j jVarA = iVar != null ? iVar.a() : null;
            p0Var.D = jVarA;
            if (jVarA != null) {
                jVarA.reuseBitmap(bitmapCreateBitmap);
            }
        } catch (Exception e16) {
            m2.n(str2, e16, "processImageData error", new Object[0]);
        }
    }
}

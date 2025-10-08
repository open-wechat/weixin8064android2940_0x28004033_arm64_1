package ii3;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes12.dex */
public class l0 extends e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(c65.b lifeCycleKeeper, int i16) {
        super(lifeCycleKeeper, null);
        kotlin.jvm.internal.o.g(lifeCycleKeeper, "lifeCycleKeeper");
        this.f270326j = i16;
    }

    @Override // ii3.e
    public void b() {
    }

    @Override // ii3.e
    public void g(com.tencent.mm.protobuf.g gVar, boolean z16) {
        m2.j(this.f270321e, "getMusicListResultCgi", null);
        a0 a0Var = new a0(0.0f, 0.0f, this.f270324h, null, 0L, this.f270326j, this.f270329m, gVar, d(), 24, null);
        a0Var.f66560i = true;
        a0Var.j().m(this.f270317a).s(new k0(this));
    }

    @Override // ii3.e
    public boolean i() {
        return false;
    }

    @Override // ii3.e
    public Bitmap j(int i16) {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        arrayList.add(0);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/model/audio/GetRecordRecommendAudioTask", "nextBitmap", "(I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/recordvideo/model/audio/GetRecordRecommendAudioTask", "nextBitmap", "(I)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    @Override // ii3.e
    public void k() {
    }

    @Override // ii3.e
    public void m() {
    }
}

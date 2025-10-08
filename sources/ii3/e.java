package ii3;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import js0.q7;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import rg0.j1;
import wq4.bm6;

/* loaded from: classes12.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public final c65.b f270317a;

    /* renamed from: b, reason: collision with root package name */
    public final String f270318b;

    /* renamed from: c, reason: collision with root package name */
    public final int f270319c;

    /* renamed from: d, reason: collision with root package name */
    public final int f270320d;

    /* renamed from: e, reason: collision with root package name */
    public final String f270321e;

    /* renamed from: f, reason: collision with root package name */
    public final LinkedList f270322f;

    /* renamed from: g, reason: collision with root package name */
    public int[] f270323g;

    /* renamed from: h, reason: collision with root package name */
    public long f270324h;

    /* renamed from: i, reason: collision with root package name */
    public long f270325i;

    /* renamed from: j, reason: collision with root package name */
    public int f270326j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f270327k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f270328l;

    /* renamed from: m, reason: collision with root package name */
    public int f270329m;

    /* renamed from: n, reason: collision with root package name */
    public int f270330n;

    /* renamed from: o, reason: collision with root package name */
    public int f270331o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f270332p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f270333q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f270334r;

    /* renamed from: s, reason: collision with root package name */
    public q2 f270335s;

    /* renamed from: t, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f270336t;

    /* renamed from: u, reason: collision with root package name */
    public bm6 f270337u;

    /* renamed from: v, reason: collision with root package name */
    public final d f270338v;

    /* renamed from: w, reason: collision with root package name */
    public di5.l f270339w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f270340x;

    public e(c65.b lifeCycleKeeper, String str) {
        kotlin.jvm.internal.o.g(lifeCycleKeeper, "lifeCycleKeeper");
        this.f270317a = lifeCycleKeeper;
        this.f270318b = str;
        boolean zNa = true;
        this.f270319c = 1;
        this.f270320d = 2;
        this.f270321e = "MicroMsg.AbsGetRecommendAudioTask";
        this.f270322f = new LinkedList();
        this.f270323g = new int[0];
        this.f270329m = 10;
        this.f270330n = 299;
        this.f270331o = 299;
        this.f270334r = oh5.h.a(new c(this));
        this.f270336t = kotlinx.coroutines.y0.a(p1.f293216c.plus(r3.a(null, 1, null)));
        int i16 = hi3.p.f261969a;
        q3 q3VarD = j1.e().d();
        kotlin.jvm.internal.o.f(q3VarD, "getWorkerHandler(...)");
        this.f270338v = new d(this, q3VarD.getLooper());
        int i17 = v55.c1.f378898a.i(v55.y.RepairerConfig_Media_MediaAudioUseMaasClassifier_Int, 0);
        if (i17 == 0) {
            zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_audio_edit_use_mass_classifier_07, false);
        } else if (i17 != 1) {
            zNa = false;
        }
        this.f270332p = zNa;
        ((q7) ((zj0.n0) bv4.n0.c(zj0.n0.class))).getClass();
        boolean zA = as0.b.f8844a.a();
        this.f270333q = zA;
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_story_music_story_thumb_size, 299);
        this.f270330n = iSa;
        this.f270331o = iSa;
        m2.j("MicroMsg.AbsGetRecommendAudioTask", "AbsGetRecommendAudioTask thumbWidth " + this.f270330n + " thumbHeight " + this.f270331o + " thumbTarget " + iSa + " isUseMaasClassifier" + zNa + " isMaasSupport:" + zA + " isTaskUseMaasClassifier:" + i(), null);
    }

    public void b() {
        this.f270338v.obtainMessage(0).sendToTarget();
    }

    public final void c() {
        this.f270327k = true;
        if (d()) {
            m2.j(this.f270321e, "destroy", null);
            q2 q2Var = this.f270335s;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            ((q) ((oh5.n) this.f270334r).getValue()).a();
        }
    }

    public final boolean d() {
        return this.f270332p && i() && this.f270333q;
    }

    public q e() {
        return new q();
    }

    public final int f(Bitmap bitmap, int i16, int i17, long j16) throws IOException {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        boolean zD = d();
        String str = this.f270321e;
        if (zD) {
            m2.j(str, "use maasClassifier", null);
            ((q) ((oh5.n) this.f270334r).getValue()).b(bitmap, i16, i17, j16);
            return bitmap.getByteCount();
        }
        byte[] bArrB = com.tencent.mm.sdk.platformtools.x.b(bitmap, 50);
        m2.j(str, "no use massClassifier", null);
        com.tencent.mm.protobuf.g gVar = new com.tencent.mm.protobuf.g(bArrB);
        this.f270322f.add(gVar);
        return gVar.f181696a.length;
    }

    public void g(com.tencent.mm.protobuf.g gVar, boolean z16) {
        m2.j(this.f270321e, "getMusicListResultCgi", null);
        y yVar = new y(this.f270322f, 0.0f, 0.0f, this.f270324h, this.f270325i, this.f270326j, this.f270329m, gVar, d());
        yVar.f66560i = true;
        yVar.j().m(this.f270317a).s(new b(this));
    }

    public final void h() {
        if (d()) {
            m2.j(this.f270321e, APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
            ((q) ((oh5.n) this.f270334r).getValue()).e();
            this.f270331o = 224;
            this.f270330n = 224;
        }
    }

    public abstract boolean i();

    public abstract Bitmap j(int i16);

    public abstract void k();

    public final void l(boolean z16) {
        m2.j(this.f270321e, "onLoadData: " + this.f270340x + ' ' + this.f270327k, null);
        if (this.f270340x || this.f270327k) {
            return;
        }
        this.f270340x = true;
        if (d()) {
            this.f270335s = kotlinx.coroutines.l.d(this.f270336t, null, null, new a(this, z16, null), 3, null);
        } else {
            g(null, z16);
        }
    }

    public abstract void m();

    public void n() {
        boolean z16;
        int i16;
        boolean zD = d();
        String str = this.f270321e;
        LinkedList linkedList = this.f270322f;
        int i17 = 2;
        int i18 = 0;
        int i19 = 1;
        if (zD) {
            int i26 = this.f270330n;
            int i27 = this.f270331o;
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i27));
            arrayList.add(Integer.valueOf(i26));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/model/audio/AbsGetRecommendAudioTask", "processImageDataInMaas", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/recordvideo/model/audio/AbsGetRecommendAudioTask", "processImageDataInMaas", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
            linkedList.clear();
            int[] iArr = this.f270323g;
            int length = iArr.length;
            int i28 = 0;
            int i29 = 0;
            while (i29 < length) {
                int i36 = iArr[i29];
                Bitmap bitmapJ = j(i28);
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                kotlin.jvm.internal.o.d(bitmapJ);
                canvas.drawBitmap(bitmapJ, (Rect) null, new Rect(0, 0, this.f270330n, this.f270331o), (Paint) null);
                f(bitmapJ, this.f270330n, this.f270331o, this.f270323g[i28]);
                i29++;
                i28++;
            }
            m2.j(str, "imageData size thumbWidth:" + this.f270330n + " thumbHeight:" + this.f270331o, null);
            return;
        }
        while (true) {
            int i37 = this.f270331o;
            if (i37 <= 0 || (i16 = this.f270330n) <= 0) {
                break;
            }
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(config2);
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i37));
            arrayList2.add(Integer.valueOf(i16));
            Object obj2 = new Object();
            Collections.reverse(arrayList2);
            ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/model/audio/AbsGetRecommendAudioTask", "processImageDataInOriginal", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(((Integer) arrayList2.get(i18)).intValue(), ((Integer) arrayList2.get(i19)).intValue(), (Bitmap.Config) arrayList2.get(i17));
            ie0.a.e(obj2, bitmapCreateBitmap2, "com/tencent/mm/plugin/recordvideo/model/audio/AbsGetRecommendAudioTask", "processImageDataInOriginal", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            kotlin.jvm.internal.o.f(bitmapCreateBitmap2, "createBitmap(...)");
            linkedList.clear();
            int[] iArr2 = this.f270323g;
            int length2 = iArr2.length;
            int i38 = i18;
            int iF = i38;
            int i39 = iF;
            while (i39 < length2) {
                int i46 = iArr2[i39];
                Bitmap bitmapJ2 = j(i38);
                Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
                kotlin.jvm.internal.o.d(bitmapJ2);
                canvas2.drawBitmap(bitmapJ2, (Rect) null, new Rect(i18, i18, this.f270330n, this.f270331o), (Paint) null);
                iF += f(bitmapJ2, this.f270330n, this.f270331o, this.f270323g[i38]);
                i39++;
                bitmapCreateBitmap2 = bitmapCreateBitmap2;
                i38++;
                length2 = length2;
                i18 = 0;
            }
            int i47 = iF;
            m2.j(str, "imageData size:" + i47 + " thumbWidth:" + this.f270330n + " thumbHeight:" + this.f270331o, null);
            this.f270330n = this.f270330n / 2;
            this.f270331o = this.f270331o / 2;
            if (i47 <= 102400) {
                z16 = true;
                break;
            } else {
                i17 = 2;
                i18 = 0;
                i19 = 1;
            }
        }
        m2.j(str, "get image data fail!", null);
        z16 = false;
        if (z16) {
            return;
        }
        linkedList.clear();
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(config3);
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(299);
        arrayList3.add(299);
        Object obj3 = new Object();
        Collections.reverse(arrayList3);
        ie0.a.d(obj3, arrayList3.toArray(), "com/tencent/mm/plugin/recordvideo/model/audio/AbsGetRecommendAudioTask", "processImageDataInOriginal", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap3 = Bitmap.createBitmap(((Integer) arrayList3.get(0)).intValue(), ((Integer) arrayList3.get(1)).intValue(), (Bitmap.Config) arrayList3.get(2));
        ie0.a.e(obj3, bitmapCreateBitmap3, "com/tencent/mm/plugin/recordvideo/model/audio/AbsGetRecommendAudioTask", "processImageDataInOriginal", "()V", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap3, "createBitmap(...)");
        int length3 = this.f270323g.length;
        int iF2 = 0;
        for (int i48 = 0; i48 < length3; i48++) {
            iF2 += f(bitmapCreateBitmap3, 299, 299, r8[i48]);
        }
        m2.j(str, "backup imageData size:" + iF2, null);
    }
}

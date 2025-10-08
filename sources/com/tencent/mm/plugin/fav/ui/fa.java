package com.tencent.mm.plugin.fav.ui;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.BitmapRegionDecoder;
import android.graphics.Rect;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MMTrimMemoryEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.gk;
import com.tencent.tavkit.component.TAVPlayer;
import java.lang.ref.WeakReference;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import wq4.al0;
import wq4.em0;
import wq4.hl0;
import wq4.jl0;
import wq4.lm0;
import wq4.rh4;
import wq4.sl0;
import wq4.sm2;
import wq4.tl0;
import wq4.um2;
import wq4.wk0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class fa {

    /* renamed from: e */
    public static final Map f95257e = new HashMap();

    /* renamed from: f */
    public static final rj.j f95258f = new mn0.h(10, fa.class);

    /* renamed from: g */
    public static final rj.j f95259g = new mn0.h(20, fa.class);

    /* renamed from: a */
    public Context f95260a;

    /* renamed from: b */
    public s20.h f95261b;

    /* renamed from: c */
    public HashMap f95262c = new HashMap();

    /* renamed from: d */
    public HashMap f95263d = new HashMap();

    public fa(Context context, int i16) {
        new IListener<MMTrimMemoryEvent>(this) { // from class: com.tencent.mm.plugin.fav.ui.FavoriteImageServer$MMTrimMemoryEventListener

            /* renamed from: d, reason: collision with root package name */
            public final WeakReference f94889d;

            {
                super(com.tencent.mm.app.b0.f50648d);
                this.f94889d = new WeakReference(this);
                this.__eventId = 708811463;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                fa faVar = (fa) this.f94889d.get();
                if (faVar == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteImageServer", "received MMTrimMemoryEvent: FavoriteImageServer was gone", null);
                    dead();
                } else if (pg.a.g(iw1.d0.clicfg_matrix_trim_memory_favoriteimageserver_v2, false)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavoriteImageServer", "received MMTrimMemoryEvent: FavoriteImageServer", null);
                    HashMap map = faVar.f95262c;
                    if (map != null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavoriteImageServer", "received MMTrimMemoryEvent: clear [attachImgPathCache][%s]", Integer.valueOf(map.size()));
                        faVar.f95262c.clear();
                    }
                    HashMap map2 = faVar.f95263d;
                    if (map2 != null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavoriteImageServer", "received MMTrimMemoryEvent: clear [attachThumbPathCache][%s]", Integer.valueOf(map2.size()));
                        faVar.f95263d.clear();
                    }
                }
                return false;
            }
        }.alive();
        this.f95260a = context;
        s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
        i16 = i16 <= 0 ? 24 : i16;
        ga gaVar = new ga(this);
        ((r20.e) fVar).getClass();
        this.f95261b = new com.tencent.mm.pluginsdk.ui.tools.i4(i16, gaVar);
    }

    public static void d(final ImageView imageView, int i16, final zk0 zk0Var, final vz1.d2 d2Var, final boolean z16, final int i17, final int i18) throws NoSuchAlgorithmException {
        if (zk0Var.T == null) {
            imageView.setImageResource(i16);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteImageServer", "dataId is null favId:%s localId:%s", Integer.valueOf(d2Var.field_id), Long.valueOf(d2Var.field_localId));
            return;
        }
        String strX = vz1.o1.x(zk0Var);
        Bitmap bitmapJ = com.tencent.mm.vfs.w6.k(strX) ? j(strX, i17, i18, true) : null;
        final String strU = vz1.o1.U(zk0Var);
        if ((bitmapJ == null || bitmapJ.isRecycled()) && com.tencent.mm.vfs.w6.k(strU)) {
            bitmapJ = j(strU, i17, i18, true);
        }
        if (bitmapJ != null && !bitmapJ.isRecycled()) {
            imageView.setImageBitmap(bitmapJ);
            return;
        }
        imageView.setImageResource(i16);
        imageView.setTag(strU);
        ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.plugin.fav.ui.fa$$b
            @Override // java.lang.Runnable
            public final void run() {
                String str = strU;
                int i19 = i17;
                int i26 = i18;
                boolean z17 = z16;
                vz1.d2 d2Var2 = d2Var;
                zk0 zk0Var2 = zk0Var;
                final ImageView imageView2 = imageView;
                final Bitmap bitmapJ2 = fa.j(str, i19, i26, false);
                if (bitmapJ2 == null) {
                    if (z17 || fa.k(str)) {
                        vz1.o1.r0(d2Var2, zk0Var2, true);
                        return;
                    }
                    return;
                }
                String str2 = (String) imageView2.getTag();
                if (str2 == null || !str2.equals(str)) {
                    return;
                }
                ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.fav.ui.fa$$h
                    @Override // java.lang.Runnable
                    public final void run() {
                        imageView2.setImageBitmap(bitmapJ2);
                    }
                });
            }
        }, "FavImageServer");
    }

    public static Bitmap g(final zk0 zk0Var, final vz1.d2 d2Var, final boolean z16) throws NoSuchAlgorithmException {
        if (eo.i.b()) {
            if (zk0Var.T == null) {
                return null;
            }
            Bitmap bitmapH = h(zk0Var, false, false);
            if (bitmapH == null) {
                final String strX = vz1.o1.x(zk0Var);
                ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.plugin.fav.ui.fa$$d
                    @Override // java.lang.Runnable
                    public final void run() {
                        StringBuilder sb6 = new StringBuilder("forceDownload = ");
                        boolean z17 = z16;
                        sb6.append(z17);
                        sb6.append(", needRestartCdnDownload = ");
                        String str = strX;
                        sb6.append(fa.k(str));
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteImageServer", sb6.toString(), null);
                        if (z17 || fa.k(str)) {
                            vz1.o1.p0(d2Var, zk0Var, z17);
                        }
                    }
                }, "FavImageServer");
            }
            return bitmapH;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavoriteImageServer", "[getBigImg] sdcardAvail = false, bigImg return nosdcard_chatting_bg", null);
        Resources resources = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(R.drawable.bkr));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavoriteImageServer", "getBigImg", "(Lcom/tencent/mm/protocal/protobuf/FavDataItem;Lcom/tencent/mm/plugin/fav/api/FavItemInfo;Z)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/fav/ui/FavoriteImageServer", "getBigImg", "(Lcom/tencent/mm/protocal/protobuf/FavDataItem;Lcom/tencent/mm/plugin/fav/api/FavItemInfo;Z)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        return bitmapDecodeResource;
    }

    public static Bitmap h(zk0 zk0Var, boolean z16, boolean z17) {
        String strU = z16 ? vz1.o1.U(zk0Var) : vz1.o1.x(zk0Var);
        if (com.tencent.mm.vfs.w6.k(strU)) {
            return o1.c(strU, TAVPlayer.VIDEO_PLAYER_HEIGHT, TAVPlayer.VIDEO_PLAYER_HEIGHT, z17);
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavoriteImageServer", "getBitmap file not exist %s", strU);
        return null;
    }

    public static Bitmap i(final zk0 zk0Var, final vz1.d2 d2Var) {
        if (eo.i.b()) {
            if (vz1.o1.T(zk0Var.T) == null) {
                return null;
            }
            Bitmap bitmapH = h(zk0Var, true, false);
            if (bitmapH == null) {
                final String strU = vz1.o1.U(zk0Var);
                ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.plugin.fav.ui.fa$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (fa.k(strU)) {
                            vz1.o1.r0(d2Var, zk0Var, true);
                        }
                    }
                }, "FavImageServer");
            }
            return bitmapH;
        }
        Resources resources = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(R.drawable.bkr));
        arrayList.add(resources);
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavoriteImageServer", "getThumb", "(Lcom/tencent/mm/protocal/protobuf/FavDataItem;Lcom/tencent/mm/plugin/fav/api/FavItemInfo;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
        ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/fav/ui/FavoriteImageServer", "getThumb", "(Lcom/tencent/mm/protocal/protobuf/FavDataItem;Lcom/tencent/mm/plugin/fav/api/FavItemInfo;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
        return bitmapDecodeResource;
    }

    public static Bitmap j(String str, int i16, int i17, boolean z16) {
        boolean z17;
        Bitmap bitmapF;
        String strA = str;
        if (!com.tencent.mm.vfs.w6.k(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavoriteImageServer", "file not exist %s", str);
            return null;
        }
        rj.j jVar = f95259g;
        Bitmap bitmapS0 = (Bitmap) ((mn0.h) jVar).get(strA);
        if (bitmapS0 != null && z16) {
            return bitmapS0;
        }
        try {
            if (com.tencent.mm.sdk.platformtools.y1.g(str)) {
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                strA = com.tencent.mm.modelimage.c2.ya().d1(strA);
            }
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            com.tencent.mm.sdk.platformtools.x.F(strA, options);
            int i18 = options.outWidth;
            int i19 = options.outHeight;
            int iA = com.tencent.mm.sdk.platformtools.l.a(strA);
            if (iA == 90 || iA == 270) {
                z17 = true;
                i19 = i18;
                i18 = i19;
            } else {
                z17 = false;
            }
            options.inSampleSize = 1;
            while (true) {
                int i26 = options.inSampleSize;
                if (i19 / i26 <= i17 || i18 / i26 <= i16) {
                    break;
                }
                options.inSampleSize = i26 + 1;
            }
            int i27 = (i17 * i18) / i16;
            if (i27 <= 0 || i19 <= i27) {
                options.inJustDecodeBounds = false;
                bitmapF = com.tencent.mm.sdk.platformtools.x.F(strA, options);
            } else {
                Rect rect = new Rect();
                rect.top = 0;
                rect.left = 0;
                if (z17) {
                    rect.right = i27;
                    rect.bottom = i18;
                } else {
                    rect.right = i18;
                    rect.bottom = i27;
                }
                strA = rj.w.a(strA, false);
                BitmapRegionDecoder bitmapRegionDecoderNewInstance = BitmapRegionDecoder.newInstance(strA, true);
                options.inJustDecodeBounds = false;
                ArrayList arrayList = new ArrayList();
                arrayList.add(options);
                arrayList.add(rect);
                Collections.reverse(arrayList);
                ie0.a.d(bitmapRegionDecoderNewInstance, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavoriteImageServer", "getTopRegionBitmap", "(Ljava/lang/String;IIZ)Landroid/graphics/Bitmap;", "android/graphics/BitmapRegionDecoder_EXEC_", "decodeRegion", "(Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                bitmapF = bitmapRegionDecoderNewInstance.decodeRegion((Rect) arrayList.get(0), (BitmapFactory.Options) arrayList.get(1));
                ie0.a.e(bitmapRegionDecoderNewInstance, bitmapF, "com/tencent/mm/plugin/fav/ui/FavoriteImageServer", "getTopRegionBitmap", "(Ljava/lang/String;IIZ)Landroid/graphics/Bitmap;", "android/graphics/BitmapRegionDecoder_EXEC_", "decodeRegion", "(Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            }
            bitmapS0 = bitmapF;
            if (bitmapS0 != null && z17) {
                bitmapS0 = com.tencent.mm.sdk.platformtools.x.s0(bitmapS0, iA);
            }
            if (bitmapS0 != null) {
                bitmapS0.getWidth();
                bitmapS0.getHeight();
                ((mn0.h) jVar).put(strA, bitmapS0);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavoriteImageServer", "decode bm fail!", null);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FavoriteImageServer", th6, "getTopRegionBitmap", new Object[0]);
        }
        return bitmapS0;
    }

    public static boolean k(String str) {
        com.tencent.mm.vfs.z7 z7VarA = com.tencent.mm.vfs.z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = com.tencent.mm.vfs.e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new com.tencent.mm.vfs.z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        if (!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b)) {
            return false;
        }
        Map map = f95257e;
        eo.j jVar = (eo.j) ((HashMap) map).get(str);
        if (jVar == null) {
            ((HashMap) map).put(str, new eo.j());
            return true;
        }
        if (jVar.a() <= 30000) {
            return false;
        }
        jVar.b();
        return true;
    }

    public void a(ImageView imageView, zk0 zk0Var, vz1.d2 d2Var, int i16, int i17, int i18) throws Throwable {
        lm0 lm0Var;
        String strB;
        um2 um2Var;
        if (imageView == null) {
            return;
        }
        if (!eo.i.b()) {
            imageView.setImageResource(R.drawable.bkr);
            return;
        }
        if (d2Var == null || zk0Var == null) {
            imageView.setImageDrawable(is4.a.i(this.f95260a, i16));
            return;
        }
        int i19 = zk0Var.I;
        if (i19 != 4) {
            if (i19 == 5) {
                al0 al0Var = zk0Var.A1;
                boolean z16 = false;
                if (al0Var != null) {
                    lm0Var = al0Var.f394862f;
                    jl0 jl0Var = al0Var.f394876w;
                    if (jl0Var != null && jl0Var.f402503d == 5) {
                        z16 = true;
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavoriteImageServer", "webpage: get data proto item null, dataid[%s], infoid[%d, %d]", zk0Var.T, Long.valueOf(d2Var.field_localId), Integer.valueOf(d2Var.field_id));
                    lm0Var = null;
                }
                String str = lm0Var != null ? lm0Var.f404224m : null;
                if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    str = zk0Var.G;
                }
                if (z16) {
                    ((xt.k) ((yt.r2) bv4.n0.c(yt.r2.class))).getClass();
                    strB = vj.c.b(str, 4, true);
                } else {
                    strB = str;
                }
                b(imageView, zk0Var, d2Var, strB, i16, i17, i18);
                return;
            }
            if (i19 != 7) {
                if (i19 == 19) {
                    al0 al0Var2 = zk0Var.A1;
                    if (al0Var2 == null) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavoriteImageServer", "app brand: get data proto item null, dataid[%s], infoid[%d, %d]", zk0Var.T, Long.valueOf(d2Var.field_localId), Integer.valueOf(d2Var.field_id));
                        return;
                    }
                    wk0 wk0Var = al0Var2.f394875v;
                    if (wk0Var != null) {
                        ((com.tencent.mm.pluginsdk.ui.tools.i4) this.f95261b).a(imageView, null, wk0Var.f413503g, i16, i17, i18);
                        return;
                    }
                    return;
                }
                if (i19 == 22) {
                    al0 al0Var3 = zk0Var.A1;
                    if (al0Var3 == null || (um2Var = al0Var3.f394878y) == null || com.tencent.mm.sdk.platformtools.x8.L0(um2Var.getList(7)) || com.tencent.mm.sdk.platformtools.x8.K0(((sm2) zk0Var.A1.f394878y.getList(7).getFirst()).getString(2))) {
                        imageView.setImageDrawable(gk.e(imageView.getContext(), R.raw.icons_outlined_finder_icon, imageView.getContext().getResources().getColor(R.color.a7)));
                        return;
                    } else {
                        ((com.tencent.mm.pluginsdk.ui.tools.i4) this.f95261b).a(imageView, null, ((sm2) zk0Var.A1.f394878y.getList(7).getFirst()).getString(2), i16, i17, i18);
                        return;
                    }
                }
                if (i19 != 29) {
                    if (i19 == 36) {
                        b(imageView, zk0Var, d2Var, zk0Var.G, i16, i17, i18);
                        return;
                    }
                    if (i19 == 10) {
                        al0 al0Var4 = zk0Var.A1;
                        if (al0Var4 == null) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavoriteImageServer", "good: get data proto item null, dataid[%s], infoid[%d, %d]", zk0Var.T, Long.valueOf(d2Var.field_localId), Integer.valueOf(d2Var.field_id));
                            return;
                        }
                        sl0 sl0Var = al0Var4.f394863g;
                        if (sl0Var != null) {
                            ((com.tencent.mm.pluginsdk.ui.tools.i4) this.f95261b).a(imageView, null, sl0Var.f409987h, i16, i17, i18);
                            return;
                        }
                        return;
                    }
                    if (i19 == 11) {
                        al0 al0Var5 = zk0Var.A1;
                        if (al0Var5 == null) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavoriteImageServer", "product: get data proto item null, dataid[%s], infoid[%d, %d]", zk0Var.T, Long.valueOf(d2Var.field_localId), Integer.valueOf(d2Var.field_id));
                            return;
                        }
                        sl0 sl0Var2 = al0Var5.f394863g;
                        if (sl0Var2 != null) {
                            ((com.tencent.mm.pluginsdk.ui.tools.i4) this.f95261b).a(imageView, null, sl0Var2.f409987h, i16, i17, i18);
                            return;
                        }
                        return;
                    }
                    if (i19 == 14) {
                        al0 al0Var6 = zk0Var.A1;
                        if (al0Var6 == null) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavoriteImageServer", "tv: get data proto item null, dataid[%s], infoid[%d, %d]", zk0Var.T, Long.valueOf(d2Var.field_localId), Integer.valueOf(d2Var.field_id));
                            return;
                        }
                        em0 em0Var = al0Var6.f394864h;
                        if (em0Var != null) {
                            ((com.tencent.mm.pluginsdk.ui.tools.i4) this.f95261b).a(imageView, null, em0Var.f398292h, i16, i17, i18);
                            return;
                        }
                        return;
                    }
                    if (i19 != 15) {
                        if (i19 != 32 && i19 != 33) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavoriteImageServer", "attach thumb, pass type is %d", Integer.valueOf(d2Var.field_type));
                            return;
                        }
                    }
                }
            }
            b(imageView, zk0Var, d2Var, zk0Var.G, i16, i17, i18);
            return;
        }
        b(imageView, zk0Var, d2Var, zk0Var.G, i16, i17, i18);
    }

    public String b(ImageView imageView, final zk0 zk0Var, final vz1.d2 d2Var, String str, int i16, int i17, int i18) throws Throwable {
        String[] strArr;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteImageServer", "attachThumb hashCode:%s url:%s", Integer.valueOf(imageView.hashCode()), str);
        String strT = vz1.o1.T(zk0Var.T);
        if (zk0Var.T != null) {
            String[] strArr2 = (String[]) this.f95263d.get(strT);
            if (strArr2 == null) {
                strArr2 = new String[]{vz1.o1.U(zk0Var)};
                this.f95263d.put(strT, strArr2);
            }
            strArr = strArr2;
        } else {
            strArr = null;
        }
        ((com.tencent.mm.pluginsdk.ui.tools.i4) this.f95261b).a(imageView, strArr, str, i16, i17, i18);
        if (strArr == null || strArr.length <= 0) {
            return null;
        }
        final String str2 = strArr[0];
        ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.plugin.fav.ui.fa$$g
            @Override // java.lang.Runnable
            public final void run() {
                if (fa.k(str2)) {
                    vz1.o1.r0(d2Var, zk0Var, true);
                }
            }
        }, "FavImageServer");
        return strArr[0];
    }

    public void c(ImageView imageView, zk0 zk0Var, vz1.d2 d2Var, int i16, int i17, int i18) throws Throwable {
        String strB;
        String strB2;
        rh4 rh4Var;
        int i19;
        if (imageView == null) {
            return;
        }
        if (!eo.i.b()) {
            imageView.setImageResource(R.drawable.bkr);
            return;
        }
        if (d2Var == null) {
            return;
        }
        if (d2Var.field_favProto == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavoriteImageServer", "attachThumb: failed favProto error", null);
            return;
        }
        boolean z16 = false;
        imageView.setVisibility(0);
        int i26 = d2Var.field_type;
        if (i26 != 4) {
            if (i26 == 5) {
                tl0 tl0Var = d2Var.field_favProto;
                jl0 jl0Var = tl0Var.K;
                if (jl0Var != null && jl0Var.f402503d == 5) {
                    z16 = true;
                }
                lm0 lm0Var = tl0Var.f410842m;
                if (zk0Var != null) {
                    String str = lm0Var != null ? lm0Var.f404224m : null;
                    if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                        str = zk0Var.G;
                    }
                    if (z16) {
                        ((xt.k) ((yt.r2) bv4.n0.c(yt.r2.class))).getClass();
                        strB = vj.c.b(str, 4, true);
                    } else {
                        strB = str;
                    }
                    b(imageView, zk0Var, d2Var, strB, i16, i17, i18);
                    return;
                }
                if (lm0Var != null) {
                    s20.h hVar = this.f95261b;
                    if (z16) {
                        yt.r2 r2Var = (yt.r2) bv4.n0.c(yt.r2.class);
                        String str2 = lm0Var.f404224m;
                        ((xt.k) r2Var).getClass();
                        strB2 = vj.c.b(str2, 4, true);
                    } else {
                        strB2 = lm0Var.f404224m;
                    }
                    ((com.tencent.mm.pluginsdk.ui.tools.i4) hVar).a(imageView, null, strB2, i16, i17, i18);
                    return;
                }
                return;
            }
            if (i26 != 7 && i26 != 21) {
                if (i26 == 24) {
                    hl0 hl0Var = d2Var.field_favProto.P;
                    if (hl0Var == null || com.tencent.mm.sdk.platformtools.x8.K0(hl0Var.f400866f) || !((i19 = hl0Var.f400868h) == 2 || i19 == 1)) {
                        imageView.setVisibility(8);
                        return;
                    } else {
                        ((com.tencent.mm.pluginsdk.ui.tools.i4) this.f95261b).a(imageView, null, hl0Var.f400866f, i16, i17, i18);
                        return;
                    }
                }
                if (i26 == 10 || i26 == 11) {
                    sl0 sl0Var = d2Var.field_favProto.f410854y;
                    if (sl0Var != null) {
                        ((com.tencent.mm.pluginsdk.ui.tools.i4) this.f95261b).a(imageView, null, sl0Var.f409987h, i16, i17, i18);
                        return;
                    }
                    return;
                }
                if (i26 == 15) {
                    em0 em0Var = d2Var.field_favProto.C;
                    if (em0Var != null) {
                        ((com.tencent.mm.pluginsdk.ui.tools.i4) this.f95261b).a(imageView, null, em0Var.f398292h, i16, i17, i18);
                        return;
                    }
                    return;
                }
                if (i26 != 16) {
                    if (i26 != 32) {
                        if (i26 != 33) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavoriteImageServer", "attach thumb, pass type is %d", Integer.valueOf(i26));
                            return;
                        }
                    }
                }
            }
            if (zk0Var != null) {
                String strB3 = b(imageView, zk0Var, d2Var, zk0Var.G, i16, i17, i18);
                al0 al0Var = zk0Var.A1;
                if (al0Var == null || (rh4Var = al0Var.C) == null) {
                    return;
                }
                rh4Var.set(13, strB3);
                return;
            }
            return;
        }
        if (zk0Var != null) {
            b(imageView, zk0Var, d2Var, zk0Var.G, i16, i17, i18);
        }
    }

    public void e(ImageView imageView, final zk0 zk0Var, final vz1.d2 d2Var, int i16, int i17, int i18) throws Throwable {
        String str;
        if (imageView == null) {
            return;
        }
        if (!eo.i.b()) {
            imageView.setImageResource(R.drawable.bkr);
            return;
        }
        if (zk0Var == null || d2Var == null || (str = zk0Var.T) == null) {
            return;
        }
        String[] strArr = null;
        if (str != null) {
            HashMap map = this.f95262c;
            if (map != null && !map.isEmpty()) {
                strArr = (String[]) this.f95262c.get(str);
            }
            if (strArr == null) {
                strArr = new String[]{vz1.o1.x(zk0Var), vz1.o1.U(zk0Var)};
                HashMap map2 = this.f95262c;
                if (map2 != null) {
                    map2.put(str, strArr);
                }
            }
        }
        String[] strArr2 = strArr;
        ((com.tencent.mm.pluginsdk.ui.tools.i4) this.f95261b).a(imageView, strArr2, null, i16, i17, i18);
        if (strArr2 == null || strArr2.length <= 0) {
            return;
        }
        final String str2 = strArr2[0];
        final String str3 = strArr2[1];
        ((rd5.t0) rd5.t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.plugin.fav.ui.fa$$c
            @Override // java.lang.Runnable
            public final void run() {
                String str4 = str2;
                boolean zK = fa.k(str4);
                vz1.d2 d2Var2 = d2Var;
                zk0 zk0Var2 = zk0Var;
                if (zK) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteImageServer", "attachVideoImg, needRestartCdnDownload, videoPath:%s", com.tencent.mm.vfs.w6.i(str4, false));
                    vz1.o1.p0(d2Var2, zk0Var2, false);
                }
                String str5 = str3;
                if (!com.tencent.mm.vfs.w6.k(str5)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteImageServer", "attachVideoImg, restartCdnThumbDownLoad, thumbPath:%s", com.tencent.mm.vfs.w6.i(str5, false));
                    vz1.o1.r0(d2Var2, zk0Var2, true);
                }
            }
        }, "FavImageServer");
    }

    public void f() {
        rj.j jVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteImageServer", "destory", null);
        com.tencent.mm.pluginsdk.ui.tools.i4 i4Var = (com.tencent.mm.pluginsdk.ui.tools.i4) this.f95261b;
        synchronized (i4Var.f181252b) {
            i4Var.f181255e.clear();
            i4Var.f181256f.clear();
            i4Var.f181255e = new HashMap();
            i4Var.f181256f = new HashMap();
        }
        this.f95262c.clear();
        this.f95263d.clear();
        ((com.tencent.mm.pluginsdk.ui.tools.i4) this.f95261b).b();
        this.f95260a = null;
        this.f95262c = null;
        this.f95263d = null;
        this.f95261b = null;
        if (!pg.a.g(iw1.d0.clicfg_fav_destory_recycle_bitmap_v2, true) || (jVar = f95258f) == null) {
            return;
        }
        ((on0.f) jVar).clear();
    }
}

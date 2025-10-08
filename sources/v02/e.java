package v02;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FavImageServiceEvent;
import com.tencent.mm.plugin.fav.o;
import com.tencent.mm.plugin.fav.ui.fa;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.l;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.vfs.w6;
import dl.u9;
import dl.v9;
import eo.i;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import mn0.h;
import rd5.t0;
import vz1.d2;
import vz1.g4;
import vz1.o1;
import wq4.zk0;

/* loaded from: classes7.dex */
public class e extends n {

    /* renamed from: d, reason: collision with root package name */
    public final u2 f377718d;

    /* renamed from: e, reason: collision with root package name */
    public fa f377719e;

    public e() {
        super(0);
        this.f377718d = new u2(10);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws Throwable {
        final d2 d2Var;
        fa faVar;
        d2 d2VarV;
        FavImageServiceEvent favImageServiceEvent = (FavImageServiceEvent) iEvent;
        u9 u9Var = favImageServiceEvent.f51584g;
        long j16 = u9Var.f214220c;
        Bitmap bitmapDecodeResource = null;
        if (j16 != 0) {
            if (u9Var.f214228k) {
                d2VarV = ((o) ((g4) n0.c(g4.class))).Ta().v(favImageServiceEvent.f51584g.f214220c);
                if (d2VarV != null) {
                    this.f377718d.put(Long.valueOf(favImageServiceEvent.f51584g.f214220c), d2VarV);
                }
            } else {
                d2VarV = (d2) this.f377718d.get(Long.valueOf(j16));
                if (d2VarV == null && (d2VarV = ((o) ((g4) n0.c(g4.class))).Ta().v(favImageServiceEvent.f51584g.f214220c)) != null) {
                    this.f377718d.put(Long.valueOf(favImageServiceEvent.f51584g.f214220c), d2VarV);
                }
            }
            d2Var = d2VarV;
        } else {
            d2Var = null;
        }
        u9 u9Var2 = favImageServiceEvent.f51584g;
        int i16 = u9Var2.f214218a;
        long j17 = u9Var2.f214220c;
        final boolean z16 = false;
        if (d2Var != null || i16 == 3 || i16 == 4) {
            if (i16 == 0) {
                favImageServiceEvent.f51585h.f214342a = fa.i(u9Var2.f214219b, d2Var);
            } else if (i16 == 1) {
                fa faVar2 = this.f377719e;
                if (faVar2 == null) {
                    m2.s("MicroMsg.FavImageServiceListener", "imageServer is null", null);
                } else {
                    faVar2.a(u9Var2.f214222e, u9Var2.f214219b, d2Var, u9Var2.f214223f, u9Var2.f214224g, u9Var2.f214225h);
                }
            } else if (i16 != 2) {
                if (i16 == 3) {
                    fa faVar3 = this.f377719e;
                    if (faVar3 != null) {
                        faVar3.f();
                    }
                    this.f377719e = new fa(favImageServiceEvent.f51584g.f214226i, 16);
                } else if (i16 == 4 && (faVar = this.f377719e) != null) {
                    faVar.f();
                    this.f377719e = null;
                }
            } else if (u9Var2.f214227j) {
                v9 v9Var = favImageServiceEvent.f51585h;
                zk0 zk0Var = u9Var2.f214219b;
                Map map = fa.f95257e;
                if (!i.b()) {
                    Resources resources = a3.f181960a.getResources();
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(R.drawable.bkr));
                    arrayList.add(resources);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/FavoriteImageServer", "getBigImgFromCache", "(Lcom/tencent/mm/protocal/protobuf/FavDataItem;Lcom/tencent/mm/plugin/fav/api/FavItemInfo;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
                    bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue());
                    ie0.a.e(obj, bitmapDecodeResource, "com/tencent/mm/plugin/fav/ui/FavoriteImageServer", "getBigImgFromCache", "(Lcom/tencent/mm/protocal/protobuf/FavDataItem;Lcom/tencent/mm/plugin/fav/api/FavItemInfo;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
                } else if (zk0Var.T != null) {
                    bitmapDecodeResource = fa.h(zk0Var, false, true);
                }
                v9Var.f214342a = bitmapDecodeResource;
            } else {
                v9 v9Var2 = favImageServiceEvent.f51585h;
                final zk0 zk0Var2 = u9Var2.f214219b;
                int i17 = u9Var2.f214221d;
                Map map2 = fa.f95257e;
                if (!i.b()) {
                    Resources resources2 = a3.f181960a.getResources();
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList2.add(Integer.valueOf(R.drawable.bkr));
                    arrayList2.add(resources2);
                    Object obj2 = new Object();
                    Collections.reverse(arrayList2);
                    ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/fav/ui/FavoriteImageServer", "getSuitableImg", "(Lcom/tencent/mm/protocal/protobuf/FavDataItem;Lcom/tencent/mm/plugin/fav/api/FavItemInfo;ZI)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
                    bitmapDecodeResource = BitmapFactory.decodeResource((Resources) arrayList2.get(0), ((Integer) arrayList2.get(1)).intValue());
                    ie0.a.e(obj2, bitmapDecodeResource, "com/tencent/mm/plugin/fav/ui/FavoriteImageServer", "getSuitableImg", "(Lcom/tencent/mm/protocal/protobuf/FavDataItem;Lcom/tencent/mm/plugin/fav/api/FavItemInfo;ZI)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;");
                } else if (zk0Var2.T != null) {
                    String strX = o1.x(zk0Var2);
                    if (w6.k(strX)) {
                        h hVar = (h) fa.f95258f;
                        Bitmap bitmap = (Bitmap) hVar.get(strX);
                        if (bitmap != null) {
                            bitmapDecodeResource = bitmap;
                        } else {
                            BitmapFactory.Options options = new BitmapFactory.Options();
                            options.inJustDecodeBounds = true;
                            Bitmap bitmapD = com.tencent.mm.graphics.e.d(strX, options);
                            if (bitmapD != null) {
                                m2.j("MicroMsg.FavoriteImageServer", "bitmap recycle %s", bitmapD);
                                bitmapD.recycle();
                            }
                            int i18 = options.outWidth;
                            int i19 = options.outHeight;
                            if (i18 > i17) {
                                i19 = (i19 * i17) / i18;
                            } else {
                                i17 = i18;
                            }
                            int iMax = Math.max(1, i17);
                            int iMax2 = Math.max(1, i19);
                            m2.s("MicroMsg.FavoriteImageServer", "fit long picture, beg %d*%d, after %d*%d", Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight), Integer.valueOf(iMax), Integer.valueOf(iMax2));
                            int iA = l.a(strX);
                            if (iA != 90 && iA != 270) {
                                iMax2 = iMax;
                                iMax = iMax2;
                            }
                            Bitmap bitmapO = x.O(strX, iMax, iMax2, false);
                            if (bitmapO == null) {
                                m2.e("MicroMsg.FavoriteImageServer", "getSuitableBmp fail, temBmp is null, filePath = " + strX, null);
                            } else {
                                Bitmap bitmapS0 = x.s0(bitmapO, iA);
                                hVar.put(strX, bitmapS0);
                                bitmapDecodeResource = bitmapS0;
                            }
                        }
                    } else {
                        m2.s("MicroMsg.FavoriteImageServer", "getBitmap file not exist %s", zk0Var2.T);
                    }
                    if (bitmapDecodeResource == null) {
                        final String strX2 = o1.x(zk0Var2);
                        ((t0) t0.f344539d).h(new Runnable() { // from class: com.tencent.mm.plugin.fav.ui.fa$$f
                            @Override // java.lang.Runnable
                            public final void run() {
                                boolean z17 = z16;
                                if (z17 || fa.k(strX2)) {
                                    vz1.o1.p0(d2Var, zk0Var2, z17);
                                }
                            }
                        }, "FavImageServer");
                    }
                }
                v9Var2.f214342a = bitmapDecodeResource;
            }
        }
        return false;
    }
}

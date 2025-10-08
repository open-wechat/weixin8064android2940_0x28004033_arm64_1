package t7;

import android.graphics.Bitmap;
import com.github.henryye.nativeiv.ImageDecodeConfig;
import com.github.henryye.nativeiv.bitmap.BitmapType;
import com.github.henryye.nativeiv.bitmap.IBitmap;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public class e implements u7.b {

    /* renamed from: a, reason: collision with root package name */
    public int f361930a = 2048;

    /* renamed from: b, reason: collision with root package name */
    public int f361931b = 2048;

    /* renamed from: c, reason: collision with root package name */
    public final i f361932c;

    /* renamed from: d, reason: collision with root package name */
    public BitmapType f361933d;

    /* renamed from: e, reason: collision with root package name */
    public u7.d f361934e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f361935f;

    public e() {
        i iVar = new i();
        this.f361932c = iVar;
        this.f361935f = false;
        ((HashMap) iVar.f361936a).put(BitmapType.Native, new com.github.henryye.nativeiv.comm.a());
    }

    public l a(i iVar, u7.a aVar) {
        return new l(iVar, aVar);
    }

    public void b(l lVar, String str, InputStream inputStream, ImageDecodeConfig imageDecodeConfig, v7.d dVar) {
        boolean z16;
        boolean z17;
        u7.c cVar;
        u7.c cVar2;
        long jAvailable;
        IBitmap iBitmapB;
        v7.c cVar3 = dVar.f379572a;
        u7.c cVar4 = u7.c.NATIVE_DECODE_ERROR;
        u7.c cVar5 = u7.c.OUT_OF_MEMORY;
        u7.c cVar6 = u7.c.IO_ERROR;
        u7.a aVar = lVar.f361942d;
        if (inputStream != null) {
            BitmapType bitmapType = lVar.f361939a;
            i iVar = lVar.f361943e;
            if (bitmapType != null) {
                int iHashCode = lVar.hashCode();
                BitmapType bitmapType2 = lVar.f361939a;
                Map map = (Map) iVar.f361937b.get(iHashCode);
                if (map == null || map.get(bitmapType2) == null) {
                    HashMap map2 = (HashMap) iVar.f361936a;
                    iBitmapB = map2.get(bitmapType2) != null ? ((v7.b) map2.get(bitmapType2)).b() : null;
                } else {
                    iBitmapB = ((v7.b) map.get(bitmapType2)).b();
                }
                lVar.f361940b = iBitmapB;
            } else {
                int iHashCode2 = lVar.hashCode();
                Bitmap.Config config = imageDecodeConfig.mConfig;
                Map map3 = (Map) iVar.f361937b.get(iHashCode2);
                IBitmap iBitmapA = map3 != null ? iVar.a(inputStream, config, cVar3, map3) : null;
                if (iBitmapA == null) {
                    iBitmapA = iVar.a(inputStream, config, cVar3, iVar.f361936a);
                }
                lVar.f361940b = iBitmapA;
            }
            try {
                lVar.f361940b.decodeInputStream(inputStream, imageDecodeConfig, cVar3);
                z17 = lVar.f361940b.provide() != null;
                z16 = false;
            } catch (IOException e16) {
                w7.g.c("Ni.BitmapWrapper", e16, "hy: decodeInputStream", new Object[0]);
                lVar.f361941c.b(str, cVar6, aVar);
                lVar.f361940b.recycle();
                z17 = false;
                z16 = true;
            } catch (OutOfMemoryError e17) {
                w7.g.c("Ni.BitmapWrapper", e17, "hy: decodeInputStream", new Object[0]);
                lVar.f361941c.b(str, cVar5, aVar);
                lVar.f361940b.recycle();
                z17 = false;
                z16 = true;
            } catch (Throwable th6) {
                w7.g.c("Ni.BitmapWrapper", th6, "hy: decode image exception", new Object[0]);
                lVar.f361941c.b(str, cVar4, aVar);
                lVar.f361940b.recycle();
                z16 = false;
                z17 = false;
            }
            try {
                if (z16) {
                    inputStream.close();
                } else {
                    try {
                        cVar = cVar5;
                        cVar2 = cVar6;
                        jAvailable = inputStream.available();
                    } catch (IOException | IllegalStateException e18) {
                        cVar = cVar5;
                        cVar2 = cVar6;
                        w7.g.c("Ni.BitmapWrapper", e18, "hy: get stream len failed!", new Object[0]);
                        jAvailable = 0;
                    }
                    if (!z17 && lVar.f361940b.getType() == BitmapType.Native) {
                        u7.c cVar7 = cVar;
                        w7.g.b("Ni.BitmapWrapper", "hy: decode switch to legacy mode!", new Object[0]);
                        IBitmap iBitmapB2 = ((v7.b) ((HashMap) iVar.f361936a).get(BitmapType.Legacy)).b();
                        lVar.f361940b = iBitmapB2;
                        try {
                            iBitmapB2.decodeInputStream(inputStream, imageDecodeConfig, cVar3);
                        } catch (IOException e19) {
                            w7.g.c("Ni.BitmapWrapper", e19, "hy: IOException when use legacy", new Object[0]);
                            lVar.f361941c.b(str, cVar2, aVar);
                        } catch (OutOfMemoryError e26) {
                            w7.g.c("Ni.BitmapWrapper", e26, "hy: decodeInputStream", new Object[0]);
                            lVar.f361941c.b(str, cVar7, aVar);
                        } catch (Throwable th7) {
                            w7.g.c("Ni.BitmapWrapper", th7, "hy: decode image exception", new Object[0]);
                            lVar.f361941c.b(str, cVar4, aVar);
                        }
                    }
                    aVar.f370399a = jAvailable;
                    aVar.f370400b = lVar.f361940b.getDecodeTime();
                    lVar.f361941c.b(str, u7.c.OK, aVar);
                    if (lVar.f361940b.getType() == BitmapType.Legacy) {
                        lVar.f361941c.b(str, u7.c.LEGACY_MODE, aVar);
                    }
                    if (lVar.f361940b.provide() == null) {
                        lVar.f361940b.recycle();
                        lVar.f361940b = null;
                    }
                    inputStream.close();
                }
            } catch (IOException | IllegalStateException unused) {
            }
        }
    }
}

package ft2;

import android.content.Context;
import android.os.HandlerThread;
import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.platformtools.ExportFileUtil;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* loaded from: classes10.dex */
public final class p0 {

    /* renamed from: n */
    public static boolean f233475n = false;

    /* renamed from: o */
    public static boolean f233476o = false;

    /* renamed from: p */
    public static boolean f233477p = false;

    /* renamed from: q */
    public static boolean f233478q = false;

    /* renamed from: r */
    public static volatile p0 f233479r = null;

    /* renamed from: s */
    public static int f233480s = 0;

    /* renamed from: t */
    public static int f233481t = -1;

    /* renamed from: a */
    public w1 f233482a;

    /* renamed from: b */
    public j f233483b;

    /* renamed from: c */
    public x0 f233484c;

    /* renamed from: d */
    public ArrayList f233485d = null;

    /* renamed from: e */
    public final LinkedHashSet f233486e = new LinkedHashSet();

    /* renamed from: f */
    public final HashSet f233487f = new HashSet();

    /* renamed from: g */
    public final ArrayList f233488g = new ArrayList();

    /* renamed from: h */
    public final HashMap f233489h = new HashMap();

    /* renamed from: i */
    public final HashMap f233490i = new HashMap();

    /* renamed from: j */
    public final Map f233491j = new HashMap();

    /* renamed from: k */
    public final Map f233492k = new HashMap();

    /* renamed from: l */
    public final List f233493l = new ArrayList();

    /* renamed from: m */
    public final SparseArray f233494m = new SparseArray();

    public p0() {
        if (this.f233482a == null) {
            this.f233482a = new w1();
        }
        if (this.f233484c == null) {
            this.f233484c = new x0();
        }
        if (this.f233483b == null) {
            this.f233483b = new j();
        }
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_album_local_name, "", true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryCore", "localAlbumName: %s.", strFa);
        try {
            lf0.e eVarF = new lf0.g(strFa).f("localAlbumName");
            for (int i16 = 0; i16 < eVarF.length(); i16++) {
                lf0.g gVarK = eVarF.k(i16);
                b1 b1Var = new b1();
                b1Var.f233368a = gVarK.optString("key");
                b1Var.f233369b = gVarK.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
                b1Var.f233370c = gVarK.optString("default");
                int iB = st2.a0.b(b1Var.f233369b);
                b1Var.f233371d = iB;
                this.f233494m.put(iB, b1Var);
            }
        } catch (Exception unused) {
        }
    }

    public static String a(String str, String str2, int i16) {
        ((HashMap) i().f233492k).put(str2, Integer.valueOf(i16));
        ((HashMap) i().f233492k).put(str, Integer.valueOf(i16));
        ((ArrayList) i().f233493l).add(str2);
        Iterator it = ((HashMap) i().f233491j).keySet().iterator();
        String str3 = null;
        boolean z16 = false;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str4 = (String) it.next();
            if (str4 != null) {
                str3 = (String) ((HashMap) i().f233491j).get(str4);
                z16 = str.equals(str4) || (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && str3.equals(str2));
                if (z16) {
                    ((HashMap) i().f233491j).put(str4, str2);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryCore", "alreadyFind, key = %s, editPath = %s, rawPath = %s", str4, str2, str);
                    break;
                }
            }
        }
        if (z16) {
            return str3;
        }
        ((HashMap) i().f233491j).put(str, str2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryCore", "rawPath = %s start to do edit, editPath = %s", str, str2);
        return null;
    }

    public static boolean b() {
        int i16 = f233480s;
        if (i16 > 0) {
            f233480s = i16 - 1;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryCore", "pennqin, defGallery %d.", Integer.valueOf(f233480s));
        if (f233480s != 0) {
            return false;
        }
        if (f233479r != null && f233479r.f233484c != null && f233479r.f233483b != null) {
            if (f233480s != 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GalleryCore", "oh, ref count not right!!! Maybe because quick enter/back.", null);
            } else {
                if (i().f233483b != null) {
                    y1 y1Var = y1.f233558d;
                    y1Var.f233559a.clear();
                    y1Var.f233560b.clear();
                    g().b();
                    f233479r.f233483b.g(null);
                    o0 o0Var = f233479r.f233483b.f233440a;
                    rj.j jVar = o0Var.f233463a;
                    if (jVar != null) {
                        ((on0.f) jVar).e(new l0(o0Var));
                        o0Var.f233463a = null;
                    }
                    synchronized (o0Var.f233468f) {
                        s0 s0Var = o0Var.f233464b;
                        if (s0Var != null) {
                            s0Var.i();
                            s0Var.b();
                            a3.f181960a.getSharedPreferences(a3.e(), 0).edit().putInt("com.tencent.mm.gallery.cache.suffix", s0Var.f233517e).apply();
                            o0Var.f233464b = null;
                        }
                    }
                    f233479r.f233483b = null;
                }
                f233479r.f233482a = null;
                if (f233479r.f233484c != null) {
                    x0 x0Var = f233479r.f233484c;
                    if (x0Var.f233550d == null && x0Var.f233548b != null) {
                        x0Var.f233550d = new q3(x0Var.f233548b.getLooper());
                    }
                    q3 q3Var = x0Var.f233550d;
                    if (q3Var != null) {
                        q3Var.removeCallbacksAndMessages(null);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GalleryHandlerThread", "assistHandler is null.", null);
                    }
                    f233479r.f233484c.a().removeCallbacksAndMessages(null);
                    x0 x0Var2 = f233479r.f233484c;
                    if (x0Var2.f233556j == null && x0Var2.f233555i != null) {
                        x0Var2.f233556j = new q3(x0Var2.f233555i.getLooper());
                    }
                    q3 q3Var2 = x0Var2.f233556j;
                    if (q3Var2 != null) {
                        q3Var2.removeCallbacksAndMessages(null);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GalleryHandlerThread", "querySubHandler is null.", null);
                    }
                    x0 x0Var3 = f233479r.f233484c;
                    if (x0Var3.f233549c == null && x0Var3.f233547a != null) {
                        x0Var3.f233549c = new q3(x0Var3.f233547a.getLooper());
                    }
                    q3 q3Var3 = x0Var3.f233549c;
                    if (q3Var3 != null) {
                        q3Var3.removeCallbacksAndMessages(null);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GalleryHandlerThread", "querySubHandler is null.", null);
                    }
                    x0 x0Var4 = f233479r.f233484c;
                    HandlerThread handlerThread = x0Var4.f233548b;
                    if (handlerThread != null) {
                        handlerThread.quit();
                        x0Var4.f233548b = null;
                    }
                    x0Var4.f233550d = null;
                    x0Var4.f233551e = null;
                    ExecutorService executorService = x0Var4.f233552f;
                    if (executorService != null) {
                        ((rd5.f) executorService).shutdown();
                        x0Var4.f233552f = null;
                    }
                    ExecutorService executorService2 = x0Var4.f233553g;
                    if (executorService2 != null) {
                        ((rd5.f) executorService2).shutdown();
                        x0Var4.f233553g = null;
                    }
                    ExecutorService executorService3 = x0Var4.f233554h;
                    if (executorService3 != null) {
                        ((rd5.f) executorService3).shutdown();
                        x0Var4.f233554h = null;
                    }
                    HandlerThread handlerThread2 = x0Var4.f233555i;
                    if (handlerThread2 != null) {
                        handlerThread2.quit();
                        x0Var4.f233555i = null;
                    }
                    x0Var4.f233556j = null;
                    HandlerThread handlerThread3 = x0Var4.f233547a;
                    if (handlerThread3 != null) {
                        handlerThread3.quit();
                        x0Var4.f233547a = null;
                    }
                    x0Var4.f233549c = null;
                    f233479r.f233484c = null;
                }
                f233479r = null;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryCore", "stopServices: finish.", null);
            }
        }
        return true;
    }

    public static void c() {
        Map map = i().f233491j;
        final ArrayList arrayList = new ArrayList();
        HashMap map2 = (HashMap) map;
        for (String str : map2.keySet()) {
            String str2 = (String) map2.get(str);
            arrayList.add(str2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryCore", "[deleteAllEditMedia] origin path = " + str + ", album edit path = " + str2, null);
        }
        ((HashMap) i().f233491j).clear();
        ((ArrayList) i().f233493l).clear();
        ((HashMap) i().f233492k).clear();
        ((rd5.t0) rd5.t0.f344539d).p(new Runnable() { // from class: ft2.p0$$a
            @Override // java.lang.Runnable
            public final void run() {
                int i16 = 0;
                while (true) {
                    List list = arrayList;
                    if (i16 >= list.size()) {
                        return;
                    }
                    String str3 = (String) list.get(i16);
                    w6.h(str3);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryCore", "[deleteAllEditMedia] VFSFileOp.deleteFile = " + str3, null);
                    i16++;
                }
            }
        });
    }

    public static void d(final ArrayList arrayList) {
        Map map = i().f233491j;
        final ArrayList arrayList2 = new ArrayList();
        HashMap map2 = (HashMap) map;
        for (String str : map2.keySet()) {
            String str2 = (String) map2.get(str);
            arrayList2.add(str2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryCore", "origin path = " + str + ", album edit path = " + str2, null);
        }
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            arrayList2.remove((String) arrayList.get(i16));
        }
        ((HashMap) i().f233491j).clear();
        final boolean z16 = !((ArrayList) i().f233493l).isEmpty();
        ((ArrayList) i().f233493l).clear();
        ((rd5.t0) rd5.t0.f344539d).p(new Runnable() { // from class: ft2.p0$$b
            @Override // java.lang.Runnable
            public final void run() {
                int iIntValue;
                int i17 = 0;
                while (true) {
                    List list = arrayList2;
                    if (i17 >= list.size()) {
                        break;
                    }
                    String str3 = (String) list.get(i17);
                    w6.h(str3);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryCore", "[deleteEditMedia] VFSFileOp.deleteFile = " + str3, null);
                    i17++;
                }
                if (!z16) {
                    return;
                }
                int i18 = 0;
                while (true) {
                    ArrayList arrayList3 = arrayList;
                    if (i18 >= arrayList3.size()) {
                        ((HashMap) p0.i().f233492k).clear();
                        return;
                    }
                    String str4 = (String) arrayList3.get(i18);
                    if (str4 != null && ((HashMap) p0.i().f233492k).get(str4) != null && (iIntValue = ((Integer) ((HashMap) p0.i().f233492k).get(str4)).intValue()) > 0) {
                        p0 p0VarI = p0.i();
                        boolean z17 = iIntValue == 1;
                        p0VarI.getClass();
                        if (z17) {
                            String strA = mt4.c.a("jpg");
                            n70.b0 b0Var = (n70.b0) bv4.n0.c(n70.b0.class);
                            Context context = a3.f181960a;
                            ((m70.g) b0Var).getClass();
                            ExportFileUtil.b(context, str4, strA);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryCore", "exportPhotoToSystemAlbum = %s", strA);
                        } else {
                            String strB = mt4.c.b("mp4");
                            ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).fa(a3.f181960a, str4, strB);
                            mt4.c.f(strB, a3.f181960a);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryCore", "exportVideoToSystemAlbum = %s", strB);
                        }
                    }
                    i18++;
                }
            }
        });
    }

    public static GalleryItem$MediaItem e(String str) {
        int iIndexOf;
        GalleryItem$MediaItem galleryItem$MediaItemB = GalleryItem$MediaItem.b(0, 0L, str, "", "");
        if (k() == null || (iIndexOf = k().indexOf(galleryItem$MediaItemB)) < 0) {
            return null;
        }
        return (GalleryItem$MediaItem) k().get(iIndexOf);
    }

    public static GalleryItem$MediaItem f(String str) {
        if (k() == null) {
            return null;
        }
        Iterator it = k().iterator();
        while (it.hasNext()) {
            GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) it.next();
            String str2 = galleryItem$MediaItem.f130044e;
            if (str2 != null && str2.equals(str)) {
                return galleryItem$MediaItem;
            }
        }
        return null;
    }

    public static j g() {
        if (i().f233483b == null) {
            i().f233483b = new j();
        }
        return i().f233483b;
    }

    public static HashSet h() {
        return i().f233487f;
    }

    public static p0 i() {
        if (f233479r == null) {
            f233479r = new p0();
        }
        return f233479r;
    }

    public static w1 j() {
        if (i().f233482a == null) {
            i().f233482a = new w1();
        }
        return i().f233482a;
    }

    public static ArrayList k() {
        return i().f233485d;
    }

    public static LinkedHashSet l() {
        return i().f233486e;
    }

    public static x0 m() {
        if (i().f233484c == null) {
            i().f233484c = new x0();
        }
        return i().f233484c;
    }

    public static void n() {
        int i16 = f233480s + 1;
        f233480s = i16;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GalleryCore", "pennqin, refGallery %d.", Integer.valueOf(i16));
    }

    public static void o(ArrayList arrayList) {
        i().f233485d = arrayList;
    }
}

package com.tencent.mm.plugin.fts;

import android.graphics.Bitmap;
import android.os.Looper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public class n implements is2.g {

    /* renamed from: k */
    public static int f129532k = 32;

    /* renamed from: a */
    public final ConcurrentHashMap f129533a;

    /* renamed from: b */
    public final Vector f129534b;

    /* renamed from: c */
    public boolean f129535c = true;

    /* renamed from: d */
    public int f129536d = 0;

    /* renamed from: e */
    public final q3 f129537e = new q3(Looper.getMainLooper());

    /* renamed from: f */
    public final q3[] f129538f = new q3[2];

    /* renamed from: g */
    public final ConcurrentHashMap f129539g;

    /* renamed from: h */
    public final ConcurrentHashMap f129540h;

    /* renamed from: i */
    public final q3 f129541i;

    /* renamed from: j */
    public final Set f129542j;

    public n() {
        this.f129539g = null;
        this.f129540h = null;
        this.f129541i = null;
        m2.j("MicroMsg.FTS.FTSImageLoader", "create SearchImageLoader", null);
        if (eo.h.c(19)) {
            f129532k = 64;
        } else {
            f129532k = 32;
        }
        this.f129533a = new ConcurrentHashMap();
        this.f129534b = new Vector();
        this.f129539g = new ConcurrentHashMap();
        this.f129540h = new ConcurrentHashMap();
        this.f129542j = Collections.synchronizedSet(new HashSet());
        for (int i16 = 0; i16 < 2; i16++) {
            q3[] q3VarArr = this.f129538f;
            if (q3VarArr[i16] == null) {
                q3VarArr[i16] = new q3("SearchImageLoader_loadImage_handler");
            }
        }
        this.f129541i = new q3("SearchImageLoader_saveImage_handler");
    }

    public static void a(n nVar, String str, String str2, Bitmap bitmap) {
        ConcurrentHashMap concurrentHashMap = nVar.f129533a;
        if (concurrentHashMap.size() > f129532k) {
            nVar.f((String) nVar.f129534b.lastElement());
        }
        j jVar = new j(nVar);
        jVar.f129222a = str2;
        jVar.f129223b = bitmap;
        concurrentHashMap.put(str, jVar);
        z7 z7VarA = z7.a(jVar.f129222a);
        String str3 = z7VarA.f199965f;
        if (str3 != null) {
            String strK = e8.k(str3, false, false);
            if (!str3.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
            return;
        }
        nVar.f129541i.postDelayed(new m(nVar, jVar), 200L);
    }

    public void b() {
        ConcurrentHashMap concurrentHashMap = this.f129533a;
        concurrentHashMap.size();
        h();
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            f((String) ((Map.Entry) it.next()).getKey());
        }
        this.f129534b.clear();
        this.f129542j.clear();
    }

    public void c() throws IOException {
        b();
        for (int i16 = 0; i16 < 2; i16++) {
            q3 q3Var = this.f129538f[i16];
            if (q3Var != null) {
                q3Var.quit();
            }
        }
        ConcurrentHashMap concurrentHashMap = this.f129539g;
        Iterator it = concurrentHashMap.values().iterator();
        while (it.hasNext()) {
            try {
                ((ByteArrayOutputStream) it.next()).close();
            } catch (IOException unused) {
            }
        }
        concurrentHashMap.clear();
        this.f129540h.clear();
        this.f129541i.quit();
    }

    public String d(String str, String str2, boolean z16, int i16, int i17) {
        StringBuilder sb6 = new StringBuilder();
        boolean z17 = x8.f182599a;
        if (str == null) {
            str = "null";
        }
        sb6.append(str);
        if (str2 == null) {
            str2 = "null";
        }
        sb6.append(str2);
        sb6.append(z16);
        sb6.append(i16);
        sb6.append("_");
        sb6.append(i17);
        return "fts_search_" + rj.k.g(sb6.toString().getBytes());
    }

    public final Bitmap e(String str) {
        Bitmap bitmap;
        j jVar = (j) this.f129533a.get(str);
        if (jVar != null && (bitmap = jVar.f129223b) != null && !bitmap.isRecycled()) {
            Vector vector = this.f129534b;
            vector.remove(str);
            vector.add(0, str);
        }
        if (jVar == null) {
            return null;
        }
        return jVar.f129223b;
    }

    public final void f(String str) {
        Bitmap bitmap;
        ConcurrentHashMap concurrentHashMap = this.f129533a;
        j jVar = (j) concurrentHashMap.get(str);
        this.f129534b.remove(str);
        concurrentHashMap.remove(str);
        if (jVar == null || (bitmap = jVar.f129223b) == null) {
            return;
        }
        if (!bitmap.isRecycled()) {
            m2.j("MicroMsg.FTS.FTSImageLoader", "bitmap recycle %s", jVar.f129223b);
            jVar.f129223b.recycle();
        }
        jVar.f129223b = null;
    }

    public void g() {
        this.f129535c = false;
        h();
    }

    public void h() {
        for (int i16 = 0; i16 < 2; i16++) {
            q3 q3Var = this.f129538f[i16];
            if (q3Var != null) {
                q3Var.removeCallbacksAndMessages(null);
            }
        }
    }
}

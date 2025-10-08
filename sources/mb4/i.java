package mb4;

import android.app.ActivityManager;
import android.graphics.Bitmap;
import android.os.Debug;
import android.os.Process;
import com.tencent.mm.autogen.mmdata.rpt.MultiMediaEditResultStruct;
import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kj3.a0;
import kotlin.jvm.internal.o;
import wk5.i0;

/* loaded from: classes13.dex */
public final class i {

    /* renamed from: a */
    public MultiMediaEditResultStruct f303795a = new MultiMediaEditResultStruct();

    /* renamed from: b */
    public h f303796b = new h();

    public final void a() {
        Object systemService = a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
        o.e(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        Debug.MemoryInfo[] processMemoryInfo = ((ActivityManager) systemService).getProcessMemoryInfo(new int[]{Process.myPid()});
        if ((processMemoryInfo != null ? processMemoryInfo.length : 0) >= 1) {
            this.f303796b.f303793c.f303767a = processMemoryInfo[0].getTotalPss();
        }
        Map mapSnapshot = l65.h.f296177i.snapshot();
        this.f303796b.f303793c.f303768b = mapSnapshot.size();
        d dVar = this.f303796b.f303793c;
        Iterator it = mapSnapshot.values().iterator();
        int allocationByteCount = 0;
        while (it.hasNext()) {
            allocationByteCount += ((Bitmap) it.next()).getAllocationByteCount();
        }
        dVar.f303769c = allocationByteCount;
        String string = this.f303796b.b().toString();
        o.f(string, "toString(...)");
        String strR = i0.r(string, ",", ";", false);
        MultiMediaEditResultStruct multiMediaEditResultStruct = this.f303795a;
        multiMediaEditResultStruct.f56417e = multiMediaEditResultStruct.b("JsonInfo", strR, true);
        m2.j("MicroMsg.MultiMediaEditReport", "report: " + this.f303795a.n(), null);
        this.f303795a.k();
        this.f303795a = new MultiMediaEditResultStruct();
        this.f303796b = new h();
    }

    public final void b(h1 composition) {
        o.g(composition, "composition");
        this.f303796b.f303791a.clear();
        Iterator it = composition.f165526c.iterator();
        long j16 = 0;
        long j17 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            f fVarA = pb4.c.f326501a.a((i1) it.next());
            g gVar = fVarA instanceof g ? (g) fVarA : null;
            if (gVar != null) {
                gVar.f303787r = composition.e().f296267n != null;
            }
            if (fVarA != null) {
                if (fVarA instanceof e) {
                    j17++;
                } else {
                    j16++;
                }
                this.f303796b.f303791a.add(fVarA);
            }
        }
        MultiMediaEditResultStruct multiMediaEditResultStruct = this.f303795a;
        multiMediaEditResultStruct.f56430r = 1;
        multiMediaEditResultStruct.f56418f = j16;
        multiMediaEditResultStruct.f56419g = j17;
        multiMediaEditResultStruct.f56425m = composition.f165532i ? 1L : 0L;
        m2.j("MicroMsg.MultiMediaEditReport", "setComposition, isEnableVideoEnhancement:" + composition.f165532i, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [mb4.b] */
    /* JADX WARN: Type inference failed for: r2v2, types: [mb4.c] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, mb4.b] */
    /* JADX WARN: Type inference failed for: r2v4, types: [mb4.c] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.String] */
    public final void c(List itemList) {
        ?? bVar;
        String str;
        String str2;
        o.g(itemList, "itemList");
        this.f303796b.f303792b.clear();
        Iterator it = itemList.iterator();
        while (it.hasNext()) {
            kj3.a aVar = (kj3.a) it.next();
            kj3.e eVar = aVar.f290585a;
            String str3 = "";
            if (eVar == kj3.e.f290623e) {
                bVar = new c();
                a0 a0Var = aVar instanceof a0 ? (a0) aVar : null;
                if (a0Var != null && (str2 = a0Var.f290595k) != null) {
                    str3 = str2;
                }
                z7 z7VarA = z7.a(str3);
                ?? r76 = z7VarA.f199965f;
                if (r76 != null) {
                    String strK = e8.k(r76, false, false);
                    if (!r76.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                String strSubstring = z7VarA.f199965f;
                int iLastIndexOf = strSubstring.lastIndexOf("/");
                if (iLastIndexOf >= 0) {
                    strSubstring = strSubstring.substring(iLastIndexOf + 1);
                }
                o.f(strSubstring, "getName(...)");
                bVar.f303766c = strSubstring;
            } else if (eVar == kj3.e.f290628m) {
                bVar = new c();
                kj3.d dVar = aVar instanceof kj3.d ? (kj3.d) aVar : null;
                if (dVar != null && (str = dVar.f290622j) != null) {
                    str3 = str;
                }
                z7 z7VarA2 = z7.a(str3);
                ?? r77 = z7VarA2.f199965f;
                if (r77 != null) {
                    String strK2 = e8.k(r77, false, false);
                    if (!r77.equals(strK2)) {
                        z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                    }
                }
                String strSubstring2 = z7VarA2.f199965f;
                int iLastIndexOf2 = strSubstring2.lastIndexOf("/");
                if (iLastIndexOf2 >= 0) {
                    strSubstring2 = strSubstring2.substring(iLastIndexOf2 + 1);
                }
                o.f(strSubstring2, "getName(...)");
                bVar.f303766c = strSubstring2;
            } else {
                bVar = new b();
            }
            bVar.f303764a = aVar.f290585a.f290632d;
            ArrayList arrayList = bVar.f303765b;
            mj3.d dVar2 = aVar.f290587c;
            arrayList.add(Long.valueOf(dVar2.c()));
            arrayList.add(Long.valueOf(dVar2.b()));
            this.f303796b.f303792b.add(bVar);
        }
        this.f303795a.f56420h = itemList.size();
    }
}

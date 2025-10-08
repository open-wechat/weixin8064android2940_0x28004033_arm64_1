package com.tencent.mm.feature.appbrand.support;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"com/tencent/mm/feature/appbrand/support/AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess", "Lyr/b;", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess implements yr.b, Parcelable {
    public static final Parcelable.Creator<AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess> CREATOR = new d();

    /* renamed from: d */
    public final String f61934d;

    /* renamed from: e */
    public final List f61935e;

    /* renamed from: f */
    public final yr.d f61936f;

    /* renamed from: g */
    public final boolean f61937g;

    /* renamed from: h */
    public final int f61938h;

    public AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess(String str, List appList, yr.d preferUsedAsType, boolean z16, int i16) {
        kotlin.jvm.internal.o.g(appList, "appList");
        kotlin.jvm.internal.o.g(preferUsedAsType, "preferUsedAsType");
        this.f61934d = str;
        this.f61935e = appList;
        this.f61936f = preferUsedAsType;
        this.f61937g = z16;
        this.f61938h = i16;
    }

    @Override // yr.b
    public boolean a() {
        return a3.r(this.f61934d);
    }

    @Override // yr.b
    public void b() {
        String str = this.f61934d;
        int iA = this.f61938h;
        if (iA == 0) {
            iA = rq4.b.a(a3.f181960a, str);
        }
        if (iA != 0) {
            m2.j("MicroMsg.AppBrandProcessManagerServiceAnyProcess", "killProcess name:" + str + ", pid:" + iA, null);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iA));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/feature/appbrand/support/AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess", "killProcess", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
            Process.killProcess(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(obj, "com/tencent/mm/feature/appbrand/support/AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess", "killProcess", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        }
    }

    @Override // yr.b
    /* renamed from: d, reason: from getter */
    public yr.d getF61936f() {
        return this.f61936f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // yr.b
    public void e() {
        if (this.f61935e.isEmpty()) {
            if (this.f61937g) {
                m2.j("MicroMsg.AppBrandProcessManagerServiceAnyProcess", "releasePreloadedAndSparedEnvironment skip appbrand1 for mb2.0", null);
                return;
            } else {
                b();
                return;
            }
        }
        String str = this.f61934d;
        if (str == null || str.length() == 0) {
            return;
        }
        com.tencent.mm.ipcinvoker.extension.l.a(str, IPCVoid.f64407d, com.tencent.mm.plugin.appbrand.task.s1.class, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess)) {
            return false;
        }
        AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess appBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess = (AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess) obj;
        return kotlin.jvm.internal.o.b(this.f61934d, appBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess.f61934d) && kotlin.jvm.internal.o.b(this.f61935e, appBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess.f61935e) && this.f61936f == appBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess.f61936f && this.f61937g == appBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess.f61937g && this.f61938h == appBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess.f61938h;
    }

    @Override // yr.b
    /* renamed from: f, reason: from getter */
    public String getF61934d() {
        return this.f61934d;
    }

    @Override // yr.b
    /* renamed from: g, reason: from getter */
    public List getF61935e() {
        return this.f61935e;
    }

    @Override // yr.b
    public boolean h() {
        throw new UnsupportedOperationException("Not supported");
    }

    public int hashCode() {
        String str = this.f61934d;
        return ((((((((str == null ? 0 : str.hashCode()) * 31) + this.f61935e.hashCode()) * 31) + this.f61936f.hashCode()) * 31) + Boolean.hashCode(this.f61937g)) * 31) + Integer.hashCode(this.f61938h);
    }

    public String toString() {
        return "ParcelizedAppProcess(processName=" + this.f61934d + ", appList=" + ym5.a.c(this.f61935e.toArray(new AppBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord[0]), "{}") + ", preferUsedAsType=" + this.f61936f + ", isMBRunning=" + this.f61937g + ", pid=" + this.f61938h + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeString(this.f61934d);
        List list = this.f61935e;
        out.writeInt(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((AppBrandProcessManagerServiceAnyProcess$ParcelizedAppRecord) it.next()).writeToParcel(out, i16);
        }
        yr.d dVar = this.f61936f;
        kotlin.jvm.internal.o.g(dVar, "<this>");
        out.writeInt(dVar.ordinal());
        out.writeInt(this.f61937g ? 1 : 0);
        out.writeInt(this.f61938h);
    }

    public /* synthetic */ AppBrandProcessManagerServiceAnyProcess$ParcelizedAppProcess(String str, List list, yr.d dVar, boolean z16, int i16, int i17, kotlin.jvm.internal.i iVar) {
        this(str, list, dVar, z16, (i17 & 16) != 0 ? 0 : i16);
    }
}

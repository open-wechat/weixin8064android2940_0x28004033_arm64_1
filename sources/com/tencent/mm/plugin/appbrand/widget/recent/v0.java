package com.tencent.mm.plugin.appbrand.widget.recent;

import android.os.Bundle;
import android.os.Parcel;
import com.tencent.mm.plugin.appbrand.appusage.LocalUsageInfo;
import com.tencent.mm.plugin.appbrand.widget.recent.AppBrandTaskContainer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes8.dex */
public class v0 extends de5.b {

    /* renamed from: e */
    public final List f86790e = new ArrayList();

    /* renamed from: f */
    public final List f86791f = new ArrayList();

    /* renamed from: g */
    public final boolean f86792g;

    /* renamed from: h */
    public final /* synthetic */ AppBrandTaskContainer f86793h;

    public v0(AppBrandTaskContainer appBrandTaskContainer, boolean z16) {
        this.f86793h = appBrandTaskContainer;
        this.f86792g = true;
        this.f86792g = z16;
    }

    @Override // de5.g
    public String getKey() {
        return "MicroMsg.AppBrandTask.AppBrandTaskContainer";
    }

    @Override // java.lang.Runnable
    public void run() {
        AppBrandTaskContainer appBrandTaskContainer;
        ArrayList<LocalUsageInfo> arrayList;
        m2.j("MicroMsg.AppBrandTask.AppBrandTaskContainer", "run UpdateAppBrandTaskDataTask", null);
        synchronized (this.f86793h.f86638o) {
            appBrandTaskContainer = this.f86793h;
            appBrandTaskContainer.f86639p = true;
        }
        int recentLoadCount = appBrandTaskContainer.getRecentLoadCount();
        appBrandTaskContainer.getClass();
        m2.j("MicroMsg.AppBrandTask.AppBrandTaskContainer", "query", null);
        Bundle bundle = new Bundle();
        bundle.putInt("count", recentLoadCount);
        bundle.putInt("versionType", Integer.MAX_VALUE);
        Parcel parcel = (Parcel) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, bundle, AppBrandTaskContainer.a.class);
        if (parcel == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(recentLoadCount);
            parcel.readTypedList(arrayList, LocalUsageInfo.CREATOR);
        }
        ((ArrayList) this.f86790e).clear();
        ((ArrayList) this.f86791f).clear();
        if (arrayList != null) {
            LocalUsageInfo scene = this.f86793h.getSceneFactory() != null ? this.f86793h.getSceneFactory().getScene() : null;
            for (LocalUsageInfo localUsageInfo : arrayList) {
                if (scene == null || !localUsageInfo.f71954d.equals(scene.f71954d) || localUsageInfo.f71956f != scene.f71956f) {
                    if (((ArrayList) this.f86790e).size() < this.f86793h.getRecentShowCount()) {
                        ((ArrayList) this.f86790e).add(new w0(localUsageInfo, 1));
                    }
                    m2.j("MicroMsg.AppBrandTask.AppBrandTaskContainer", "recent info %s, %s, %s, %s, %s, %d", localUsageInfo.f71954d, localUsageInfo.f71958h, localUsageInfo.f71960m, localUsageInfo.f71961n, localUsageInfo.f71955e, Integer.valueOf(localUsageInfo.f71956f));
                }
            }
        }
        m2.j("MicroMsg.AppBrandTask.AppBrandTaskContainer", "[UpdateAppBrandTaskDataTask] data size: %d, ", Integer.valueOf(((ArrayList) this.f86790e).size()));
        x3.h(new u0(this));
    }
}

package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class b3 implements es2.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f68386d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f68387e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68388f;

    public b3(LaunchAAUI launchAAUI, ArrayList arrayList, String str) {
        this.f68388f = launchAAUI;
        this.f68386d = arrayList;
        this.f68387e = str;
    }

    @Override // es2.x
    public void H0(fs2.u uVar) {
        LaunchAAUI launchAAUI = this.f68388f;
        Dialog dialog = launchAAUI.f68337t1;
        if (dialog != null && dialog.isShowing()) {
            launchAAUI.f68337t1.dismiss();
        }
        launchAAUI.f68339u1 = false;
        ArrayList arrayList = this.f68386d;
        arrayList.clear();
        int i16 = uVar.f233128c;
        String str = this.f68387e;
        fs2.t tVar = uVar.f233126a;
        if (i16 == -3 || i16 == -2 || i16 == -1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "onSearchError: errorCode=%d | originQuery=%s", Integer.valueOf(i16), tVar.f233111c);
            if (!tVar.f233111c.equals(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "Native Search: Not Same Query", null);
                return;
            }
        } else if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "search result %d", Integer.valueOf(uVar.f233130e.size()));
            if (str == null || !str.equals(tVar.f233111c)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "Native Search: Not Same query origin:%s current:%s", tVar.f233111c, str);
                return;
            }
            List list = uVar.f233130e;
            if (list != null && list.size() > 0) {
                for (fs2.w wVar : uVar.f233130e) {
                    String str2 = wVar.f233145e;
                    if (x8.K0(str2) ? false : LaunchAAUI.f7(iz0.o.i(str2))) {
                        arrayList.add(wVar.f233145e);
                    }
                }
            }
        }
        launchAAUI.d7(arrayList);
    }
}

package v52;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.u7;
import wq4.jp1;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class m3 implements zb5.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f378567a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f378568b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f378569c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f378570d;

    public m3(long j16, String str, String str2, String str3) {
        this.f378567a = j16;
        this.f378568b = str;
        this.f378569c = str2;
        this.f378570d = str3;
    }

    @Override // zb5.d0
    public void c(com.tencent.mm.modelbase.f it) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(it, "it");
        FinderObject finderObject = (FinderObject) ((wz0) it.f66523d).getCustom(2);
        if (it.f66520a != 0 || it.f66521b != 0 || finderObject == null) {
            p3 p3Var = p3.f378610a;
            StringBuilder sb6 = new StringBuilder("jumpLiveUIAndDoAction failed. ");
            sb6.append(it.f66520a);
            sb6.append(", ");
            sb6.append(it.f66521b);
            sb6.append(", ");
            sb6.append(finderObject == null);
            com.tencent.mm.sdk.platformtools.m2.s("Finder.FinderUtilApi", sb6.toString(), null);
            String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.e3z);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            if (it.f66521b == -4036) {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.exw);
                kotlin.jvm.internal.o.f(string, "getString(...)");
            }
            u7.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, string, 0).show();
            return;
        }
        p3 p3Var2 = p3.f378610a;
        StringBuilder sb7 = new StringBuilder("jumpLiveUIAndDoAction liveId: ");
        jp1 liveInfo = finderObject.getLiveInfo();
        sb7.append(liveInfo != null ? liveInfo.getLong(0) : this.f378567a);
        sb7.append(", username:");
        String username = finderObject.getUsername();
        if (username == null && (username = this.f378568b) == null) {
            username = "";
        }
        sb7.append(username);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderUtilApi", sb7.toString(), null);
        cl2.k kVar = cl2.k.f24702a;
        FinderItem finderItemA = FinderItem.Companion.a(finderObject, 0);
        cl2.j jVar = cl2.j.f24690b;
        kVar.n(finderItemA, cl2.j.f24700l);
        String str = this.f378569c;
        if (x8.K0(str)) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[4];
        String str2 = this.f378570d;
        if (str2 == null) {
            str2 = "";
        }
        objArr[0] = str2;
        objArr[1] = str;
        objArr[2] = Long.valueOf(finderObject.getId());
        objArr[3] = "";
        g0Var.c(21140, objArr);
    }
}

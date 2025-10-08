package xv4;

import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.CheckParameterModel;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.udr.c0;
import com.tencent.mm.udr.d0;
import com.tencent.mm.udr.e0;
import com.tencent.mm.udr.r0;
import com.tencent.mm.udr.v0;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import di5.l;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import th5.n;

@cv4.b
/* loaded from: classes8.dex */
public final class j extends w implements d0 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f427928d = oh5.h.a(i.f427927d);

    public Object aa(String str, String str2, Continuation continuation) {
        wv4.h hVarGa = ((v0) ((c0) n0.c(c0.class))).ga(str);
        if (hVarGa == null) {
            return Boolean.FALSE;
        }
        n nVar = new n(uh5.f.b(continuation));
        e0 e0Var = (e0) n0.c(e0.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        CheckParameterModel checkParameterModel = new CheckParameterModel(str, arrayList, 0, hVarGa.getParameter());
        m2.j("MicroMsg.UdrBasisService", "check! CheckParameterModel = " + checkParameterModel + ' ', null);
        ((r0) e0Var).da(checkParameterModel, new e(nVar));
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    public final r6 da(WxUdrResource wxUdrResource) {
        String str = wxUdrResource.postPath;
        if (str != null && w6.k(str)) {
            return new r6(z7.a(str));
        }
        r6 r6Var = new r6(z7.a(wxUdrResource.getPath()));
        return r6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object fa(java.lang.String r10, java.lang.String r11, boolean r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xv4.j.fa(java.lang.String, java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void ga(String projectName, String name, boolean z16, l callback) {
        o.g(projectName, "projectName");
        o.g(name, "name");
        o.g(callback, "callback");
        us4.i.d((LifecycleScope) ((oh5.n) this.f427928d).getValue(), null, new f(callback, this, projectName, name, z16, null), 1, null);
    }
}

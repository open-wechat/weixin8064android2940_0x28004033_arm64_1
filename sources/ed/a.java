package ed;

import com.github.henryye.nativeiv.ImageDecodeConfig;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.i1;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import zc1.e0;

/* loaded from: classes8.dex */
public class a extends h {

    /* renamed from: a, reason: collision with root package name */
    public final t1 f220475a;

    /* renamed from: b, reason: collision with root package name */
    public final String f220476b;

    public a(e eVar) {
        super(eVar);
        dd.e eVar2 = (dd.e) eVar;
        this.f220476b = eVar2.f210127a.get() != null ? ((AppBrandRuntime) eVar2.f210127a.get()).f70470m : "";
        WeakReference weakReference = eVar2.f210127a;
        this.f220475a = weakReference.get() != null ? ((AppBrandRuntime) weakReference.get()).Z() : null;
    }

    @Override // x7.c
    public String a() {
        return "appbrand_file";
    }

    @Override // x7.c
    public boolean accept(Object obj) {
        return true;
    }

    @Override // x7.c
    public x7.b b(Object obj, ImageDecodeConfig imageDecodeConfig) {
        x7.b bVar = new x7.b();
        String str = (String) obj;
        t1 t1Var = this.f220475a;
        if (t1Var == null) {
            m2.e("MicroMsg.AppBrandFileSystemImageStreamFetcher", "fetch %s, appId[%s] fs NULL", str, this.f220476b);
            bVar.f421182b = a3.f181960a.getString(R.string.a17);
            return bVar;
        }
        e0 e0Var = new e0();
        i1 file = t1Var.readFile(str, e0Var);
        if (file != i1.OK || e0Var.f443487a == null) {
            m2.e("MicroMsg.AppBrandFileSystemImageStreamFetcher", "fetch %s, ret %s, appId[%s]", str, file.name(), this.f220476b);
            bVar.f421182b = String.format(a3.f181960a.getString(R.string.a16), file.name());
        } else {
            bVar.f421181a = new ue.a((ByteBuffer) e0Var.f443487a);
        }
        return bVar;
    }
}

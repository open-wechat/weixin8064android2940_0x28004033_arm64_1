package m11;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class c implements k11.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e65.b f301952a;

    public c(d dVar, e65.b bVar) {
        this.f301952a = bVar;
    }

    @Override // k11.d
    public void c(String str, k11.c cVar, Object obj) {
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(cVar == k11.c.OK);
        this.f301952a.c(objArr);
        m2.j("MicroMsg.AppBrand.Predownload.ActionGetEncryptPkg.PlainActionDownloadPkg", "%s onPkgUpdateResult, ret %s", str, cVar.name());
    }
}

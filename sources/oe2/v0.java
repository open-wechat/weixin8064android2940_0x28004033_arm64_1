package oe2;

import com.tencent.mm.plugin.finder.storage.FinderItem;

/* loaded from: classes12.dex */
public final class v0 implements s64.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z0 f319124a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y00.t0 f319125b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FinderItem f319126c;

    public v0(z0 z0Var, y00.t0 t0Var, FinderItem finderItem) {
        this.f319124a = z0Var;
        this.f319125b = t0Var;
        this.f319126c = finderItem;
    }

    @Override // s64.v
    public void a(int i16, dm.n nVar) {
        z0 z0Var = this.f319124a;
        com.tencent.mm.sdk.platformtools.m2.j(z0Var.f319167a, "startPreloadDownloadTask ret=" + i16 + ' ' + nVar, null);
        if (i16 != 0) {
            String str = nVar != null ? nVar.field_mediaId : null;
            if (str == null) {
                str = "";
            }
            z0.a(this.f319125b, this.f319126c, z0Var, str, -22);
        }
    }
}

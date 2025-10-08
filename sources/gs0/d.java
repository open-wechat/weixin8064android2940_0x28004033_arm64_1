package gs0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import di5.l;

/* loaded from: classes6.dex */
public final class d implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f255579a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ o3 f255580b;

    public d(l lVar, o3 o3Var) {
        this.f255579a = lVar;
        this.f255580b = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        m2.j("MaasPermissionCheckHelp", "requestPermission deny", null);
        this.f255579a.invoke(Boolean.FALSE);
        c cVar = c.f255578a;
        o3 o3Var = this.f255580b;
        o3Var.l(cVar);
        o3Var.z();
    }
}

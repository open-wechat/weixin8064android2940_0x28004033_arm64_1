package gs0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.l3;
import com.tencent.mm.ui.widget.dialog.o3;
import di5.l;

/* loaded from: classes6.dex */
public final class f implements l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f255582a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f255583b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ o3 f255584c;

    public f(String str, l lVar, o3 o3Var) {
        this.f255582a = str;
        this.f255583b = lVar;
        this.f255584c = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        m2.j("MaasPermissionCheckHelp", "requestPermission ok", null);
        g.f255585a.b().putBoolean(this.f255582a + "_enabled", true);
        this.f255583b.invoke(Boolean.TRUE);
        e eVar = e.f255581a;
        o3 o3Var = this.f255584c;
        o3Var.l(eVar);
        o3Var.z();
    }
}

package md2;

import com.tencent.mm.pluginsdk.permission.AbsRequestFloatWindowPermissionDialog;

/* loaded from: classes13.dex */
public final class d implements pp4.a {

    /* renamed from: a */
    public final /* synthetic */ kotlin.jvm.internal.c0 f303987a;

    /* renamed from: b */
    public final /* synthetic */ kotlinx.coroutines.q f303988b;

    public d(kotlin.jvm.internal.c0 c0Var, kotlinx.coroutines.q qVar) {
        this.f303987a = c0Var;
        this.f303988b = qVar;
    }

    @Override // pp4.a
    public void a(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCoroutineUtil", "onResultAllow", null);
        e.a(this.f303987a, this.f303988b, new com.tencent.mm.plugin.finder.assist.u0(absRequestFloatWindowPermissionDialog));
    }

    @Override // pp4.a
    public void b(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCoroutineUtil", "onResultCancel", null);
        e.a(this.f303987a, this.f303988b, new com.tencent.mm.plugin.finder.assist.s0(absRequestFloatWindowPermissionDialog));
    }

    @Override // pp4.a
    public void c(AbsRequestFloatWindowPermissionDialog absRequestFloatWindowPermissionDialog) {
        if (absRequestFloatWindowPermissionDialog != null) {
            absRequestFloatWindowPermissionDialog.finish();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCoroutineUtil", "onResultRefuse", null);
        e.a(this.f303987a, this.f303988b, new com.tencent.mm.plugin.finder.assist.t0(absRequestFloatWindowPermissionDialog));
    }
}

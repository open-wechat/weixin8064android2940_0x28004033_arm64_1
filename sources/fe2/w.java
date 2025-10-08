package fe2;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import x52.nl;

/* loaded from: classes3.dex */
public final class w extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f228361d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f228362e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l5 f228363f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f228364g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Activity activity, l5 l5Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f228362e = activity;
        this.f228363f = l5Var;
        this.f228364g = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w(this.f228362e, this.f228363f, this.f228364g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objB;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f228361d;
        int i17 = 1;
        l5 l5Var = this.f228363f;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                md2.e eVar = md2.e.f304000a;
                Activity activity = this.f228362e;
                String string = l5Var.f389182b.getString(R.string.gff);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                String strA = po4.a.a();
                kotlin.jvm.internal.o.f(strA, "getMessageChannelIdUse(...)");
                this.f228361d = 1;
                objB = eVar.b(activity, 21, string, false, true, strA, 20000L, "finderlivefloatpermission", this);
                if (objB == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                objB = obj;
            }
            com.tencent.mm.plugin.finder.assist.w0 w0Var = (com.tencent.mm.plugin.finder.assist.w0) objB;
            if (w0Var instanceof com.tencent.mm.plugin.finder.assist.u0) {
                com.tencent.mm.sdk.platformtools.m2.j(l5Var.f228160f, "ShowWarningAlert positive", null);
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).Mc(true, yc2.w1.f434651e);
                nl nlVar = nl.f420402a;
                if (((Number) ((o32.g) ((oh5.n) nl.f420435e0).getValue()).p()).intValue() > 0) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("PARAM_FINDER_LIVE_FORCE_TASK", true);
                    td2.c cVar = l5Var.f389183c;
                    if (!(cVar != null && cVar.isSwipeBack())) {
                        i17 = 3;
                    }
                    bundle.putInt("PARAM_LIVE_MINI_WINDOW_GENERATE_TYPE", i17);
                    bundle.putInt("PARAM_LIVE_MINI_WINDOW_OP_TYPE", 13);
                    td2.c cVar2 = l5Var.f389183c;
                    if (cVar2 != null) {
                        cVar2.statusChange(aj0.b.B, bundle);
                    }
                } else {
                    di5.a aVar2 = this.f228364g;
                    if (aVar2 != null) {
                        aVar2.invoke();
                    }
                }
                td2.c cVar3 = l5Var.f389183c;
                if (cVar3 != null) {
                    cVar3.setMiniWinPermission(false);
                }
            } else if (w0Var instanceof com.tencent.mm.plugin.finder.assist.t0) {
                com.tencent.mm.sdk.platformtools.m2.j(l5Var.f228160f, "ShowWarningAlert negative", null);
                td2.c cVar4 = l5Var.f389183c;
                if (cVar4 != null) {
                    cVar4.setMiniWinPermission(false);
                }
                Bundle bundle2 = new Bundle();
                td2.c cVar5 = l5Var.f389183c;
                if (cVar5 != null) {
                    cVar5.statusChange(aj0.b.E, bundle2);
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveWindowPermissionUtil", "recordRefuseWindowPermission ", null);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LIVE_WINDOW_PERMISSION_TOAST_INT_SYNC, 1);
            } else if (w0Var instanceof com.tencent.mm.plugin.finder.assist.s0) {
                com.tencent.mm.sdk.platformtools.m2.j(l5Var.f228160f, "ShowWarningAlert cancel", null);
                td2.c cVar6 = l5Var.f389183c;
                if (cVar6 != null) {
                    cVar6.setMiniWinPermission(false);
                }
                Bundle bundle3 = new Bundle();
                td2.c cVar7 = l5Var.f389183c;
                if (cVar7 != null) {
                    cVar7.statusChange(aj0.b.G, bundle3);
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveWindowPermissionUtil", "recordRefuseWindowPermission ", null);
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LIVE_WINDOW_PERMISSION_TOAST_INT_SYNC, 1);
            } else if (w0Var instanceof com.tencent.mm.plugin.finder.assist.v0) {
                com.tencent.mm.sdk.platformtools.m2.j(l5Var.f228160f, "ShowWarningAlert timeout", null);
                td2.c cVar8 = l5Var.f389183c;
                if (cVar8 != null) {
                    cVar8.setMiniWinPermission(false);
                }
                Bundle bundle4 = new Bundle();
                td2.c cVar9 = l5Var.f389183c;
                if (cVar9 != null) {
                    cVar9.statusChange(aj0.b.G, bundle4);
                }
            }
        } catch (Throwable unused) {
        }
        return oh5.f0.f319900a;
    }
}

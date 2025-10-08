package y62;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class r4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f431589d;

    /* renamed from: e, reason: collision with root package name */
    public int f431590e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f431591f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ u4 f431592g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f431593h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ MMSwitchBtn f431594i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ ArrayList f431595m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerView f431596n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4(Context context, u4 u4Var, boolean z16, MMSwitchBtn mMSwitchBtn, ArrayList arrayList, WxRecyclerView wxRecyclerView, Continuation continuation) {
        super(2, continuation);
        this.f431591f = context;
        this.f431592g = u4Var;
        this.f431593h = z16;
        this.f431594i = mMSwitchBtn;
        this.f431595m = arrayList;
        this.f431596n = wxRecyclerView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r4(this.f431591f, this.f431592g, this.f431593h, this.f431594i, this.f431595m, this.f431596n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        int i16;
        Object objI;
        com.tencent.mm.plugin.finder.assist.i9 i9Var;
        int i17;
        uh5.a aVar = uh5.a.f373049d;
        int i18 = this.f431590e;
        boolean z16 = this.f431593h;
        u4 u4Var = this.f431592g;
        if (i18 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.plugin.finder.assist.f9 f9Var = com.tencent.mm.plugin.finder.assist.i9.f96777f;
            Context context = this.f431591f;
            com.tencent.mm.plugin.finder.assist.i9 i9VarA = com.tencent.mm.plugin.finder.assist.f9.a(f9Var, context, context.getResources().getString(R.string.f9y), 0L, null, 8, null);
            i9VarA.a();
            this.f431589d = i9VarA;
            this.f431590e = 1;
            u4Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectAnchorSettingController", "toggleGestureEffectSwitch " + z16, null);
            com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
            com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_ANCHOR_HAS_SWITCH_GESTURE_EFFECT_BOOLEAN_SYNC;
            Boolean bool = Boolean.TRUE;
            r2VarD.x(y2Var, bool);
            if (z16) {
                int i19 = ((zd2.v0) u4Var.business(zd2.v0.class)).f444195p;
                Pattern pattern = ah0.v.f3296a;
                i16 = i19 | 131072;
            } else {
                int i26 = ((zd2.v0) u4Var.business(zd2.v0.class)).f444195p;
                Pattern pattern2 = ah0.v.f3296a;
                i16 = i26 & (-131073);
            }
            if (((zd2.v0) u4Var.business(zd2.v0.class)).W4()) {
                kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
                rVar.j();
                kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
                qb2.dd ddVarC3 = u4Var.C3();
                if (ddVarC3 != null) {
                    qb2.dd.a(ddVarC3, ((zd2.x0) u4Var.business(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) u4Var.business(zd2.x0.class)).f444313m, i16, 131072L, 0, new t4(u4Var, z16, c0Var, rVar), 16, null);
                }
                objI = rVar.i();
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectAnchorSettingController", "toggleGestureEffectSwitch live is not started", null);
                ((zd2.v0) u4Var.business(zd2.v0.class)).n5(i16);
                objI = bool;
            }
            if (objI == aVar) {
                return aVar;
            }
            i9Var = i9VarA;
        } else {
            if (i18 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i9Var = (com.tencent.mm.plugin.finder.assist.i9) this.f431589d;
            ResultKt.throwOnFailure(obj);
            objI = obj;
        }
        boolean zBooleanValue = ((Boolean) objI).booleanValue();
        i9Var.b();
        MMSwitchBtn mMSwitchBtn = this.f431594i;
        mMSwitchBtn.setEnabled(true);
        if (zBooleanValue) {
            e4 e4Var = (e4) u4Var.controller(e4.class);
            if (e4Var != null) {
                e4Var.N3(z16);
            }
            ArrayList arrayList = this.f431595m;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((j4) it.next()).f430962e = z16;
            }
            androidx.recyclerview.widget.c2 adapter = this.f431596n.getAdapter();
            if (adapter != null) {
                i17 = 0;
                adapter.notifyItemRangeChanged(0, arrayList.size());
            } else {
                i17 = 0;
            }
            if (z16) {
                n4 n4Var = u4Var.f431881m;
                if (n4Var != null) {
                    n4Var.b();
                }
            } else {
                n4 n4Var2 = u4Var.f431881m;
                if (n4Var2 != null) {
                    n4Var2.c();
                }
            }
        } else {
            i17 = 0;
            mMSwitchBtn.setCheck(!z16);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        e4 e4Var2 = (e4) u4Var.controller(e4.class);
        linkedHashMap.put("switch_type", new Integer((e4Var2 == null || !e4Var2.f430513n) ? i17 : 1));
        linkedHashMap.put("switch_stage", new Integer(((zd2.v0) u4Var.business(zd2.v0.class)).W4() ? 2 : 1));
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).Nc("live_anchor_gesture_features_switch", "view_clk", linkedHashMap);
        return oh5.f0.f319900a;
    }
}

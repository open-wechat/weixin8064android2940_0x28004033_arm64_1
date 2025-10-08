package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.LinkedHashSet;
import java.util.Set;
import wq4.al2;
import wq4.bt2;
import wq4.li2;
import wq4.rq0;
import wq4.vs2;
import wq4.zd2;
import wq4.zi2;

/* loaded from: classes2.dex */
public final class mw extends UIComponent implements pp2.u8 {

    /* renamed from: d */
    public final oh5.g f127129d;

    /* renamed from: e */
    public final Set f127130e;

    /* renamed from: f */
    public final oh5.g f127131f;

    /* renamed from: g */
    public kotlinx.coroutines.q2 f127132g;

    /* renamed from: h */
    public final gw f127133h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mw(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127129d = oh5.h.a(new hw(this));
        this.f127130e = new LinkedHashSet();
        this.f127131f = oh5.h.a(new fw(this));
        this.f127133h = new gw(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object B3(com.tencent.mm.plugin.finder.viewmodel.component.mw r8, java.lang.String r9, java.lang.String r10, com.tencent.mm.plugin.finder.storage.FinderItem r11, com.tencent.mm.protobuf.g r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.mw.B3(com.tencent.mm.plugin.finder.viewmodel.component.mw, java.lang.String, java.lang.String, com.tencent.mm.plugin.finder.storage.FinderItem, com.tencent.mm.protobuf.g, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final al2 C3(String str) {
        boolean z16 = ((Number) com.tencent.mm.plugin.finder.storage.a20.f118939a.P().p()).intValue() == 1;
        boolean zB = kotlin.jvm.internal.o.b(str, np2.c.e(getContext()));
        int i16 = (!zB || z16) ? (zB && z16) ? 137 : ((zB || z16) && !zB && z16) ? 136 : 32 : 33;
        al2 al2Var = new al2();
        al2Var.set(7, Integer.valueOf(getContextObj().getInteger(5) | i16));
        al2Var.set(5, Integer.valueOf(i16));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfilePreloadUIC", "lastCommentScene: " + getContextObj().getInteger(5) + ", fromCommentScene: " + al2Var.getInteger(7) + ", commentScene: " + al2Var.getInteger(5), null);
        al2Var.set(0, getContextObj().getString(0));
        al2Var.set(1, getContextObj().getString(1));
        al2Var.set(2, getContextObj().getString(2));
        al2Var.set(6, Long.valueOf(getContextObj().getLong(6)));
        al2Var.set(3, getContextObj().getString(3));
        al2Var.set(4, Integer.valueOf(getContextObj().getInteger(4)));
        al2Var.set(10, Integer.valueOf(getContextObj().getInteger(10)));
        al2Var.set(8, Integer.valueOf(getContextObj().getInteger(8)));
        al2Var.set(9, getContextObj().getString(9));
        String string = getContextObj().getString(17);
        if (string == null) {
            string = "";
        }
        al2Var.set(17, string);
        String string2 = getContextObj().getString(11);
        if (string2 == null) {
            string2 = "";
        }
        al2Var.set(11, string2);
        String string3 = getContextObj().getString(12);
        al2Var.set(12, string3 != null ? string3 : "");
        al2Var.set(14, Integer.valueOf(getContextObj().getInteger(14)));
        al2Var.set(15, getContextObj().getString(15));
        al2Var.set(16, getContextObj().getString(16));
        al2Var.set(13, Boolean.valueOf(getContextObj().getBoolean(13)));
        return al2Var;
    }

    public final void D3(BaseFinderFeed baseFinderFeed) {
        boolean zContainsKey;
        li2 li2Var;
        zi2 zi2Var;
        li2 li2Var2;
        zi2 zi2Var2;
        zd2 object_extend = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        boolean z16 = false;
        if (object_extend != null && (li2Var2 = (li2) object_extend.getCustom(3)) != null && (zi2Var2 = (zi2) li2Var2.getCustom(4)) != null) {
            z16 = zi2Var2.getBoolean(0);
        }
        zd2 object_extend2 = baseFinderFeed.getFeedObject().getFeedObject().getObject_extend();
        com.tencent.mm.protobuf.g byteString = (object_extend2 == null || (li2Var = (li2) object_extend2.getCustom(3)) == null || (zi2Var = (zi2) li2Var.getCustom(4)) == null) ? null : zi2Var.getByteString(2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfilePreloadUIC", "[handlePreloadOnPlayEnd] userPageIsPreload:" + z16, null);
        if (z16) {
            String userName = baseFinderFeed.getFeedObject().getUserName();
            wq4.mj bizInfo = baseFinderFeed.getFeedObject().getBizInfo();
            Set set = this.f127130e;
            if (set.contains(userName) || bizInfo != null) {
                return;
            }
            cl2.g0 g0Var = cl2.g0.f24678a;
            kotlin.jvm.internal.o.g(userName, "userName");
            synchronized (g0Var) {
                zContainsKey = cl2.g0.f24679b.containsKey(userName);
            }
            if (zContainsKey) {
                return;
            }
            set.add(userName);
            E3(userName, "handlePreloadOnPlayEnd", baseFinderFeed.getFeedObject(), byteString);
        }
    }

    public final void E3(String str, String str2, FinderItem finderItem, com.tencent.mm.protobuf.g gVar) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfilePreloadUIC", "requestHeader:" + str + ", source:" + str2, null);
        al2 al2VarC3 = C3(str);
        vs2 vs2Var = new vs2();
        vs2Var.f412782d = str;
        String strF = np2.c.f(al2VarC3);
        vs2Var.f412788m = strF;
        vs2Var.f412784f = (wk5.i0.o(vs2Var.f412782d, strF, false, 2, null) || ((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.q0().p()).booleanValue()) ? 1 : 0;
        vs2Var.f412786h = getActivity().getIntent().getStringExtra("key_biz_username");
        bt2 bt2Var = new bt2();
        bt2Var.set(1, 1);
        bt2Var.set(0, gVar);
        vs2Var.f412791p = bt2Var;
        vs2Var.f412792q = !kotlin.jvm.internal.o.b(str, vs2Var.f412788m) ? 1 : 0;
        if (vs2Var.f412785g == 0) {
            vs2Var.f412785g = al2VarC3.getInteger(8);
        }
        g32.i4 i4Var = g32.i4.f235504a;
        rq0 rq0VarB = i4Var.b(9037, al2VarC3);
        vs2Var.f412783e = rq0VarB;
        rq0VarB.set(1, Integer.valueOf(al2VarC3.getInteger(7)));
        i4Var.h(vs2Var.f412783e, ph5.b0.c(new oh5.l(Integer.valueOf(getContextObj().getInteger(5)), Long.valueOf(i4Var.p() ? finderItem.getFeedObject().getId() : 0L))), al2VarC3);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfilePreloadUIC", "doHeaderCgi param, username: " + vs2Var.f412782d + ", viewer: " + vs2Var.f412788m + ", needFans: " + vs2Var.f412784f + ", bizName: " + vs2Var.f412786h + ", enterType: " + vs2Var.f412785g, null);
        ma5.g gVarJ = vs2Var.b().j();
        gVarJ.K(new kw(str, this, str2, finderItem, gVar));
        Activity context = getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        gVarJ.m((MMActivity) context);
    }

    public final al2 getContextObj() {
        return (al2) this.f127131f.getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        Fragment fragment = getFragment();
        FinderHomeTabFragment finderHomeTabFragment = fragment instanceof FinderHomeTabFragment ? (FinderHomeTabFragment) fragment : null;
        int i16 = finderHomeTabFragment != null ? finderHomeTabFragment.f121580p : -1;
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        h42.c cVarL3 = ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).L3(i16);
        if (cVarL3 != null) {
            cVarL3.a(this.f127133h);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onPostDestroyed() {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfilePreloadUIC", "onPostDestroyed", null);
        super.onPostDestroyed();
        kotlinx.coroutines.q2 q2Var = this.f127132g;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f127132g = null;
        this.f127130e.clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mw(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f127129d = oh5.h.a(new hw(this));
        this.f127130e = new LinkedHashSet();
        this.f127131f = oh5.h.a(new fw(this));
        this.f127133h = new gw(this);
    }
}

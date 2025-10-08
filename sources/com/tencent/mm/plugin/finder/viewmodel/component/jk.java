package com.tencent.mm.plugin.finder.viewmodel.component;

import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import wq4.al2;
import wq4.kr2;

/* loaded from: classes2.dex */
public final class jk implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fl f126787d;

    public jk(fl flVar) {
        this.f126787d = flVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException {
        ea.i iVarJ3;
        Object obj2;
        kr2 kr2Var;
        com.tencent.mm.plugin.finder.extension.reddot.j9 j9Var = (com.tencent.mm.plugin.finder.extension.reddot.j9) obj;
        fl flVar = this.f126787d;
        TabLayout tabLayout = (TabLayout) flVar.findViewById(R.id.nup);
        if (tabLayout == null || (iVarJ3 = flVar.J3(tabLayout, 4)) == null || (obj2 = iVarJ3.f219935a) == null) {
            return;
        }
        pi piVar = (pi) obj2;
        boolean z16 = flVar.getIntent().getIntExtra("FROM_SCENE_KEY", 2) == 6;
        StringBuilder sb6 = new StringBuilder("[registerRedDot] TAB_TYPE_MACHINE isShow=");
        sb6.append(j9Var != null ? Boolean.valueOf(j9Var.f99557a) : null);
        sb6.append(" isFromShareToTimeline=");
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.HomeActionBarUIC", sb6.toString(), null);
        boolean z17 = j9Var != null && j9Var.f99557a;
        ImageView imageView = piVar.f127417f;
        if (!z17 || z16) {
            flVar.f126371n = "";
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(4);
            return;
        }
        kr2 kr2Var2 = j9Var.f99558b;
        if (kr2Var2 != null && kr2Var2.f403372d == 6) {
            if (imageView != null) {
                imageView.setVisibility(4);
            }
        } else if (imageView != null) {
            imageView.setVisibility(0);
        }
        com.tencent.mm.plugin.finder.extension.reddot.ra raVar = j9Var.f99559c;
        String str = raVar != null ? raVar.field_tipsId : null;
        String str2 = str != null ? str : "";
        if (kotlin.jvm.internal.o.b(flVar.f126371n, str2) || !flVar.f126368h) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        AppCompatActivity context = flVar.getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        AppCompatActivity activity = flVar.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        d05.z zVar = d05.z.f207384a;
        fk2.f3.ob(f3Var, "2", 3, 1, 1, 2, 0, str2, null, 0L, al2VarJ3, ((FinderHomeUIC) zVar.a(activity).a(FinderHomeUIC.class)).C3(), 0, 2432, null);
        flVar.f126371n = str2;
        if (raVar == null || (kr2Var = j9Var.f99558b) == null) {
            return;
        }
        fk2.q2 q2Var = fk2.q2.f230565a;
        AppCompatActivity context2 = flVar.getActivity();
        kotlin.jvm.internal.o.g(context2, "context");
        jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) zVar.a(context2).a(jz.class) : null;
        al2 al2VarJ32 = jzVar2 != null ? jzVar2.J3() : null;
        AppCompatActivity activity2 = flVar.getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        fk2.q2.i(q2Var, "2", raVar, kr2Var, 1, al2VarJ32, 0, null, ((FinderHomeUIC) zVar.a(activity2).a(FinderHomeUIC.class)).C3(), 0, com.tencent.mm.plugin.appbrand.jsapi.nfc.r.CTRL_INDEX, null);
    }
}

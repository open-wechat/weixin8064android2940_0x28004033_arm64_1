package com.tencent.mm.plugin.finder.account.component;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.account.api.component.FinderAccountSwitchDrawer;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.oj;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import dz0.na;
import f60.x;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.json.JSONException;
import ph5.b1;
import pp2.t4;
import rg0.j1;
import wq4.xb5;
import wq4.ze5;

/* loaded from: classes2.dex */
public final class s extends UIComponent implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public View f96019d;

    /* renamed from: e, reason: collision with root package name */
    public FinderAccountSwitchDrawer f96020e;

    /* renamed from: f, reason: collision with root package name */
    public List f96021f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f96022g;

    /* renamed from: h, reason: collision with root package name */
    public WxRecyclerAdapter f96023h;

    /* renamed from: i, reason: collision with root package name */
    public final g f96024i;

    /* renamed from: m, reason: collision with root package name */
    public xb5 f96025m;

    /* renamed from: n, reason: collision with root package name */
    public String f96026n;

    /* renamed from: o, reason: collision with root package name */
    public int f96027o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f96028p;

    /* renamed from: q, reason: collision with root package name */
    public ze5 f96029q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f96024i = new g();
        this.f96029q = new ze5();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) throws JSONException {
        super.onActivityResult(i16, i17, intent);
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        String strE = np2.c.e(context);
        m2.j("MicroMsg.NewLife.FinderAccountSwitchUICForNewLife", "onActivityResult, requestCode:" + i16 + ", resultCode:" + i17 + " curFinderUserName:" + strE, null);
        if (i16 == 702) {
            if (i17 == -1) {
                ((j0) ((na) n0.c(na.class))).Ra(getActivity(), intent, 11103);
            }
        } else if (i16 == 11103 || i16 == 11104) {
            if (strE == null || wk5.n0.K(strE)) {
                return;
            }
            ((fc3.n0) ((x) n0.c(x.class))).ya("create_new_profile_succ", null, b1.d(new oh5.l("profile_finderusername", strE)), false);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        FinderAccountSwitchDrawer finderAccountSwitchDrawer = this.f96020e;
        if (!(finderAccountSwitchDrawer != null && finderAccountSwitchDrawer.q())) {
            return super.onBackPressed();
        }
        FinderAccountSwitchDrawer finderAccountSwitchDrawer2 = this.f96020e;
        if (finderAccountSwitchDrawer2 != null) {
            RecyclerViewDrawer.o(finderAccountSwitchDrawer2, false, 1, null);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        Objects.toString(bundle);
        this.f96019d = findViewById(R.id.e7x);
        TextView textView = (TextView) findViewById(R.id.e7z);
        oj.p0(textView != null ? textView.getPaint() : null);
        View view = this.f96019d;
        if (view != null) {
            view.setOnClickListener(new q(this));
        }
        ze5 ze5Var = new ze5();
        m2.k();
        this.f96029q = ze5Var;
        this.f96026n = np2.c.e(getContext());
        this.f96021f = k12.b.f285577e.m1(true);
        this.f96027o = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("FinderMultiUserQuota", 2);
        this.f96025m = null;
        this.f96028p = false;
        StringBuilder sb6 = new StringBuilder("[refreshAccountSwitch] curUserName:");
        sb6.append(this.f96026n);
        sb6.append(" account.size:");
        List list = this.f96021f;
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        sb6.append(" isCreateShow:");
        sb6.append(this.f96028p);
        sb6.append(' ');
        m2.j("MicroMsg.NewLife.FinderAccountSwitchUICForNewLife", sb6.toString(), null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        if (getActivity().isFinishing()) {
            k12.b.f285577e.l0("", "selfCenterClear");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f96024i = new g();
        this.f96029q = new ze5();
    }
}

package com.tencent.mm.plugin.kidswatch.ui.login;

import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.b;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.kidswatch.model.KidsWatchAcctInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.lk;
import cr.d1;
import dr.k0;
import fz2.c;
import gz2.d;
import gz2.k;
import hz2.e;
import hz2.i;
import hz2.j;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import rg0.j1;
import tw4.a;
import tw4.u7;
import wq4.pu3;
import yy0.i1;

@a(35)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginCardChooseUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-kidswatch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class KidsWatchLoginCardChooseUI extends MMActivity implements u0 {

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ int f134636p = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f134637e;

    /* renamed from: f, reason: collision with root package name */
    public String f134638f;

    /* renamed from: g, reason: collision with root package name */
    public String f134639g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f134640h;

    /* renamed from: i, reason: collision with root package name */
    public int f134641i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f134642m;

    /* renamed from: n, reason: collision with root package name */
    public pu3 f134643n;

    /* renamed from: o, reason: collision with root package name */
    public final g f134644o = h.a(new j(this));

    public final c K6() {
        return (c) ((n) this.f134644o).getValue();
    }

    public final void L6(pu3 pu3Var) {
        m2.j("KidsWatchLoginCardChooseUI", "reLogin:" + pu3Var + ", userName:" + pu3Var.f407647d, null);
        j1.d().a(972, this);
        String str = this.f134637e;
        if (str == null) {
            o.o("loginUrl");
            throw null;
        }
        j1.d().g(new k(str, this.f134639g, false, 2, pu3Var));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        overridePendingTransition(R.anim.f34573p, R.anim.f34702dd);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bmv;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        m2.j("KidsWatchLoginCardChooseUI", "initView", null);
        KidsWatchHeadComponent kidsWatchHeadComponent = K6().f234310d;
        String string = getString(R.string.g7l);
        o.f(string, "getString(...)");
        kidsWatchHeadComponent.setTitle(string);
        K6().f234310d.setCloseBtnCallBack(new e(this));
        String stringExtra = getIntent().getStringExtra("intent.key.login.url");
        o.d(stringExtra);
        this.f134637e = stringExtra;
        this.f134638f = getIntent().getStringExtra("intent.key.device.name");
        this.f134640h = getIntent().getBooleanExtra("intent.key.ok.reg.btn", false);
        this.f134639g = getIntent().getStringExtra("intent.key.ok.session.list");
        this.f134642m = getIntent().getBooleanExtra("intent.key.need.show.syncmsg.btn", false);
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("intent.key.kids.list");
        o.d(parcelableArrayListExtra);
        this.f134641i = parcelableArrayListExtra.size();
        StringBuilder sb6 = new StringBuilder("intent:<");
        String str = this.f134637e;
        if (str == null) {
            o.o("loginUrl");
            throw null;
        }
        sb6.append(str);
        sb6.append(", ");
        sb6.append(this.f134638f);
        sb6.append(", ");
        sb6.append(this.f134640h);
        sb6.append(", ");
        sb6.append(this.f134639g);
        sb6.append(", ");
        sb6.append(this.f134641i);
        sb6.append('>');
        m2.j("KidsWatchLoginCardChooseUI", sb6.toString(), null);
        int i16 = this.f134641i;
        for (int i17 = 0; i17 < i16; i17++) {
            AppCompatActivity context = getContext();
            o.f(context, "getContext(...)");
            KidsWatchCardLayout kidsWatchCardLayout = new KidsWatchCardLayout(context, null, 0);
            kidsWatchCardLayout.setId(i17);
            Object obj = parcelableArrayListExtra.get(i17);
            o.f(obj, "get(...)");
            kidsWatchCardLayout.setData((KidsWatchAcctInfo) obj);
            if (i17 == this.f134641i - 1) {
                fz2.a aVar = kidsWatchCardLayout.f134629f;
                ViewGroup.LayoutParams layoutParams = aVar.f234298c.getLayoutParams();
                o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                int iB = lk.b(kidsWatchCardLayout.getContext(), is4.a.B(kidsWatchCardLayout.getContext()));
                int iA = lk.a(kidsWatchCardLayout.getContext(), 8);
                if (iB >= 375) {
                    iA = lk.a(kidsWatchCardLayout.getContext(), 24);
                }
                layoutParams2.setMargins(iA, 0, iA, 0);
                aVar.f234298c.setLayoutParams(layoutParams2);
            }
            kidsWatchCardLayout.setOnClickListener(new hz2.g(this, parcelableArrayListExtra, i17));
            K6().f234309c.addView(kidsWatchCardLayout);
        }
        K6().f234312f.setOnClickListener(new hz2.h(this));
        K6().f234311e.post(new i(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        pu3 pu3Var;
        super.onActivityResult(i16, i17, intent);
        if (i16 == 30846) {
            m2.j("KidsWatchLoginCardChooseUI", "onActivityResult, " + i16 + ", " + i17, null);
            if (i17 != -1 || (pu3Var = this.f134643n) == null) {
                return;
            }
            o.d(pu3Var);
            L6(pu3Var);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
        super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        b supportActionBar = getSupportActionBar();
        o.d(supportActionBar);
        supportActionBar.o();
        setSelfNavigationBarVisible(8);
        setActionbarColor(getContext().getResources().getColor(R.color.YellowK));
        setNavigationbarColor(getContext().getResources().getColor(R.color.YellowK));
        initView();
        overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("KidsWatchLoginCardChooseUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        if (n1Var instanceof k) {
            j1.d().s(972, this);
            jz2.a aVar = jz2.a.f284892a;
            gz2.g gVar = gz2.g.f257164a;
            if (i16 == 0) {
                ez2.a[] aVarArr = ez2.a.f224688d;
                if (i17 == 0) {
                    u7.h(getContext(), getContext().getString(R.string.f48199g81));
                    gz2.c cVar = gz2.c.f257149f;
                    String str2 = this.f134637e;
                    if (str2 == null) {
                        o.o("loginUrl");
                        throw null;
                    }
                    gVar.a(cVar, str2, gz2.e.f257158e, d.f257152e, this.f134641i, i17);
                    AppCompatActivity context = getContext();
                    o.f(context, "getContext(...)");
                    aVar.a(context, "", true);
                    return;
                }
            }
            if (i16 == 4) {
                ez2.a[] aVarArr2 = ez2.a.f224688d;
                if (i17 == -9) {
                    m2.j("KidsWatchLoginCardChooseUI", i16 + ", " + i17 + ", showBlockBySpam", null);
                    ((d1) ((k0) n0.c(k0.class))).getClass();
                    i1.c(this, str, 30846);
                    return;
                }
            }
            gz2.c cVar2 = gz2.c.f257149f;
            String str3 = this.f134637e;
            if (str3 == null) {
                o.o("loginUrl");
                throw null;
            }
            gVar.a(cVar2, str3, gz2.e.f257158e, d.f257155h, this.f134641i, i17);
            m2.j("KidsWatchLoginCardChooseUI", i16 + ", " + i17 + ", showAlertWhenError", null);
            AppCompatActivity context2 = getContext();
            o.f(context2, "getContext(...)");
            aVar.d(context2, i17, str);
        }
    }
}

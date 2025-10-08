package com.tencent.mm.plugin.kidswatch.ui.login;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.b;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.RoundCornerImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import cr.d1;
import dr.k0;
import gz2.c;
import gz2.d;
import gz2.e;
import gz2.k;
import hz2.s;
import hz2.t;
import hz2.u;
import hz2.v;
import hz2.x;
import hz2.y;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import nt0.w1;
import oh5.g;
import oh5.h;
import oh5.n;
import rg0.j1;
import rt.a0;
import rt.c0;
import tw4.a;
import tw4.u7;
import yy0.i1;

@a(35)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/kidswatch/ui/login/KidsWatchLoginFirstChooseSceneUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-kidswatch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class KidsWatchLoginFirstChooseSceneUI extends MMActivity implements u0 {

    /* renamed from: g, reason: collision with root package name */
    public int f134656g;

    /* renamed from: h, reason: collision with root package name */
    public String f134657h;

    /* renamed from: i, reason: collision with root package name */
    public int f134658i;

    /* renamed from: m, reason: collision with root package name */
    public String f134659m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f134660n;

    /* renamed from: o, reason: collision with root package name */
    public RelativeLayout f134661o;

    /* renamed from: p, reason: collision with root package name */
    public CheckBox f134662p;

    /* renamed from: e, reason: collision with root package name */
    public final String f134654e = "MicroMsg.KidsWatchLoginFirstChooseSceneUI";

    /* renamed from: f, reason: collision with root package name */
    public final int f134655f = lk.a(getContext(), 16);

    /* renamed from: q, reason: collision with root package name */
    public final g f134663q = h.a(new y(this));

    public final boolean K6(String str, String str2, int i16) {
        m2.j(this.f134654e, "doLoginOK, login:" + str + ", okSession:" + str2 + ", scene:" + i16, null);
        j1.d().a(972, this);
        CheckBox checkBox = this.f134662p;
        if (checkBox == null) {
            o.o("syncMsgCb");
            throw null;
        }
        j1.d().g(new k(str, str2, checkBox.isChecked(), i16, null));
        return true;
    }

    public final fz2.g L6() {
        return (fz2.g) ((n) this.f134663q).getValue();
    }

    public final void M6() {
        WeImageView weImageView = L6().f234331g;
        if (weImageView != null) {
            weImageView.setVisibility(this.f134656g == 0 ? 0 : 8);
        }
        WeImageView weImageView2 = L6().f234333i;
        if (weImageView2 != null) {
            weImageView2.setVisibility(this.f134656g == 1 ? 0 : 8);
        }
        RelativeLayout relativeLayout = this.f134661o;
        if (relativeLayout != null) {
            relativeLayout.setVisibility((this.f134660n && this.f134656g == 0) ? 0 : 8);
        } else {
            o.o("syncMsgRl");
            throw null;
        }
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
        return R.layout.bmz;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f134657h = getIntent().getStringExtra("intent.key.login.url");
        this.f134658i = getIntent().getIntExtra("intent.key.kids.cnt", 0);
        getIntent().getStringExtra("intent.key.device.name");
        this.f134659m = getIntent().getStringExtra("intent.key.ok.session.list");
        this.f134660n = getIntent().getBooleanExtra("intent.key.need.show.syncmsg.btn", false);
        L6().f234330f.setCloseIconResId(R.drawable.bu7);
        L6().f234330f.setCloseBtnCallBack(new s(this));
        View viewFindViewById = findViewById(R.id.nuf);
        o.f(viewFindViewById, "findViewById(...)");
        this.f134661o = (RelativeLayout) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.nue);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f134662p = (CheckBox) viewFindViewById2;
        String strS = w1.s();
        RoundCornerImageView roundCornerImageView = L6().f234326b;
        int i16 = this.f134655f;
        roundCornerImageView.f198010f = i16;
        roundCornerImageView.f198011g = i16;
        ((w) ((c0) n0.c(c0.class))).getClass();
        Bitmap bitmapA = com.tencent.mm.modelavatar.g.a(strS);
        if (bitmapA == null) {
            ((w) ((a0) n0.c(a0.class))).getClass();
            bitmapA = com.tencent.mm.modelavatar.y.e(b1.da().g(strS, false), strS, false);
        }
        if (bitmapA != null) {
            L6().f234326b.setImageBitmap(bitmapA);
        }
        WeImageView weImageView = L6().f234331g;
        Object parent = weImageView != null ? weImageView.getParent() : null;
        o.e(parent, "null cannot be cast to non-null type android.view.View");
        ((View) parent).setOnClickListener(new t(this));
        WeImageView weImageView2 = L6().f234333i;
        Object parent2 = weImageView2 != null ? weImageView2.getParent() : null;
        o.e(parent2, "null cannot be cast to non-null type android.view.View");
        ((View) parent2).setOnClickListener(new u(this));
        M6();
        LinearLayout linearLayout = L6().f234329e;
        if (linearLayout != null) {
            linearLayout.setOnClickListener(new v(this));
        }
        L6().f234332h.setOnClickListener(new hz2.w(this));
        jz2.a aVar = jz2.a.f284892a;
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        aVar.c(context, L6().f234328d, L6().f234327c);
        RelativeLayout relativeLayout = this.f134661o;
        if (relativeLayout == null) {
            o.o("syncMsgRl");
            throw null;
        }
        relativeLayout.setVisibility((this.f134660n && this.f134656g == 0) ? 0 : 8);
        CheckBox checkBox = this.f134662p;
        if (checkBox == null) {
            o.o("syncMsgCb");
            throw null;
        }
        checkBox.setChecked(true);
        RelativeLayout relativeLayout2 = this.f134661o;
        if (relativeLayout2 != null) {
            relativeLayout2.setOnClickListener(new x(this));
        } else {
            o.o("syncMsgRl");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 30846) {
            m2.j(this.f134654e, "onActivityResult, " + i16 + ", " + i17, null);
            if (i17 == -1) {
                String str = this.f134657h;
                o.d(str);
                K6(str, this.f134659m, this.f134656g);
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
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
        setMMTitle("");
        initView();
        overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        int i18;
        String str2 = this.f134654e;
        m2.j(str2, "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        if (n1Var instanceof k) {
            ((k) n1Var).getClass();
            m2.j(str2, "onSceneEnd type[%d]", 972);
            j1.d().s(972, this);
            jz2.a aVar = jz2.a.f284892a;
            gz2.g gVar = gz2.g.f257164a;
            if (i16 != 0 || i17 != 0) {
                if (i16 == 4) {
                    ez2.a[] aVarArr = ez2.a.f224688d;
                    if (i17 == -9) {
                        m2.j(str2, "showBlockBySpam", null);
                        ((d1) ((k0) n0.c(k0.class))).getClass();
                        i1.c(this, str, 30846);
                        return;
                    }
                }
                c cVar = c.f257148e;
                String str3 = this.f134657h;
                o.d(str3);
                gVar.a(cVar, str3, this.f134656g == 0 ? e.f257159f : e.f257160g, d.f257155h, this.f134658i, i17);
                AppCompatActivity context = getContext();
                o.f(context, "getContext(...)");
                aVar.d(context, i17, str);
                return;
            }
            if (this.f134656g == 0) {
                m2.j(str2, "top", null);
                c cVar2 = c.f257148e;
                String str4 = this.f134657h;
                o.d(str4);
                gVar.a(cVar2, str4, e.f257159f, d.f257152e, this.f134658i, i17);
                i18 = R.string.f48198g80;
            } else {
                c cVar3 = c.f257148e;
                String str5 = this.f134657h;
                o.d(str5);
                gVar.a(cVar3, str5, e.f257160g, d.f257152e, this.f134658i, i17);
                i18 = R.string.f48199g81;
            }
            String string = getContext().getString(i18);
            o.f(string, "getString(...)");
            m2.j(str2, "Tips: ".concat(string), null);
            u7.h(getContext(), string);
            AppCompatActivity context2 = getContext();
            o.f(context2, "getContext(...)");
            aVar.a(context2, "", true);
        }
    }
}

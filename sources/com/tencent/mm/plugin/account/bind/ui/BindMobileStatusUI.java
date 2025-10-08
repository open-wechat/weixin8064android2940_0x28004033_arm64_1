package com.tencent.mm.plugin.account.bind.ui;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.modelsimple.BindWordingContent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.ui.MMWizardActivity;
import java.util.HashMap;
import java.util.Map;
import lv0.b0;
import nt0.w1;
import qz0.g2;
import qz0.h2;
import qz0.i2;
import qz0.j2;
import r53.i3;
import rg0.j1;
import rz0.p0;
import s53.h0;
import ur.d;
import vr.v1;
import wq4.pw2;

/* loaded from: classes7.dex */
public class BindMobileStatusUI extends MMWizardActivity {
    public static final /* synthetic */ int A = 0;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f68782f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f68783g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f68784h;

    /* renamed from: i, reason: collision with root package name */
    public Button f68785i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f68786m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f68787n;

    /* renamed from: o, reason: collision with root package name */
    public Boolean f68788o;

    /* renamed from: p, reason: collision with root package name */
    public Boolean f68789p;

    /* renamed from: q, reason: collision with root package name */
    public RelativeLayout f68790q;

    /* renamed from: r, reason: collision with root package name */
    public RelativeLayout f68791r;

    /* renamed from: s, reason: collision with root package name */
    public int f68792s;

    /* renamed from: t, reason: collision with root package name */
    public BindWordingContent f68793t;

    /* renamed from: u, reason: collision with root package name */
    public int f68794u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f68795v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f68796w;

    /* renamed from: x, reason: collision with root package name */
    public SharedPreferences f68797x;

    /* renamed from: y, reason: collision with root package name */
    public final HashMap f68798y;

    /* renamed from: z, reason: collision with root package name */
    public final SparseArray f68799z;

    public BindMobileStatusUI() {
        Boolean bool = Boolean.TRUE;
        this.f68788o = bool;
        this.f68789p = bool;
        this.f68798y = new HashMap();
        this.f68799z = new SparseArray(3);
    }

    public static void Q6(Context context, boolean z16, boolean z17) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
        sharedPreferences.edit().putBoolean("settings_find_me_by_mobile", z16 ^ true).commit();
        sharedPreferences.edit().putBoolean("settings_recommend_mobilefriends_to_me", z17 ^ true).commit();
        int iQ = w1.q();
        int i16 = z16 ? iQ | 512 : iQ & (-513);
        j1.u().d().w(7, Integer.valueOf(z17 ? i16 | 256 : i16 & (-257)));
        pw2 pw2Var = new pw2();
        pw2Var.f407714d = 8;
        pw2Var.f407715e = z17 ? 1 : 2;
        ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(23, pw2Var));
        pw2 pw2Var2 = new pw2();
        pw2Var2.f407714d = 7;
        pw2Var.f407715e = z16 ? 1 : 2;
        ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(23, pw2Var2));
        ((f7) ((d) ((v1) n0.c(v1.class))).aa()).Ca();
    }

    public final boolean R6(boolean z16, int i16, int i17) {
        if (z16) {
            this.f68792s = i16 | this.f68792s;
        } else {
            this.f68792s = (~i16) & this.f68792s;
        }
        this.f68798y.put(Integer.valueOf(i17), Integer.valueOf(z16 ? 1 : 2));
        String str = (String) this.f68799z.get(i17);
        if (this.f68797x != null && str != null && str.length() > 0) {
            Boolean boolValueOf = Boolean.valueOf(z16);
            if (i17 == 8 || i17 == 7) {
                boolValueOf = Boolean.valueOf(!z16);
            }
            this.f68797x.edit().putBoolean(str, boolValueOf.booleanValue()).commit();
        }
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44300k8;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f68782f = (ImageView) findViewById(R.id.f40098ai2);
        this.f68784h = (TextView) findViewById(R.id.f40096ai0);
        this.f68783g = (TextView) findViewById(R.id.ahz);
        this.f68785i = (Button) findViewById(R.id.f40097ai1);
        this.f68786m = (ImageView) findViewById(R.id.aio);
        this.f68787n = (ImageView) findViewById(R.id.ain);
        this.f68790q = (RelativeLayout) findViewById(R.id.ahw);
        this.f68791r = (RelativeLayout) findViewById(R.id.ahx);
        int i16 = this.f68794u;
        if (i16 == 0) {
            this.f68790q.setVisibility(8);
            this.f68791r.setVisibility(8);
            R6(!this.f68795v, 512, 8);
            R6(!this.f68796w, 256, 7);
        } else if (i16 == 1) {
            this.f68790q.setVisibility(0);
            this.f68790q.setBackgroundResource(R.drawable.f37767gf);
            this.f68791r.setVisibility(8);
        }
        BindWordingContent bindWordingContent = this.f68793t;
        if (bindWordingContent != null && bindWordingContent.f67137f.intValue() == 2) {
            this.f68783g.setVisibility(8);
        }
        this.f68785i.setVisibility(8);
        addTextOptionMenu(0, getString(R.string.f46412v5), new g2(this));
        if (p0.b() == dr.h0.SUCC || p0.b() == dr.h0.SUCC_UNLOAD) {
            this.f68782f.setImageResource(R.drawable.bgj);
            String str = (String) j1.u().d().l(6, null);
            if (str == null || str.equals("")) {
            }
        } else {
            this.f68782f.setImageResource(R.drawable.bgg);
            this.f68783g.setVisibility(8);
            this.f68784h.setText(getString(R.string.aft));
        }
        this.f68786m.setOnClickListener(new h2(this));
        this.f68787n.setOnClickListener(new i2(this));
        this.f68785i.setOnClickListener(new j2(this));
    }

    @Override // com.tencent.mm.ui.MMWizardActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f68797x = getSharedPreferences(getPackageName() + "_preferences", 0);
        this.f68792s = w1.q();
        SparseArray sparseArray = this.f68799z;
        sparseArray.put(8, "settings_find_me_by_mobile");
        sparseArray.put(7, "settings_recommend_mobilefriends_to_me");
        sparseArray.put(32, "settings_autoadd_mobilefriends");
        R6(false, 512, 8);
        R6(false, 256, 7);
        setMMTitle(R.string.f46703ah2);
        this.f68793t = (BindWordingContent) getIntent().getParcelableExtra("kstyle_bind_wording");
        this.f68794u = getIntent().getIntExtra("kstyle_bind_recommend_show", 0);
        this.f68795v = getIntent().getBooleanExtra("Kfind_friend_by_mobile_flag", false);
        this.f68796w = getIntent().getBooleanExtra("Krecom_friends_by_mobile_flag", false);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        N6(1);
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        j1.u().d().w(7, Integer.valueOf(this.f68792s));
        HashMap map = this.f68798y;
        for (Map.Entry entry : map.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            pw2 pw2Var = new pw2();
            pw2Var.f407714d = iIntValue;
            pw2Var.f407715e = iIntValue2;
            ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new h0(23, pw2Var));
        }
        map.clear();
        super.onPause();
    }
}

package com.tencent.mm.plugin.setting.ui.setting;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.RealAlphabetScrollBar;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class UnfamiliarContactDetailUI extends MMActivity implements com.tencent.mm.modelbase.u0 {
    public static final String C = new String(Character.toChars(123));
    public boolean A;

    /* renamed from: e */
    public boolean f151348e;

    /* renamed from: f */
    public boolean f151349f;

    /* renamed from: g */
    public boolean f151350g;

    /* renamed from: h */
    public RecyclerView f151351h;

    /* renamed from: i */
    public TextView f151352i;

    /* renamed from: m */
    public View f151353m;

    /* renamed from: n */
    public View f151354n;

    /* renamed from: o */
    public View f151355o;

    /* renamed from: p */
    public View f151356p;

    /* renamed from: q */
    public TextView f151357q;

    /* renamed from: r */
    public wo f151358r;

    /* renamed from: w */
    public cp f151363w;

    /* renamed from: z */
    public lp3.x0 f151366z;

    /* renamed from: s */
    public final HashMap f151359s = new HashMap();

    /* renamed from: t */
    public final HashMap f151360t = new HashMap();

    /* renamed from: u */
    public final ArrayList f151361u = new ArrayList();

    /* renamed from: v */
    public final HashSet f151362v = new HashSet();

    /* renamed from: x */
    public int f151364x = -1;

    /* renamed from: y */
    public final HashSet f151365y = new HashSet();
    public com.tencent.mm.ui.widget.dialog.r3 B = null;

    public static void K6(UnfamiliarContactDetailUI unfamiliarContactDetailUI, boolean z16) throws Resources.NotFoundException {
        unfamiliarContactDetailUI.getClass();
        if (z16) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(unfamiliarContactDetailUI, R.anim.df);
            animationLoadAnimation.setAnimationListener(new fo(unfamiliarContactDetailUI));
            unfamiliarContactDetailUI.f151353m.startAnimation(animationLoadAnimation);
        } else {
            Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(unfamiliarContactDetailUI, R.anim.dd);
            animationLoadAnimation2.setAnimationListener(new vo(unfamiliarContactDetailUI));
            unfamiliarContactDetailUI.f151353m.startAnimation(animationLoadAnimation2);
        }
        unfamiliarContactDetailUI.A = z16;
        if (z16) {
            unfamiliarContactDetailUI.updateOptionMenuText(1, unfamiliarContactDetailUI.getString(R.string.k2k));
        } else {
            unfamiliarContactDetailUI.updateOptionMenuText(1, unfamiliarContactDetailUI.getString(R.string.k2q));
            ((CheckBox) unfamiliarContactDetailUI.f151356p.findViewById(R.id.btf)).setChecked(false);
        }
    }

    public final void L6(List list) {
        HashMap map = this.f151359s;
        map.clear();
        HashMap map2 = this.f151360t;
        map2.clear();
        Iterator it = list.iterator();
        int i16 = 0;
        String str = null;
        while (it.hasNext()) {
            xo xoVar = (xo) it.next();
            if (C.equalsIgnoreCase(xoVar.f152202a)) {
                xoVar.f152202a = "#";
            }
            String str2 = xoVar.f152202a;
            if (!str2.equalsIgnoreCase(str)) {
                map.put(str2.toUpperCase(), Integer.valueOf(i16));
                map2.put(Integer.valueOf(i16), str2.toUpperCase());
            }
            i16++;
            str = str2;
        }
    }

    public final void M6(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UnfamiliarContactUI", "[setProgress] isVisible:%s", Boolean.valueOf(z16));
        if (z16) {
            this.B = com.tencent.mm.ui.widget.dialog.r3.g(this, getString(R.string.k2n), true, 0, null);
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.B;
        if (r3Var == null || !r3Var.isShowing()) {
            return;
        }
        this.B.dismiss();
        this.B = null;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cme;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        super.initView();
        setMMTitle(R.string.j0i);
        addTextOptionMenu(1, getString(R.string.k2q), new jo(this));
        setBackBtn(new ko(this));
        View viewFindViewById = findViewById(R.id.mpp);
        int i16 = this.f151348e ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = findViewById(R.id.mpr);
        int i17 = this.f151350g ? 0 : 8;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Integer.valueOf(i17));
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById3 = findViewById(R.id.mpq);
        int i18 = this.f151349f ? 0 : 8;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(Integer.valueOf(i18));
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/setting/ui/setting/UnfamiliarContactDetailUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f151351h = (RecyclerView) findViewById(R.id.os3);
        this.f151353m = findViewById(R.id.atj);
        this.f151352i = (TextView) findViewById(R.id.jf6);
        this.f151363w = new cp(this, this.f151362v, new lo(this));
        View viewFindViewById4 = findViewById(R.id.os0);
        this.f151354n = viewFindViewById4;
        viewFindViewById4.setOnClickListener(new no(this));
        View viewFindViewById5 = findViewById(R.id.os1);
        this.f151355o = viewFindViewById5;
        viewFindViewById5.setOnClickListener(new qo(this));
        View viewFindViewById6 = findViewById(R.id.os2);
        this.f151356p = viewFindViewById6;
        viewFindViewById6.setOnClickListener(new so(this));
        this.f151357q = (TextView) findViewById(R.id.o_q);
        this.f151351h.setLayoutManager(new LinearLayoutManager(this));
        wo woVar = new wo(this);
        this.f151358r = woVar;
        this.f151351h.setAdapter(woVar);
        ((RealAlphabetScrollBar) findViewById(R.id.os4)).setOnScrollBarTouchListener(new to(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        rg0.j1.d().a(291, this);
        this.f151348e = getIntent().getBooleanExtra("half_year_not_chat", false);
        this.f151349f = getIntent().getBooleanExtra("half_year_not_response", false);
        this.f151350g = getIntent().getBooleanExtra("has_not_same_chatroom", false);
        initView();
        lp3.x0 x0Var = new lp3.x0(this.f151348e, this.f151349f, this.f151350g, new uo(this));
        this.f151366z = x0Var;
        x0Var.f299186m = System.currentTimeMillis();
        ((uo) x0Var.f299185l).a(dp.NORMAL);
        x0Var.f299178e.postToWorker(new lp3.o0(x0Var));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        int i16 = (this.f151348e ? 1 : 0) | (this.f151350g ? 2 : 0) | (this.f151349f ? 4 : 0);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14434, Integer.valueOf(i16), Integer.valueOf(ep.f151543b), Integer.valueOf(ep.f151542a), Integer.valueOf(ep.f151547f), Integer.valueOf(ep.f151544c), Integer.valueOf(ep.f151546e), Integer.valueOf(ep.f151545d));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UnfamiliarContactUI", "[%s:%s:%s:%s:%s:%s:%s]", Integer.valueOf(i16), Integer.valueOf(ep.f151543b), Integer.valueOf(ep.f151542a), Integer.valueOf(ep.f151547f), Integer.valueOf(ep.f151544c), Integer.valueOf(ep.f151546e), Integer.valueOf(ep.f151545d));
        ep.f151542a = 0;
        ep.f151543b = 0;
        ep.f151544c = 0;
        ep.f151545d = 0;
        ep.f151546e = 0;
        ep.f151547f = 0;
        rg0.j1.d().s(291, this);
        rg0.j1.d().s(com.tencent.mm.plugin.appbrand.jsapi.pay.x.CTRL_INDEX, this.f151363w);
        lp3.x0 x0Var = this.f151366z;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UnfamiliarContactEngine", "[onDestroy] [%s:%s:%s]", Boolean.valueOf(x0Var.f299175b), Boolean.valueOf(x0Var.f299174a), Boolean.valueOf(x0Var.f299176c));
        lp3.w0 w0Var = x0Var.f299184k;
        if (w0Var != null) {
            rg0.j1.d().s(292, w0Var);
        }
        de5.b bVar = x0Var.f299187n;
        if (bVar != null) {
            bVar.b();
        }
        x0Var.f299178e.quit();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4) {
            return super.onKeyDown(i16, keyEvent);
        }
        onBackPressed();
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        int i16 = this.f151364x;
        if (-1 != i16) {
            boolean z16 = false;
            if (-1 != i16) {
                ArrayList arrayList = this.f151361u;
                xo xoVar = (xo) arrayList.get(i16);
                com.tencent.mm.storage.d3 d3Var = xoVar.f152204c;
                com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(d3Var.h1(), true);
                if (d3VarN.u2() || !d3Var.u2()) {
                    xoVar.f152204c = d3VarN;
                } else {
                    arrayList.remove(this.f151364x);
                    z16 = true;
                }
            }
            if (z16) {
                ep.f151543b++;
            }
            this.f151364x = -1;
        }
        this.f151365y.clear();
        wo woVar = this.f151358r;
        if (woVar != null) {
            woVar.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UnfamiliarContactUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str + " " + n1Var.getType(), null);
        if (i16 != 0 || i17 != 0) {
            co.a.makeText(this, getString(R.string.k2s), 1).show();
        }
        if (n1Var.getType() == 291) {
            M6(false);
            this.f151365y.clear();
            this.f151358r.notifyDataSetChanged();
        }
    }
}

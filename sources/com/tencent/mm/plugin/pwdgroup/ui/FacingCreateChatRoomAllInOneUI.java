package com.tencent.mm.plugin.pwdgroup.ui;

import android.app.ProgressDialog;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ProgressBar;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.pwdgroup.ui.widget.MMCallBackScrollView;
import com.tencent.mm.plugin.pwdgroup.ui.widget.MMKeyBoardView;
import com.tencent.mm.plugin.pwdgroup.ui.widget.MMPwdInputView;
import com.tencent.mm.plugin.report.service.c1;
import com.tencent.mm.pluginsdk.model.lbs.Location;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMScrollGridView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import nt0.n8;
import o20.g;
import r61.i;
import rg0.j1;
import rg3.a;
import ru0.c;
import ru0.e;
import sg3.f;
import sg3.h;
import sg3.j;
import sg3.k;
import sg3.l;
import sg3.m;
import sg3.n;
import sg3.o;
import sg3.p;
import sg3.r;
import sg3.s;
import sg3.t;
import sg3.u;
import sg3.y;
import tg3.d;
import tw4.e1;
import vr.v1;
import wq4.rk0;
import yt4.g0;
import yt4.h0;
import zf3.b;

/* loaded from: classes13.dex */
public class FacingCreateChatRoomAllInOneUI extends MMActivity implements u0 {

    /* renamed from: l1 */
    public static final /* synthetic */ int f145538l1 = 0;
    public y B;
    public View C;
    public TextView D;
    public MMScrollGridView E;
    public View F;
    public View G;
    public MMCallBackScrollView H;
    public ProgressDialog I;

    /* renamed from: J */
    public TextView f145539J;
    public boolean L;
    public Runnable M;
    public q3 N;
    public a R;
    public a S;
    public int T;
    public Animation U;
    public AnimationSet V;
    public Animation W;

    /* renamed from: e */
    public e f145540e;

    /* renamed from: g */
    public boolean f145542g;

    /* renamed from: h */
    public boolean f145543h;

    /* renamed from: i */
    public boolean f145544i;

    /* renamed from: m */
    public Location f145545m;

    /* renamed from: n */
    public String f145546n;

    /* renamed from: o */
    public MMPwdInputView f145547o;

    /* renamed from: p */
    public View f145548p;

    /* renamed from: q */
    public ProgressBar f145550q;

    /* renamed from: r */
    public TextView f145551r;

    /* renamed from: s */
    public MMKeyBoardView f145552s;

    /* renamed from: t */
    public TextView f145553t;

    /* renamed from: x */
    public String f145557x;

    /* renamed from: f */
    public boolean f145541f = false;

    /* renamed from: u */
    public boolean f145554u = false;

    /* renamed from: v */
    public boolean f145555v = false;

    /* renamed from: w */
    public boolean f145556w = false;

    /* renamed from: y */
    public final LinkedList f145559y = new LinkedList();

    /* renamed from: z */
    public final HashMap f145561z = new HashMap();
    public final LinkedList A = new LinkedList();
    public boolean K = false;
    public final e4 P = new e4(new k(this), false);
    public final q3 Q = new l(this);
    public final MenuItem.OnMenuItemClickListener X = new m(this);
    public final tg3.e Y = new n(this);
    public final View.OnClickListener Z = new o(this);

    /* renamed from: p0 */
    public final d f145549p0 = new p(this);

    /* renamed from: x0 */
    public final c f145558x0 = new r(this);

    /* renamed from: y0 */
    public final e4 f145560y0 = new e4(new s(this), false);

    public static void K6(FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI, int i16) {
        facingCreateChatRoomAllInOneUI.I = e1.P(facingCreateChatRoomAllInOneUI, facingCreateChatRoomAllInOneUI.getString(R.string.yv), facingCreateChatRoomAllInOneUI.getString(R.string.zq), true, true, new f(facingCreateChatRoomAllInOneUI));
        facingCreateChatRoomAllInOneUI.P6();
        String str = facingCreateChatRoomAllInOneUI.f145546n;
        String str2 = facingCreateChatRoomAllInOneUI.f145557x;
        Location location = facingCreateChatRoomAllInOneUI.f145545m;
        n8.e().g(new a(i16, str, str2, location.f179068d, location.f179069e, location.f179070f, location.f179071g, location.f179072h, location.f179073i));
    }

    public static void L6(FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI) throws Resources.NotFoundException {
        e4 e4Var = facingCreateChatRoomAllInOneUI.f145560y0;
        if (e4Var != null) {
            e4Var.d();
        }
        boolean z16 = facingCreateChatRoomAllInOneUI.f145543h;
        u uVar = u.Loading;
        if (!z16) {
            m2.s("MicroMsg.Facing.FacingCreateChatRoomAllInONeUI", "tryGetChatRoomUser location is no ready.", null);
            facingCreateChatRoomAllInOneUI.Q6(uVar);
            if (e4Var != null) {
                e4Var.c(15000L, 15000L);
                return;
            }
            return;
        }
        if (facingCreateChatRoomAllInOneUI.f145542g) {
            facingCreateChatRoomAllInOneUI.Q6(uVar);
        }
        if (facingCreateChatRoomAllInOneUI.f145543h && facingCreateChatRoomAllInOneUI.f145542g && !facingCreateChatRoomAllInOneUI.f145544i) {
            facingCreateChatRoomAllInOneUI.f145544i = true;
            facingCreateChatRoomAllInOneUI.f145542g = false;
            String str = facingCreateChatRoomAllInOneUI.f145546n;
            Location location = facingCreateChatRoomAllInOneUI.f145545m;
            facingCreateChatRoomAllInOneUI.S = new a(0, str, "", location.f179068d, location.f179069e, location.f179070f, location.f179071g, location.f179072h, location.f179073i);
            n8.e().g(facingCreateChatRoomAllInOneUI.S);
        }
    }

    public final void M6() throws Resources.NotFoundException {
        ((n20.e) ((g) n0.c(g.class))).getClass();
        this.f145540e = ru0.p.d();
        n8.e().a(i.CTRL_INDEX, this);
        getWindow().getDecorView().setSystemUiVisibility(1280);
        initView();
        c1.e(3, 10);
    }

    public final void N6() {
        e eVar;
        if (((yt4.e1) ((yt4.n0) n0.c(yt4.n0.class))).ga(h0.LOCAION, g0.f439601i, new sg3.c(this)) || (eVar = this.f145540e) == null) {
            return;
        }
        ((ru0.p) eVar).i(this.f145558x0, true);
    }

    public final void O6() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.l);
        Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(this, R.anim.k);
        animationLoadAnimation.setInterpolator(new AccelerateDecelerateInterpolator());
        animationLoadAnimation.setAnimationListener(new sg3.i(this, animationLoadAnimation2));
        animationLoadAnimation2.setAnimationListener(new j(this));
        MMPwdInputView mMPwdInputView = this.f145547o;
        if (mMPwdInputView != null) {
            mMPwdInputView.startAnimation(animationLoadAnimation);
        }
        MMKeyBoardView mMKeyBoardView = this.f145552s;
        if (mMKeyBoardView != null) {
            mMKeyBoardView.setKeyBoardEnable(false);
        }
    }

    public final void P6() {
        this.f145556w = true;
        e4 e4Var = this.P;
        if (e4Var != null) {
            e4Var.d();
        }
        n8.e().d(this.R);
    }

    public final void Q6(u uVar) throws Resources.NotFoundException {
        if (this.f145551r != null) {
            int iOrdinal = uVar.ordinal();
            if (iOrdinal == 0) {
                MMKeyBoardView mMKeyBoardView = this.f145552s;
                if (mMKeyBoardView != null) {
                    mMKeyBoardView.setKeyBoardEnable(true);
                }
                this.f145541f = false;
                this.f145550q.setVisibility(8);
                this.f145551r.setVisibility(8);
                return;
            }
            if (iOrdinal == 1) {
                MMKeyBoardView mMKeyBoardView2 = this.f145552s;
                if (mMKeyBoardView2 != null) {
                    mMKeyBoardView2.setKeyBoardEnable(false);
                }
                this.f145551r.setText(R.string.hqu);
                this.f145550q.setVisibility(0);
                this.f145551r.setVisibility(8);
                return;
            }
            if (iOrdinal == 2) {
                MMKeyBoardView mMKeyBoardView3 = this.f145552s;
                if (mMKeyBoardView3 != null) {
                    mMKeyBoardView3.setKeyBoardEnable(true);
                }
                this.f145550q.setVisibility(8);
                this.f145551r.setVisibility(0);
                this.f145551r.setText(R.string.hqr);
                O6();
                return;
            }
            if (iOrdinal != 3) {
                m2.s("MicroMsg.Facing.FacingCreateChatRoomAllInONeUI", "unknow statue tip", null);
                return;
            }
            MMKeyBoardView mMKeyBoardView4 = this.f145552s;
            if (mMKeyBoardView4 != null) {
                mMKeyBoardView4.setKeyBoardEnable(true);
            }
            this.f145550q.setVisibility(8);
            this.f145551r.setVisibility(0);
            this.f145551r.setText(R.string.hqt);
            O6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aaq;
    }

    public void hideLoading() {
        ProgressDialog progressDialog = this.I;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.I.dismiss();
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSet = new HashSet(super.importUIComponents());
        hashSet.add(b.class);
        return hashSet;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        setMMTitle(R.string.cfx);
        setBackBtn(this.X);
        setActionbarColor(getResources().getColor(R.color.a9e));
        setNavigationbarColor(getResources().getColor(R.color.a20));
        this.f145548p = findViewById(R.id.dpd);
        this.f145550q = (ProgressBar) findViewById(R.id.dpc);
        this.f145551r = (TextView) findViewById(R.id.dpe);
        this.f145552s = (MMKeyBoardView) findViewById(R.id.dpb);
        this.f145553t = (TextView) findViewById(R.id.dpa);
        MMPwdInputView mMPwdInputView = (MMPwdInputView) findViewById(R.id.dp9);
        this.f145547o = mMPwdInputView;
        mMPwdInputView.setOnFinishInputListener(this.Y);
        this.f145547o.requestFocus();
        this.f145552s.setOnInputDeleteListener(this.f145549p0);
        Q6(u.Normal);
        this.C = findViewById(R.id.dp2);
        this.D = (TextView) findViewById(R.id.dp4);
        MMScrollGridView mMScrollGridView = (MMScrollGridView) findViewById(R.id.dp3);
        this.E = mMScrollGridView;
        mMScrollGridView.setVisibility(4);
        ((Button) findViewById(R.id.dp5)).setOnClickListener(this.Z);
        this.F = findViewById(R.id.dp6);
        this.G = findViewById(R.id.dp7);
        this.D.setText(R.string.c92);
        this.H = (MMCallBackScrollView) findViewById(R.id.dpf);
        this.f145539J = (TextView) findViewById(R.id.dp_);
        this.H.setMMOnScrollListener(new sg3.d(this));
        y yVar = new y(this);
        this.B = yVar;
        this.E.setAdapter((ListAdapter) yVar);
        this.B.a(this.f145559y);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 30764) {
            if (intent == null) {
                finish();
                return;
            }
            Bundle bundleExtra = intent.getBundleExtra("result_data");
            if (bundleExtra == null || !bundleExtra.getString("go_next", "").equals("gdpr_auth_location")) {
                finish();
                return;
            }
            j1.u().d().x(y2.USERINFO_GDPR_LOCATION_PERMISSION_DESCRIBE_CONFIRM_BOOLEAN_SYNC, Boolean.TRUE);
            ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
            pp4.u.i(this, "android.permission.ACCESS_FINE_LOCATION", 64);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        customfixStatusbar(true);
        super.onCreate(bundle);
        if (cv0.c.f((String) j1.u().d().l(274436, null))) {
            ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
            if (!pp4.u.d(this, "android.permission.ACCESS_FINE_LOCATION", true)) {
                if (!((Boolean) j1.u().d().m(y2.USERINFO_GDPR_LOCATION_PERMISSION_DESCRIBE_CONFIRM_BOOLEAN_SYNC, Boolean.FALSE)).booleanValue()) {
                    c01.b.c(this, getString(R.string.gh2, k2.d()), 30764, true);
                    return;
                } else {
                    ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
                    pp4.u.i(this, "android.permission.ACCESS_FINE_LOCATION", 64);
                    return;
                }
            }
        } else {
            h70.j jVar = (h70.j) n0.c(h70.j.class);
            String string = getString(R.string.c95);
            t tVar = new t(this);
            ((g70.f) jVar).getClass();
            boolean zB = pp4.u.b(this, "android.permission.ACCESS_FINE_LOCATION", 64, null, string, tVar, Boolean.FALSE);
            m2.j("MicroMsg.Facing.FacingCreateChatRoomAllInONeUI", "summerper checkPermission checkCamera[%b]", Boolean.valueOf(zB));
            if (!zB) {
                return;
            }
        }
        M6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        Runnable runnable;
        n8.e().s(i.CTRL_INDEX, this);
        e eVar = this.f145540e;
        if (eVar != null) {
            ((ru0.p) eVar).k(this.f145558x0);
        }
        if (!this.f145555v) {
            n8.e().c(i.CTRL_INDEX);
            Location location = this.f145545m;
            if (location != null) {
                this.S = new a(2, this.f145546n, "", location.f179068d, location.f179069e, location.f179070f, location.f179071g, location.f179072h, location.f179073i);
                n8.e().g(this.S);
            }
        }
        if (this.K) {
            P6();
        }
        q3 q3Var = this.N;
        if (q3Var != null && (runnable = this.M) != null) {
            q3Var.removeCallbacks(runnable);
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        e eVar = this.f145540e;
        if (eVar != null) {
            ((ru0.p) eVar).k(this.f145558x0);
        }
        if (this.K) {
            P6();
        }
        super.onPause();
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) throws Resources.NotFoundException {
        if (iArr == null || iArr.length <= 0) {
            m2.j("MicroMsg.Facing.FacingCreateChatRoomAllInONeUI", "onRequestPermissionsResult grantResults length 0. requestCode[%d], tid[%d]", Integer.valueOf(i16), Long.valueOf(Thread.currentThread().getId()));
            return;
        }
        m2.j("MicroMsg.Facing.FacingCreateChatRoomAllInONeUI", "onRequestPermissionsResult requestCode[%d],grantResults[%d] tid[%d]", Integer.valueOf(i16), Integer.valueOf(iArr[0]), Long.valueOf(Thread.currentThread().getId()));
        if (i16 != 64) {
            return;
        }
        if (iArr[0] != 0) {
            e1.B(this, getString(R.string.hhm), getString(R.string.hht), getString(R.string.g6z), getString(R.string.aq7), false, new sg3.a(this), new sg3.b(this));
        } else {
            M6();
            N6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        N6();
        if (this.K) {
            this.f145556w = false;
            e4 e4Var = this.P;
            if (e4Var != null) {
                e4Var.c(0L, 0L);
            }
        }
        super.onResume();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws Resources.NotFoundException {
        if (n1Var.getType() != 653) {
            m2.s("MicroMsg.Facing.FacingCreateChatRoomAllInONeUI", "cpan[onSceneEnd] unknow scene type", null);
            return;
        }
        if (((em.a) ((em.k) n0.c(em.k.class))).Ca(this, i16, i17, str)) {
            return;
        }
        a aVar = (a) n1Var;
        u uVar = u.ToSimple;
        u uVar2 = u.Unknow;
        e4 e4Var = this.P;
        int i18 = aVar.f345905f;
        com.tencent.mm.modelbase.o oVar = aVar.f345904e;
        if (i18 != 0) {
            if (i18 == 3) {
                if (i16 == 0 && i17 == 0) {
                    return;
                }
                if (i17 != -431) {
                    Q6(uVar2);
                    return;
                } else {
                    Q6(uVar);
                    this.f145541f = true;
                    return;
                }
            }
            if (i18 != 1) {
                hideLoading();
                return;
            }
            if (i16 == 0 && i17 == 0) {
                hideLoading();
                String str2 = ((rk0) oVar.f66621b.f66604a).f409112g;
                this.f145555v = true;
                finish();
                Intent intent = new Intent();
                intent.putExtra("Chat_User", str2);
                intent.putExtra("enter_room_from_uri_jump", true);
                ((ur.d) ((v1) n0.c(v1.class))).f375172d.h(intent, this);
                return;
            }
            if (i17 == -432 && !this.f145554u) {
                this.f145554u = true;
                this.Q.sendEmptyMessageDelayed(10002, 3000L);
                return;
            }
            if (i17 == -23) {
                hideLoading();
                e1.x(this, getString(R.string.c94), "", getString(R.string.x1), new sg3.g(this));
                if (e4Var != null) {
                    e4Var.c(3000L, 3000L);
                    return;
                }
                return;
            }
            hideLoading();
            tl.a aVarB = tl.a.b(str);
            if (aVarB != null) {
                aVarB.c(getContext(), null, null);
            } else {
                e1.x(this, getString(R.string.hqt), "", getString(R.string.x1), new sg3.g(this));
            }
            if (e4Var != null) {
                e4Var.c(3000L, 3000L);
                return;
            }
            return;
        }
        this.f145544i = false;
        if (this.K) {
            if (e4Var != null) {
                e4Var.c(3000L, 3000L);
            }
            if (i16 == 0 && i17 == 0) {
                LinkedList linkedList = ((rk0) oVar.f66621b.f66604a).f409111f;
                if (this.N == null) {
                    this.N = new q3("FacingCreateChatRoomAllInOneUI");
                }
                Runnable runnable = this.M;
                if (runnable != null) {
                    this.N.removeCallbacks(runnable);
                }
                h hVar = new h(this, linkedList);
                this.M = hVar;
                this.N.post(hVar);
                this.f145557x = ((rk0) oVar.f66621b.f66604a).f409109d;
                return;
            }
            return;
        }
        if (i16 != 0 || i17 != 0) {
            if (i17 == -431) {
                this.f145541f = true;
                Q6(uVar);
                return;
            } else {
                this.f145541f = true;
                Q6(uVar2);
                return;
            }
        }
        Q6(u.Normal);
        this.T = this.f145553t.getHeight();
        this.U = AnimationUtils.loadAnimation(this, R.anim.b8);
        this.W = AnimationUtils.loadAnimation(this, R.anim.ay);
        AnimationSet animationSet = new AnimationSet(true);
        this.V = animationSet;
        animationSet.addAnimation(AnimationUtils.loadAnimation(this, R.anim.dt));
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 0.0f, 0.0f, -this.T);
        translateAnimation.setDuration(300L);
        this.V.addAnimation(translateAnimation);
        this.U.setDuration(200L);
        this.V.setDuration(300L);
        this.W.setDuration(300L);
        this.U.setInterpolator(new AccelerateDecelerateInterpolator());
        this.V.setInterpolator(new AccelerateDecelerateInterpolator());
        this.W.setInterpolator(new AccelerateDecelerateInterpolator());
        this.V.setFillAfter(true);
        translateAnimation.setFillAfter(true);
        this.V.setAnimationListener(new sg3.e(this));
        this.f145547o.setVisibility(4);
        this.f145547o.setAnimation(translateAnimation);
        this.f145552s.startAnimation(this.U);
        this.f145548p.startAnimation(this.U);
        this.f145553t.startAnimation(this.U);
        this.F.startAnimation(this.W);
        this.C.startAnimation(this.V);
        View view = this.F;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/pwdgroup/ui/FacingCreateChatRoomAllInOneUI", "switchToDetailUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/pwdgroup/ui/FacingCreateChatRoomAllInOneUI", "switchToDetailUI", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f145552s.setVisibility(8);
        this.f145553t.setVisibility(8);
        this.K = true;
        this.f145556w = false;
        if (e4Var != null) {
            e4Var.c(0L, 0L);
        }
    }
}

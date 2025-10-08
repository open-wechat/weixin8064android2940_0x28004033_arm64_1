package com.tencent.mm.plugin.kidswatch.ui.reg;

import android.content.Intent;
import android.os.Bundle;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.b;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.f7;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ic;
import com.tencent.mm.ui.widget.dialog.r3;
import cr.l;
import dr.e0;
import fz2.i;
import iz2.o;
import iz2.p;
import iz2.q;
import iz2.r;
import iz2.s;
import iz2.t;
import iz2.u;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import kotlin.Metadata;
import oh5.g;
import oh5.h;
import oh5.n;
import ot.e;
import ot.f;
import rg0.j1;
import tq4.tg;
import tw4.a;
import tw4.e1;
import ur.d;
import vr.v1;
import wq4.fj0;
import y45.v;
import yy0.r1;

@a(35)
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegMobileVerifyUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lcom/tencent/mm/modelbase/u0;", "Ly45/v;", "<init>", "()V", "iz2/o", "plugin-kidswatch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class KidsWatchRegMobileVerifyUI extends MMActivity implements u0, v {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f134678t = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f134679e;

    /* renamed from: f, reason: collision with root package name */
    public String f134680f;

    /* renamed from: g, reason: collision with root package name */
    public String f134681g;

    /* renamed from: h, reason: collision with root package name */
    public String f134682h;

    /* renamed from: i, reason: collision with root package name */
    public String f134683i;

    /* renamed from: m, reason: collision with root package name */
    public r3 f134684m;

    /* renamed from: o, reason: collision with root package name */
    public boolean f134686o;

    /* renamed from: p, reason: collision with root package name */
    public String f134687p;

    /* renamed from: q, reason: collision with root package name */
    public String f134688q;

    /* renamed from: r, reason: collision with root package name */
    public o f134689r;

    /* renamed from: n, reason: collision with root package name */
    public final String f134685n = "+86";

    /* renamed from: s, reason: collision with root package name */
    public final g f134690s = h.a(new iz2.v(this));

    @Override // y45.v
    public void C2(boolean z16, int i16) {
        m2.j("MicroMsg.KidsWatchRegMobileVerifyUI", "keyboard show %s, keyboardHeight %d", Boolean.valueOf(z16), Integer.valueOf(i16));
        if (!z16) {
            K6().f234355f.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = K6().f234351b.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.bottomMargin = getResources().getDimensionPixelSize(R.dimen.f36474bu);
            marginLayoutParams.topMargin = 0;
            K6().f234351b.setLayoutParams(marginLayoutParams);
            K6().f234356g.setPadding(K6().f234356g.getPaddingLeft(), K6().f234356g.getPaddingTop(), K6().f234356g.getPaddingRight(), 0);
            return;
        }
        K6().f234355f.setVisibility(8);
        ViewGroup.LayoutParams layoutParams2 = K6().f234351b.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.bottomMargin = getResources().getDimensionPixelSize(R.dimen.f36518cz);
        marginLayoutParams2.topMargin = getResources().getDimensionPixelSize(R.dimen.f36526d7);
        K6().f234351b.setLayoutParams(marginLayoutParams2);
        K6().f234356g.setPadding(K6().f234356g.getPaddingLeft(), K6().f234356g.getPaddingTop(), K6().f234356g.getPaddingRight(), i16);
        K6().f234356g.requestLayout();
    }

    public final i K6() {
        return (i) ((n) this.f134690s).getValue();
    }

    public final void L6() {
        m2.j("MicroMsg.KidsWatchRegMobileVerifyUI", "startSmsListener", null);
        o oVar = this.f134689r;
        if (oVar != null) {
            oVar.cancel();
        } else {
            this.f134689r = new o(this, 60000L, 1000L);
        }
        K6().f234360k.setEnabled(false);
        K6().f234360k.setTextColor(getContext().getResources().getColor(R.color.BW_0_Alpha_0_3_k));
        o oVar2 = this.f134689r;
        if (oVar2 != null) {
            oVar2.start();
        }
        m2.j("MicroMsg.KidsWatchRegMobileVerifyUI", "requestSms, opCode:23", null);
        j1.d().a(145, this);
        this.f134684m = e1.P(this, getString(R.string.f46545yv), getString(R.string.f48601hw3), true, true, t.f275225d);
        e eVar = (e) n0.c(e.class);
        String str = this.f134685n + this.f134680f;
        ((nt.a) eVar).getClass();
        qu0.g gVar = new qu0.g(str, 23, "", 0, "", 0);
        gVar.V(this.f134683i);
        String str2 = this.f134679e;
        if (str2 == null) {
            kotlin.jvm.internal.o.o("loginUrl");
            throw null;
        }
        ((tg) gVar.f340166d.getReqObj()).f366669a.C = str2;
        j1.d().g(gVar);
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
        return R.layout.f45237bn2;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        KidsWatchHeadComponent kidsWatchHeadComponent = K6().f234354e;
        String string = getString(R.string.g7n);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        kidsWatchHeadComponent.setTitle(string);
        K6().f234354e.setCloseBtnCallBack(new p(this));
        K6().f234356g.a(this);
        String stringExtra = getIntent().getStringExtra("intent.key.login.url");
        kotlin.jvm.internal.o.d(stringExtra);
        this.f134679e = stringExtra;
        this.f134680f = getIntent().getStringExtra("intent.key.reg.mobile");
        String stringExtra2 = getIntent().getStringExtra("intent.key.reg.nickname");
        kotlin.jvm.internal.o.d(stringExtra2);
        this.f134681g = stringExtra2;
        this.f134683i = getIntent().getStringExtra("intent.key.reg.session.id");
        this.f134686o = getIntent().getBooleanExtra("intent.key.hasSetAvatar", false);
        String stringExtra3 = getIntent().getStringExtra("intent.key.reg.head_img.file.id");
        kotlin.jvm.internal.o.d(stringExtra3);
        this.f134687p = stringExtra3;
        String stringExtra4 = getIntent().getStringExtra("intent.key.reg.head_img.aes.key");
        kotlin.jvm.internal.o.d(stringExtra4);
        this.f134688q = stringExtra4;
        L6();
        K6().f234360k.setOnClickListener(new q(this));
        K6().f234357h.addTextChangedListener(new r(this));
        K6().f234353d.setEnabled(false);
        K6().f234353d.setOnClickListener(new s(this));
        K6().f234359j.setText(this.f134680f);
        jz2.a aVar = jz2.a.f284892a;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        aVar.c(context, K6().f234358i, K6().f234351b);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        b supportActionBar = getSupportActionBar();
        kotlin.jvm.internal.o.d(supportActionBar);
        supportActionBar.o();
        setSelfNavigationBarVisible(8);
        setActionbarColor(getContext().getResources().getColor(R.color.YellowK));
        setNavigationbarColor(getContext().getResources().getColor(R.color.YellowK));
        initView();
        overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        m2.j("MicroMsg.KidsWatchRegMobileVerifyUI", "stopSmsListener", null);
        o oVar = this.f134689r;
        if (oVar != null) {
            oVar.cancel();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        K6().f234356g.a(null);
        m2.j("MicroMsg.KidsWatchRegMobileVerifyUI", "stopSmsListener", null);
        o oVar = this.f134689r;
        if (oVar != null) {
            oVar.cancel();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        K6().f234356g.a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.KidsWatchRegMobileVerifyUI", "onSceneEnd: errType = " + i16 + " errCode = " + i17 + " errMsg = " + str, null);
        r3 r3Var = this.f134684m;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (!(n1Var instanceof f)) {
            if (n1Var instanceof gz2.h) {
                m2.j("MicroMsg.KidsWatchRegMobileVerifyUI", "NetSceneExtReg", null);
                j1.d().s(5888, this);
                if (i16 != 0 || i17 != 0) {
                    gz2.f[] fVarArr = gz2.f.f257163d;
                    g0.INSTANCE.g(21256, true, true, false, "", 2, Integer.valueOf(i17));
                    r1 r1Var = new r1(i16, i17, str);
                    ((l) ((e0) n0.c(e0.class))).getClass();
                    if (new yy0.f().c(this, r1Var)) {
                        return;
                    }
                    tl.a aVarB = tl.a.b(str);
                    if (aVarB != null) {
                        aVarB.c(this, null, null);
                        return;
                    }
                    AppCompatActivity context = getContext();
                    String str2 = String.format("\u6ce8\u518c\u5931\u8d25\uff0c\u9519\u8bef\u7801(%s, %s)", Arrays.copyOf(new Object[]{Integer.valueOf(i16), Integer.valueOf(i17)}, 2));
                    kotlin.jvm.internal.o.f(str2, "format(...)");
                    e1.r(context, str2, "");
                    return;
                }
                gz2.h hVar = (gz2.h) n1Var;
                com.tencent.mm.protobuf.f fVar = hVar.f257166e.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ExtRegResponse");
                String str3 = ((fj0) fVar).f399115e;
                com.tencent.mm.protobuf.f fVar2 = hVar.f257166e.f66621b.f66604a;
                kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ExtRegResponse");
                String OpenID = ((fj0) fVar2).f399118h;
                kotlin.jvm.internal.o.f(OpenID, "OpenID");
                this.f134682h = OpenID;
                String str4 = str3 != null ? str3 : "";
                gz2.f[] fVarArr2 = gz2.f.f257163d;
                g0.INSTANCE.g(21256, true, true, false, str4, 1, 0);
                StringBuilder sb6 = new StringBuilder("gotoRegSuccessUI, nickName:");
                String str5 = this.f134681g;
                if (str5 == null) {
                    kotlin.jvm.internal.o.o("nickName");
                    throw null;
                }
                sb6.append(str5);
                sb6.append(", openId:");
                sb6.append(this.f134682h);
                m2.j("MicroMsg.KidsWatchRegMobileVerifyUI", sb6.toString(), null);
                finish();
                Intent intent = new Intent(this, (Class<?>) KidsWatchRegSuccessUI.class);
                String str6 = this.f134679e;
                if (str6 == null) {
                    kotlin.jvm.internal.o.o("loginUrl");
                    throw null;
                }
                intent.putExtra("intent.key.login.url", str6);
                String str7 = this.f134681g;
                if (str7 == null) {
                    kotlin.jvm.internal.o.o("nickName");
                    throw null;
                }
                intent.putExtra("intent.key.reg.nickname", str7);
                intent.putExtra("intent.key.reg.openid", this.f134682h);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegMobileVerifyUI", "gotoRegSuccessUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegMobileVerifyUI", "gotoRegSuccessUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                return;
            }
            return;
        }
        j1.d().s(145, this);
        qu0.g gVar = (qu0.g) ((f) n1Var);
        int iP = gVar.P();
        m2.j("MicroMsg.KidsWatchRegMobileVerifyUI", "NetSceneBindMobileForReg, opCode:" + iP, null);
        if (iP == 23) {
            if (i17 != 0) {
                if (i17 == -41) {
                    e1.i(this, R.string.hwi, R.string.hwj);
                    return;
                }
                if (i17 == -34) {
                    e1.r(this, getString(R.string.ag7), "");
                    return;
                }
                r1 r1Var2 = new r1(i16, i17, str);
                ((l) ((e0) n0.c(e0.class))).getClass();
                if (new yy0.f().c(this, r1Var2)) {
                    return;
                }
                ((f7) ((d) ((v1) n0.c(v1.class))).aa()).getClass();
                ic.a(this, i16, i17, str, 4);
                return;
            }
            return;
        }
        if (iP != 24) {
            return;
        }
        if (i17 == -212) {
            String strR = gVar.R();
            String strQ = gVar.Q();
            if (x8.K0(strR)) {
                m2.e("MicroMsg.KidsWatchRegMobileVerifyUI", "rebind but last nickname is empty", null);
            }
            String str8 = this.f134683i;
            kotlin.jvm.internal.o.d(str8);
            m2.j("MicroMsg.KidsWatchRegMobileVerifyUI", "gotoRebindUI, regSessionId:" + str8 + ", lastNickName:" + strR + ", lastHeadImgUrl:" + strQ, null);
            finish();
            Intent intent2 = new Intent(this, (Class<?>) KidsWatchRegRebindUI.class);
            String str9 = this.f134679e;
            if (str9 == null) {
                kotlin.jvm.internal.o.o("loginUrl");
                throw null;
            }
            intent2.putExtra("intent.key.login.url", str9);
            String str10 = this.f134681g;
            if (str10 == null) {
                kotlin.jvm.internal.o.o("nickName");
                throw null;
            }
            intent2.putExtra("intent.key.reg.nickname", str10);
            intent2.putExtra("intent.key.reg.last.nickname", strR);
            intent2.putExtra("intent.key.reg.last.head.img.url", strQ);
            intent2.putExtra("intent.key.reg.mobile", this.f134680f);
            intent2.putExtra("intent.key.reg.session.id", str8);
            intent2.putExtra("intent.key.hasSetAvatar", this.f134686o);
            String str11 = this.f134687p;
            if (str11 == null) {
                kotlin.jvm.internal.o.o("headImgFileID");
                throw null;
            }
            intent2.putExtra("intent.key.reg.head_img.file.id", str11);
            String str12 = this.f134688q;
            if (str12 == null) {
                kotlin.jvm.internal.o.o("headImgAesKey");
                throw null;
            }
            intent2.putExtra("intent.key.reg.head_img.aes.key", str12);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent2);
            Collections.reverse(arrayList2);
            ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegMobileVerifyUI", "gotoRebindUI", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList2.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegMobileVerifyUI", "gotoRebindUI", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return;
        }
        if (i17 != -35) {
            if (i17 != 0) {
                r1 r1Var3 = new r1(i16, i17, str);
                ((l) ((e0) n0.c(e0.class))).getClass();
                if (new yy0.f().c(this, r1Var3)) {
                    return;
                }
                String string = getString(R.string.f48200g82, Integer.valueOf(i16), Integer.valueOf(i17));
                kotlin.jvm.internal.o.f(string, "getString(...)");
                e1.r(getContext(), string, "");
                return;
            }
            StringBuilder sb7 = new StringBuilder("startExtReg, ");
            String str13 = this.f134681g;
            if (str13 == null) {
                kotlin.jvm.internal.o.o("nickName");
                throw null;
            }
            sb7.append(str13);
            sb7.append(", ");
            sb7.append(this.f134686o);
            sb7.append(", ");
            sb7.append(this.f134683i);
            sb7.append(", 4");
            m2.j("MicroMsg.KidsWatchRegMobileVerifyUI", sb7.toString(), null);
            j1.d().a(5888, this);
            String str14 = this.f134681g;
            if (str14 == null) {
                kotlin.jvm.internal.o.o("nickName");
                throw null;
            }
            String str15 = this.f134685n + this.f134680f;
            boolean z16 = this.f134686o;
            String str16 = this.f134679e;
            if (str16 == null) {
                kotlin.jvm.internal.o.o("loginUrl");
                throw null;
            }
            String str17 = this.f134687p;
            if (str17 == null) {
                kotlin.jvm.internal.o.o("headImgFileID");
                throw null;
            }
            String str18 = this.f134688q;
            if (str18 == null) {
                kotlin.jvm.internal.o.o("headImgAesKey");
                throw null;
            }
            gz2.h hVar2 = new gz2.h(str14, str15, 4, z16, str16, str17, str18);
            hVar2.K(this.f134683i);
            j1.d().g(hVar2);
            this.f134684m = e1.P(this, getString(R.string.f46545yv), getString(R.string.g8h), true, true, new u(hVar2, this));
        }
    }
}

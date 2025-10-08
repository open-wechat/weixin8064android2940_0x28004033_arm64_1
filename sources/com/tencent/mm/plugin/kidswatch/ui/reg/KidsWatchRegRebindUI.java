package com.tencent.mm.plugin.kidswatch.ui.reg;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.b;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.kidswatch.ui.login.KidsWatchHeadComponent;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.dialog.r3;
import cr.l;
import dr.e0;
import fz2.j;
import iz2.a0;
import iz2.w;
import iz2.x;
import iz2.y;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;
import rg0.j1;
import tw4.a;
import tw4.e1;
import wq4.fj0;
import wu0.f;
import yy0.r1;

@a(35)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegRebindUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-kidswatch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class KidsWatchRegRebindUI extends MMActivity implements u0 {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f134691r = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f134692e;

    /* renamed from: f, reason: collision with root package name */
    public String f134693f;

    /* renamed from: g, reason: collision with root package name */
    public String f134694g;

    /* renamed from: h, reason: collision with root package name */
    public String f134695h;

    /* renamed from: i, reason: collision with root package name */
    public String f134696i;

    /* renamed from: m, reason: collision with root package name */
    public String f134697m;

    /* renamed from: n, reason: collision with root package name */
    public String f134698n;

    /* renamed from: o, reason: collision with root package name */
    public r3 f134699o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f134700p;

    /* renamed from: q, reason: collision with root package name */
    public final g f134701q = h.a(new a0(this));

    public final j K6() {
        return (j) ((n) this.f134701q).getValue();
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
        return R.layout.f45238bn3;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle("");
        KidsWatchHeadComponent kidsWatchHeadComponent = K6().f234365e;
        String string = getString(R.string.g7n);
        o.f(string, "getString(...)");
        kidsWatchHeadComponent.setTitle(string);
        K6().f234365e.setCloseBtnCallBack(new w(this));
        String stringExtra = getIntent().getStringExtra("intent.key.reg.head_img.file.id");
        o.d(stringExtra);
        this.f134695h = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("intent.key.reg.head_img.aes.key");
        o.d(stringExtra2);
        this.f134696i = stringExtra2;
        String stringExtra3 = getIntent().getStringExtra("intent.key.login.url");
        o.d(stringExtra3);
        this.f134692e = stringExtra3;
        String stringExtra4 = getIntent().getStringExtra("intent.key.reg.mobile");
        o.d(stringExtra4);
        this.f134693f = stringExtra4;
        String stringExtra5 = getIntent().getStringExtra("intent.key.reg.nickname");
        o.d(stringExtra5);
        this.f134694g = stringExtra5;
        this.f134697m = getIntent().getStringExtra("intent.key.reg.session.id");
        this.f134700p = getIntent().getBooleanExtra("intent.key.hasSetAvatar", false);
        String stringExtra6 = getIntent().getStringExtra("intent.key.reg.last.nickname");
        String stringExtra7 = getIntent().getStringExtra("intent.key.reg.last.head.img.url");
        K6().f234367g.setText(x8.K0(stringExtra6) ? "" : stringExtra6);
        if (!x8.K0(stringExtra7)) {
            int iA = lk.a(getContext(), 16);
            f fVar = new f();
            fVar.f417294o = R.drawable.bhm;
            fVar.f417300u = iA;
            fVar.f417299t = true;
            vu0.a.b().h(stringExtra7, K6().f234366f, fVar.a());
        }
        StringBuilder sb6 = new StringBuilder("fileID:");
        String str = this.f134695h;
        if (str == null) {
            o.o("headImgFileID");
            throw null;
        }
        sb6.append(str);
        sb6.append(", aeskey:");
        String str2 = this.f134696i;
        if (str2 == null) {
            o.o("headImgAesKey");
            throw null;
        }
        sb6.append(str2);
        sb6.append(", loginUrl:");
        String str3 = this.f134692e;
        if (str3 == null) {
            o.o("loginUrl");
            throw null;
        }
        sb6.append(str3);
        sb6.append(", nickName:");
        String str4 = this.f134694g;
        if (str4 == null) {
            o.o("nickName");
            throw null;
        }
        sb6.append(str4);
        sb6.append(", regSessionId:");
        sb6.append(this.f134697m);
        sb6.append(", hasSetAvatar:");
        sb6.append(this.f134700p);
        sb6.append(", lastNickName:");
        sb6.append(stringExtra6);
        sb6.append(", lastImgUrl:");
        sb6.append(stringExtra7);
        m2.j("MicroMsg.KidsWatchRegRebindUI", sb6.toString(), null);
        K6().f234368h.setOnClickListener(new x(this));
        K6().f234364d.setOnClickListener(new y(this));
        jz2.a aVar = jz2.a.f284892a;
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        aVar.c(context, K6().f234363c, K6().f234362b);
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
        if (n1Var instanceof gz2.h) {
            m2.j("MicroMsg.KidsWatchRegRebindUI", "errType:" + i16 + ", errCode:" + i17 + ", errMsg:" + str, null);
            r3 r3Var = this.f134699o;
            if (r3Var != null) {
                r3Var.dismiss();
            }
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
                String string = getString(R.string.f48200g82, Integer.valueOf(i16), Integer.valueOf(i17));
                o.f(string, "getString(...)");
                e1.r(getContext(), string, "");
                return;
            }
            gz2.h hVar = (gz2.h) n1Var;
            com.tencent.mm.protobuf.f fVar = hVar.f257166e.f66621b.f66604a;
            o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ExtRegResponse");
            String str2 = ((fj0) fVar).f399115e;
            com.tencent.mm.protobuf.f fVar2 = hVar.f257166e.f66621b.f66604a;
            o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ExtRegResponse");
            String OpenID = ((fj0) fVar2).f399118h;
            o.f(OpenID, "OpenID");
            this.f134698n = OpenID;
            String str3 = str2 != null ? str2 : "";
            gz2.f[] fVarArr2 = gz2.f.f257163d;
            g0.INSTANCE.g(21256, true, true, false, str3, 1, 0);
            StringBuilder sb6 = new StringBuilder("gotoRegSuccessUI, nickName:");
            String str4 = this.f134694g;
            if (str4 == null) {
                o.o("nickName");
                throw null;
            }
            sb6.append(str4);
            sb6.append(", openId:");
            sb6.append(this.f134698n);
            m2.j("MicroMsg.KidsWatchRegRebindUI", sb6.toString(), null);
            Intent intent = new Intent(this, (Class<?>) KidsWatchRegSuccessUI.class);
            String str5 = this.f134692e;
            if (str5 == null) {
                o.o("loginUrl");
                throw null;
            }
            intent.putExtra("intent.key.login.url", str5);
            String str6 = this.f134694g;
            if (str6 == null) {
                o.o("nickName");
                throw null;
            }
            intent.putExtra("intent.key.reg.nickname", str6);
            intent.putExtra("intent.key.reg.openid", this.f134698n);
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegRebindUI", "gotoRegSuccessUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/kidswatch/ui/reg/KidsWatchRegRebindUI", "gotoRegSuccessUI", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}

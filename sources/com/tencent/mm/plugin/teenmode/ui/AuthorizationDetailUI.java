package com.tencent.mm.plugin.teenmode.ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/teenmode/ui/AuthorizationDetailUI;", "Lcom/tencent/mm/ui/MMActivity;", "Ll44/g0;", "<init>", "()V", "com/tencent/mm/plugin/teenmode/ui/e", "plugin-teenmode_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class AuthorizationDetailUI extends MMActivity implements l44.g0 {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f162896u = 0;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f162897e = oh5.h.a(new g(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f162898f = oh5.h.a(new m(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f162899g = oh5.h.a(new t(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f162900h = oh5.h.a(new u(this));

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f162901i = oh5.h.a(new f(this));

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f162902m = oh5.h.a(new k(this));

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f162903n = oh5.h.a(new j(this));

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f162904o = oh5.h.a(new l(this));

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f162905p = oh5.h.a(new v(this));

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f162906q = oh5.h.a(new i(this));

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f162907r = oh5.h.a(new h(this));

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f162908s = oh5.h.a(new s(this));

    /* renamed from: t, reason: collision with root package name */
    public final e f162909t = new e(null, 1, null);

    public final rn0.q K6() {
        return (rn0.q) ((oh5.n) this.f162897e).getValue();
    }

    public final long L6() {
        return ((Number) ((oh5.n) this.f162898f).getValue()).longValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e1 A[PHI: r15 r16
  0x00e1: PHI (r15v1 java.lang.Integer) = (r15v0 java.lang.Integer), (r15v5 java.lang.Integer) binds: [B:67:0x00df, B:33:0x007c] A[DONT_GENERATE, DONT_INLINE]
  0x00e1: PHI (r16v2 l44.b) = (r16v1 l44.b), (r16v5 l44.b) binds: [B:67:0x00df, B:33:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M6() {
        /*
            Method dump skipped, instructions count: 915
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.teenmode.ui.AuthorizationDetailUI.M6():void");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cy8;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!getIntent().getBooleanExtra("intent_extra_need_anim", false)) {
            overridePendingTransition(0, 0);
        }
        setMMTitle("");
        hideActionbarLine();
        setActionbarColor(getResources().getColor(R.color.aaw));
        setBackBtn(new n(this));
        nt0.w1.s();
        String stringExtra = getIntent().getStringExtra("intent_extra_guardian_username");
        String stringExtra2 = getIntent().getStringExtra("intent_extra_ward_username");
        String stringExtra3 = getIntent().getStringExtra("intent_extra_cdn_img_path");
        e eVar = this.f162909t;
        eVar.f295735b = stringExtra3;
        nh5.a.d(null, stringExtra);
        nh5.a.d(null, stringExtra2);
        ((Button) ((oh5.n) this.f162901i).getValue()).setOnClickListener(new p(this, stringExtra2));
        ((Button) ((oh5.n) this.f162902m).getValue()).setOnClickListener(new q(this));
        eVar.f295740g = (TextView) findViewById(R.id.f40032a94);
        eVar.f295741h = (TextView) findViewById(R.id.a8u);
        eVar.f295742i = (LinearLayout) findViewById(R.id.a8y);
        eVar.f295743j = (ImageView) findViewById(R.id.f40028a90);
        eVar.f295744k = (ImageView) findViewById(R.id.a8z);
        eVar.f295745l = (TextView) findViewById(R.id.f40029a91);
        eVar.f295746m = (WeImageView) findViewById(R.id.a8w);
        tn0.e eVar2 = (tn0.e) K6().x(tn0.e.class);
        eVar.f295734a = K6();
        eVar.f295736c = getIntent().getLongExtra("intent_extra_request_time", 0L);
        n44.c cVarA = n44.j.f308728a.a();
        int i16 = eVar2.f365977d;
        String str = eVar2.f365976c;
        kotlin.jvm.internal.o.d(str);
        l44.e0 e0VarX0 = cVarA.x0(i16, str, L6());
        eVar.f163073n = e0VarX0;
        eVar.f295737d = e0VarX0;
        eVar.f295738e = stringExtra;
        eVar.f295739f = stringExtra2;
        M6();
        ((l44.a0) bv4.n0.c(l44.a0.class)).Cc(this);
    }

    @Override // l44.g0
    public void onDataChanged() {
        tn0.e eVar = (tn0.e) K6().x(tn0.e.class);
        n44.c cVarA = n44.j.f308728a.a();
        int i16 = eVar.f365977d;
        String str = eVar.f365976c;
        kotlin.jvm.internal.o.d(str);
        l44.e0 e0VarX0 = cVarA.x0(i16, str, L6());
        e eVar2 = this.f162909t;
        eVar2.f163073n = e0VarX0;
        eVar2.f295737d = eVar2.f163073n;
        ah0.v.V(new r(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ((l44.c) ((oh5.n) this.f162908s).getValue()).getClass();
        ((l44.a0) bv4.n0.c(l44.a0.class)).Bc(this);
        super.onDestroy();
    }
}

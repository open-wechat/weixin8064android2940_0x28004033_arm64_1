package com.tencent.mm.plugin.setting.ui.setting;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/ColorfulSelfQRCodeUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
@rg0.a2
@tw4.a(32)
@p55.d(0)
/* loaded from: classes9.dex */
public final class ColorfulSelfQRCodeUI extends MMSecDataActivity implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int D = 0;
    public tw4.d5 C;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f150750e = oh5.h.a(new x0(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f150751f = oh5.h.a(new w0(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f150752g = oh5.h.a(new j2(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f150753h = oh5.h.a(new q1(this));

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f150754i = oh5.h.a(new v1(this));

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f150755m = oh5.h.a(new b1(this));

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f150756n = oh5.h.a(new a1(this));

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f150757o = oh5.h.a(new k1(this));

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f150758p = oh5.h.a(new b2(this));

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f150759q = oh5.h.a(new y0(this));

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f150760r = oh5.h.a(new a2(this));

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f150761s = oh5.h.a(new c2(this));

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f150762t = oh5.h.a(new h2(this));

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f150763u = oh5.h.a(new d2(this));

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f150764v = oh5.h.a(new e2(this));

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f150765w = oh5.h.a(new f2(this));

    /* renamed from: x, reason: collision with root package name */
    public final rp3.y f150766x = new rp3.y(this, new s1(this));

    /* renamed from: y, reason: collision with root package name */
    public final Set f150767y = new LinkedHashSet();

    /* renamed from: z, reason: collision with root package name */
    public List f150768z = new ArrayList();
    public final com.tencent.mm.sdk.platformtools.e4 A = new com.tencent.mm.sdk.platformtools.e4(new w1(this), true);
    public final ht4.o0 B = new j1(this);

    public static final void L6(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        tw4.e1.J(colorfulSelfQRCodeUI, true, colorfulSelfQRCodeUI.getString(R.string.i2g), colorfulSelfQRCodeUI.getString(R.string.i2h), colorfulSelfQRCodeUI.getString(R.string.i2i), colorfulSelfQRCodeUI.getString(R.string.f46319sg), new e1(colorfulSelfQRCodeUI), null).f198404g.setTextColor(colorfulSelfQRCodeUI.getResources().getColor(R.color.f35373ac));
    }

    public static final void M6(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        colorfulSelfQRCodeUI.getClass();
        ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).ma(colorfulSelfQRCodeUI, new h1(colorfulSelfQRCodeUI), new i1(colorfulSelfQRCodeUI));
    }

    public final Bitmap N6() {
        View viewFindViewById = findViewById(R.id.f42798lf2);
        Bitmap bitmapW = com.tencent.mm.sdk.platformtools.x.W(findViewById(R.id.lew));
        viewFindViewById.setBackground(new BitmapDrawable(getResources(), bitmapW));
        Bitmap bitmapW2 = com.tencent.mm.sdk.platformtools.x.W(viewFindViewById);
        viewFindViewById.setBackgroundColor(0);
        bitmapW.recycle();
        kotlin.jvm.internal.o.d(bitmapW2);
        return bitmapW2;
    }

    public final TextView O6() {
        return (TextView) ((oh5.n) this.f150759q).getValue();
    }

    public final TextView P6() {
        return (TextView) ((oh5.n) this.f150760r).getValue();
    }

    public final void Q6() {
        s53.q qVarSa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).sa();
        com.tencent.mm.storage.s6 s6Var = qVarSa instanceof com.tencent.mm.storage.s6 ? (com.tencent.mm.storage.s6) qVarSa : null;
        if (s6Var == null) {
            return;
        }
        try {
            int iS0 = s6Var.S0();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorfulSelfQRCodeUI", "initView, newCount = %s", Integer.valueOf(iS0));
            if (iS0 > 0) {
                ((LinearLayout) ((oh5.n) this.f150761s).getValue()).setVisibility(0);
                ((rd5.t0) rd5.t0.f344539d).g(new c1(2L));
                ((TextView) ((oh5.n) this.f150762t).getValue()).setText(getString(R.string.f48760ih4, String.valueOf(iS0)));
                ((LinearLayout) ((oh5.n) this.f150761s).getValue()).setOnClickListener(new i2(this));
                List listD1 = s6Var.d1(3);
                this.f150768z = listD1;
                if (((ArrayList) listD1).size() >= 3) {
                    R6((com.tencent.mm.storage.q6) ((ArrayList) this.f150768z).get(2), (com.tencent.mm.storage.q6) ((ArrayList) this.f150768z).get(1), (com.tencent.mm.storage.q6) ((ArrayList) this.f150768z).get(0));
                } else if (((ArrayList) this.f150768z).size() >= 2) {
                    R6((com.tencent.mm.storage.q6) ((ArrayList) this.f150768z).get(1), (com.tencent.mm.storage.q6) ((ArrayList) this.f150768z).get(0), null);
                } else if (((ArrayList) this.f150768z).size() >= 1) {
                    R6((com.tencent.mm.storage.q6) ((ArrayList) this.f150768z).get(0), null, null);
                } else {
                    R6(null, null, null);
                }
            } else {
                ((LinearLayout) ((oh5.n) this.f150761s).getValue()).setVisibility(4);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Setting.ColorfulSelfQRCodeUI", "updateNewFriendData, e = %s", e16);
        }
    }

    public final void R6(com.tencent.mm.storage.q6 q6Var, com.tencent.mm.storage.q6 q6Var2, com.tencent.mm.storage.q6 q6Var3) {
        Set set = this.f150767y;
        oh5.g gVar = this.f150763u;
        if (q6Var != null) {
            ((ImageView) ((oh5.n) gVar).getValue()).setVisibility(0);
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa((ImageView) ((oh5.n) gVar).getValue(), q6Var.field_talker);
            String field_talker = q6Var.field_talker;
            kotlin.jvm.internal.o.f(field_talker, "field_talker");
            set.add(field_talker);
        } else {
            ((ImageView) ((oh5.n) gVar).getValue()).setVisibility(8);
        }
        oh5.g gVar2 = this.f150764v;
        if (q6Var2 != null) {
            ((ImageView) ((oh5.n) gVar2).getValue()).setVisibility(0);
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa((ImageView) ((oh5.n) gVar2).getValue(), q6Var2.field_talker);
            String field_talker2 = q6Var2.field_talker;
            kotlin.jvm.internal.o.f(field_talker2, "field_talker");
            set.add(field_talker2);
        } else {
            ((ImageView) ((oh5.n) gVar2).getValue()).setVisibility(8);
        }
        oh5.g gVar3 = this.f150765w;
        if (q6Var3 == null) {
            ((ImageView) ((oh5.n) gVar3).getValue()).setVisibility(8);
            return;
        }
        ((ImageView) ((oh5.n) gVar3).getValue()).setVisibility(0);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa((ImageView) ((oh5.n) gVar3).getValue(), q6Var3.field_talker);
        String field_talker3 = q6Var3.field_talker;
        kotlin.jvm.internal.o.f(field_talker3, "field_talker");
        set.add(field_talker3);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44766zp;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        oh5.f0 f0Var;
        qo4.l1.f(this);
        super.onCreate(bundle);
        setActionbarColor(0);
        getWindow().getDecorView().setSystemUiVisibility(1792);
        s35.n.e(getWindow());
        setNavigationbarColor(getResources().getColor(R.color.a9e));
        setMMTitle("");
        hideActionbarLine();
        getWindow().setFlags(201327616, 201327616);
        setLightNavigationbarIcon();
        com.tencent.mm.ui.oj.p0(((TextView) ((oh5.n) this.f150755m).getValue()).getPaint());
        addIconOptionMenu(0, R.raw.icons_outlined_more, new l1(this));
        setBackBtn(new m1(this));
        ((TextView) ((oh5.n) this.f150758p).getValue()).setOnClickListener(new n1(this));
        O6().setOnClickListener(new o1(this));
        P6().setOnClickListener(new p1(this));
        s53.q qVarSa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).sa();
        com.tencent.mm.storage.s6 s6Var = qVarSa instanceof com.tencent.mm.storage.s6 ? (com.tencent.mm.storage.s6) qVarSa : null;
        if (s6Var != null) {
            s6Var.add(this.B);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Setting.ColorfulSelfQRCodeUI", "add fmsgChange error", null);
        }
        v vVar = (v) d05.z.f207384a.a(this).a(v.class);
        ImageView imageView = (ImageView) ((oh5.n) this.f150751f).getValue();
        kotlin.jvm.internal.o.f(imageView, "<get-avatarImgView>(...)");
        vVar.getClass();
        vVar.f152085e = imageView;
        ImageView imageView2 = (ImageView) ((oh5.n) this.f150754i).getValue();
        kotlin.jvm.internal.o.f(imageView2, "<get-qrImgView>(...)");
        vVar.f152086f = imageView2;
        TextView textView = (TextView) ((oh5.n) this.f150757o).getValue();
        kotlin.jvm.internal.o.f(textView, "<get-hintTv>(...)");
        vVar.f152088h = textView;
        TextView textView2 = (TextView) ((oh5.n) this.f150752g).getValue();
        kotlin.jvm.internal.o.f(textView2, "<get-usernameTv>(...)");
        vVar.f152089i = textView2;
        TextView textView3 = (TextView) ((oh5.n) this.f150753h).getValue();
        kotlin.jvm.internal.o.f(textView3, "<get-localTv>(...)");
        vVar.f152090m = textView3;
        ImageView imageView3 = (ImageView) ((oh5.n) this.f150750e).getValue();
        kotlin.jvm.internal.o.f(imageView3, "<get-bgImgView>(...)");
        vVar.f152087g = imageView3;
        vVar.f152096s = new t1(this);
        vVar.f152098u = new u1(this);
        vVar.N3(false);
        Q6();
        yp3.d.a(yp3.d.f438354a, 1, ((v) component(v.class)).K3(), null, null, 12, null);
        rg0.j1.d().a(x61.r0.CTRL_INDEX, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0058  */
    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDestroy() {
        /*
            r8 = this;
            super.onDestroy()
            java.util.List r0 = r8.f150768z
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            java.lang.String r1 = "MicroMsg.Setting.ColorfulSelfQRCodeUI"
            java.lang.Class<r53.i3> r2 = r53.i3.class
            r3 = 0
            if (r0 == 0) goto L52
            wg0.a r0 = rg0.j1.s(r2)
            r53.i3 r0 = (r53.i3) r0
            com.tencent.mm.plugin.messenger.foundation.u1 r0 = (com.tencent.mm.plugin.messenger.foundation.u1) r0
            s53.q r0 = r0.sa()
            boolean r4 = r0 instanceof com.tencent.mm.storage.s6
            if (r4 == 0) goto L27
            com.tencent.mm.storage.s6 r0 = (com.tencent.mm.storage.s6) r0
            goto L28
        L27:
            r0 = r3
        L28:
            if (r0 != 0) goto L2b
            goto L7f
        L2b:
            java.util.Set r4 = r8.f150767y
            java.util.Iterator r4 = r4.iterator()
        L31:
            boolean r5 = r4.hasNext()
            if (r5 == 0) goto L52
            java.lang.Object r5 = r4.next()
            java.lang.String r5 = (java.lang.String) r5
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r5)
            if (r6 == 0) goto L44
            goto L31
        L44:
            java.lang.String r6 = "onDestroy, unsetNew item.field_talker = %s,"
            java.lang.Object[] r7 = new java.lang.Object[]{r5}
            com.tencent.mm.sdk.platformtools.m2.j(r1, r6, r7)
            r0.e1(r5)
            goto L31
        L52:
            boolean r0 = rg0.j1.a()
            if (r0 == 0) goto L7f
            wg0.a r0 = rg0.j1.s(r2)
            r53.i3 r0 = (r53.i3) r0
            com.tencent.mm.plugin.messenger.foundation.u1 r0 = (com.tencent.mm.plugin.messenger.foundation.u1) r0
            s53.q r0 = r0.sa()
            boolean r2 = r0 instanceof com.tencent.mm.storage.s6
            if (r2 == 0) goto L6b
            com.tencent.mm.storage.s6 r0 = (com.tencent.mm.storage.s6) r0
            goto L6c
        L6b:
            r0 = r3
        L6c:
            if (r0 == 0) goto L76
            ht4.o0 r2 = r8.B
            r0.remove(r2)
            oh5.f0 r0 = oh5.f0.f319900a
            goto L77
        L76:
            r0 = r3
        L77:
            if (r0 != 0) goto L7f
            java.lang.String r0 = "remove fmsgChange error"
            com.tencent.mm.sdk.platformtools.m2.e(r1, r0, r3)
        L7f:
            java.lang.Class<com.tencent.mm.plugin.setting.ui.setting.v> r0 = com.tencent.mm.plugin.setting.ui.setting.v.class
            androidx.lifecycle.c1 r0 = r8.component(r0)
            com.tencent.mm.plugin.setting.ui.setting.v r0 = (com.tencent.mm.plugin.setting.ui.setting.v) r0
            int r3 = r0.K3()
            yp3.d r1 = yp3.d.f438354a
            r2 = 33
            r4 = 0
            r5 = 0
            r6 = 12
            r7 = 0
            yp3.d.a(r1, r2, r3, r4, r5, r6, r7)
            com.tencent.mm.modelbase.s1 r0 = rg0.j1.d()
            r1 = 168(0xa8, float:2.35E-43)
            r0.s(r1, r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.ColorfulSelfQRCodeUI.onDestroy():void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        long jK = nt0.w1.k();
        StringBuilder sb6 = new StringBuilder();
        long j16 = 2 & jK;
        sb6.append(j16);
        sb6.append(",extstatus:");
        sb6.append(jK);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Setting.ColorfulSelfQRCodeUI", sb6.toString(), null);
        oh5.g gVar = this.f150756n;
        oh5.g gVar2 = this.f150754i;
        if (j16 != 0) {
            ((LinearLayout) ((oh5.n) gVar).getValue()).setVisibility(0);
            ((ImageView) ((oh5.n) gVar2).getValue()).setVisibility(8);
            P6().setEnabled(false);
            O6().setEnabled(false);
            removeAllOptionMenu();
        } else {
            ((ImageView) ((oh5.n) gVar2).getValue()).setVisibility(0);
            ((LinearLayout) ((oh5.n) gVar).getValue()).setVisibility(8);
            P6().setEnabled(true);
            O6().setEnabled(true);
            addIconOptionMenu(0, R.raw.icons_outlined_more, new z0(this));
        }
        View viewFindViewById = findViewById(R.id.f42798lf2);
        viewFindViewById.post(new v0(viewFindViewById, this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r10, int r11, java.lang.String r12, com.tencent.mm.modelbase.n1 r13) throws android.content.res.Resources.NotFoundException {
        /*
            r9 = this;
            boolean r10 = r13 instanceof w80.a2
            if (r10 == 0) goto Ldd
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "onSceneEnd INetSceneGetQRCode get word:"
            r10.<init>(r11)
            w80.a2 r13 = (w80.a2) r13
            nv0.a r13 = (nv0.a) r13
            java.lang.String r11 = r13.f314790g
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            java.lang.String r11 = "MicroMsg.Setting.ColorfulSelfQRCodeUI"
            r12 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r11, r10, r12)
            java.lang.String r4 = r13.f314790g
            if (r4 == 0) goto Ldd
            tw4.d5 r10 = r9.C
            r13 = 0
            if (r10 == 0) goto L30
            boolean r10 = r10.isShowing()
            r0 = 1
            if (r10 != r0) goto L30
            goto L31
        L30:
            r0 = r13
        L31:
            if (r0 == 0) goto L4c
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r13 = "showRevokeBanner get word:"
            r10.<init>(r13)
            r10.append(r4)
            java.lang.String r13 = " but has show"
            r10.append(r13)
            java.lang.String r10 = r10.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r11, r10, r12)
            goto Ldd
        L4c:
            tw4.d5 r10 = r9.C
            if (r10 == 0) goto L53
            r10.dismiss()
        L53:
            r9.C = r12
            androidx.appcompat.app.AppCompatActivity r0 = r9.getContext()
            r1 = 1
            r2 = 2131691179(0x7f0f06ab, float:1.9011423E38)
            android.content.res.Resources r10 = r9.getResources()
            r11 = 2131100096(0x7f0601c0, float:1.7812564E38)
            int r3 = r10.getColor(r11)
            r5 = 2131691090(0x7f0f0652, float:1.9011242E38)
            com.tencent.mm.plugin.setting.ui.setting.g2 r6 = new com.tencent.mm.plugin.setting.ui.setting.g2
            r6.<init>(r9)
            r7 = 0
            r8 = 0
            tw4.d5 r10 = com.tencent.mm.ui.widget.dialog.v3.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            android.view.View r11 = r10.getContentView()
            r0 = 2131321426(0x7f096252, float:1.8261474E38)
            android.view.View r11 = r11.findViewById(r0)
            r11.setBackgroundColor(r13)
            r9.C = r10
            android.view.View r10 = r10.getContentView()
            if (r10 == 0) goto L93
            r11 = 2131321369(0x7f096219, float:1.8261359E38)
            android.view.View r12 = r10.findViewById(r11)
        L93:
            if (r12 != 0) goto L96
            goto Ldd
        L96:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.lang.ThreadLocal r11 = je0.c.f279565a
            r11 = 8
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r10.add(r11)
            java.util.Collections.reverse(r10)
            java.lang.Object[] r1 = r10.toArray()
            java.lang.String r2 = "com/tencent/mm/plugin/setting/ui/setting/ColorfulSelfQRCodeUI"
            java.lang.String r3 = "showRevokeBanner"
            java.lang.String r4 = "(Ljava/lang/String;)V"
            java.lang.String r5 = "android/view/View_EXEC_"
            java.lang.String r6 = "setVisibility"
            java.lang.String r7 = "(I)V"
            r0 = r12
            ie0.a.d(r0, r1, r2, r3, r4, r5, r6, r7)
            java.lang.Object r10 = r10.get(r13)
            java.lang.Integer r10 = (java.lang.Integer) r10
            int r10 = r10.intValue()
            r12.setVisibility(r10)
            java.lang.String r1 = "com/tencent/mm/plugin/setting/ui/setting/ColorfulSelfQRCodeUI"
            java.lang.String r2 = "showRevokeBanner"
            java.lang.String r3 = "(Ljava/lang/String;)V"
            java.lang.String r4 = "android/view/View_EXEC_"
            java.lang.String r5 = "setVisibility"
            java.lang.String r6 = "(I)V"
            ie0.a.f(r0, r1, r2, r3, r4, r5, r6)
        Ldd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.ColorfulSelfQRCodeUI.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }

    @Override // com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(v.class);
        set.add(op3.a.class);
    }
}

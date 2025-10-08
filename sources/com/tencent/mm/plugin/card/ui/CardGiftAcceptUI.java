package com.tencent.mm.plugin.card.ui;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import android.view.animation.ScaleAnimation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;

@tw4.a(7)
/* loaded from: classes10.dex */
public class CardGiftAcceptUI extends MMActivity implements View.OnClickListener, com.tencent.mm.modelbase.u0 {
    public gm1.n0 A;
    public gm1.y B;

    /* renamed from: e, reason: collision with root package name */
    public String f89411e;

    /* renamed from: f, reason: collision with root package name */
    public int f89412f;

    /* renamed from: g, reason: collision with root package name */
    public String f89413g;

    /* renamed from: h, reason: collision with root package name */
    public String f89414h;

    /* renamed from: i, reason: collision with root package name */
    public RelativeLayout f89415i;

    /* renamed from: m, reason: collision with root package name */
    public RelativeLayout f89416m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f89417n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f89418o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f89419p;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f89420q;

    /* renamed from: r, reason: collision with root package name */
    public Button f89421r;

    /* renamed from: s, reason: collision with root package name */
    public LinearLayout f89422s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f89423t;

    /* renamed from: u, reason: collision with root package name */
    public LinearLayout f89424u;

    /* renamed from: v, reason: collision with root package name */
    public TextView f89425v;

    /* renamed from: w, reason: collision with root package name */
    public ImageView f89426w;

    /* renamed from: x, reason: collision with root package name */
    public ImageView f89427x;

    /* renamed from: y, reason: collision with root package name */
    public RelativeLayout f89428y;

    /* renamed from: z, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f89429z = null;

    public final void K6() {
        rg0.j1.n().f345592b.g(new gm1.y(this.f89412f, this.f89411e, this.f89414h, Boolean.FALSE));
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f89429z;
        if (r3Var != null) {
            r3Var.show();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44399pg;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f89415i = (RelativeLayout) findViewById(R.id.b_1);
        this.f89416m = (RelativeLayout) findViewById(R.id.b__);
        this.f89417n = (ImageView) findViewById(R.id.b_b);
        this.f89418o = (TextView) findViewById(R.id.b_c);
        this.f89419p = (TextView) findViewById(R.id.b_8);
        this.f89420q = (ImageView) findViewById(R.id.f41860hn1);
        this.f89421r = (Button) findViewById(R.id.b_e);
        this.f89423t = (TextView) findViewById(R.id.b_9);
        this.f89425v = (TextView) findViewById(R.id.b_a);
        this.f89428y = (RelativeLayout) findViewById(R.id.b_d);
        this.f89426w = (ImageView) findViewById(R.id.b_7);
        this.f89427x = (ImageView) findViewById(R.id.f43047mh3);
        this.f89422s = (LinearLayout) findViewById(R.id.kn8);
        this.f89424u = (LinearLayout) findViewById(R.id.f43048mh4);
        this.f89428y.setOnClickListener(this);
        this.f89415i.setOnClickListener(this);
        this.f89416m.setOnClickListener(this);
        this.f89422s.setOnClickListener(this);
        this.f89424u.setOnClickListener(this);
        View contentView = getContentView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(contentView, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardGiftAcceptUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/card/ui/CardGiftAcceptUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f89429z = tw4.e1.P(getContext(), null, getString(R.string.ggc), true, true, new t0(this));
        rg0.j1.n().f345592b.g(new gm1.n0(this.f89412f, this.f89411e, this.f89414h));
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f89429z;
        if (r3Var != null) {
            r3Var.show();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/CardGiftAcceptUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view.getId() == R.id.b_e || view.getId() == R.id.kn8) {
            if (this.f89421r.getVisibility() == 0) {
                int iD = oj.d(x8.e(this.A.f254483p, getResources().getColor(R.color.f35627h9)));
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(iD);
                gradientDrawable.setStroke(2, iD);
                gradientDrawable.setCornerRadius(6.0f);
                this.f89421r.setBackground(gradientDrawable);
                this.f89421r.setTextColor(getResources().getColor(R.color.f36366ab0));
            }
            K6();
            if (!x8.K0(this.f89413g)) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13866, 2, this.f89411e, rj.v.a(this.f89412f), this.f89413g);
            }
        } else if (view.getId() == R.id.b_d || view.getId() == R.id.b_1) {
            finish();
        } else if (view.getId() == R.id.f43048mh4) {
            rg0.j1.n().f345592b.g(new gm1.y(this.f89412f, this.f89411e, this.f89414h, Boolean.TRUE));
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f89429z;
            if (r3Var != null) {
                r3Var.show();
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/CardGiftAcceptUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f89411e = getIntent().getStringExtra("key_order_id");
        this.f89412f = getIntent().getIntExtra("key_biz_uin", -1);
        this.f89413g = getIntent().getStringExtra("key_from_user_name");
        this.f89414h = getIntent().getStringExtra("key_chatroom_name");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftAcceptUI", "onCreate, orderId:%s, bizUin:%s, fromUserName:%s", this.f89411e, Integer.valueOf(this.f89412f), this.f89413g);
        if (this.f89412f == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftAcceptUI", "bizUin is -1, fail!", null);
            um1.r.e(this, "", true);
        } else {
            if (this.f89411e == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftAcceptUI", "orderId is null, fail", null);
                um1.r.e(this, "", true);
                return;
            }
            if (!x8.K0(this.f89413g)) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13866, 1, this.f89411e, rj.v.a(this.f89412f), this.f89413g);
            }
            initView();
            rg0.j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.ad.jsapi.c.CTRL_INDEX, this);
            rg0.j1.n().f345592b.a(1136, this);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.ad.jsapi.c.CTRL_INDEX, this);
        rg0.j1.n().f345592b.s(1136, this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 == 4) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftAcceptUI", "onKeyDown finishUI", null);
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f89429z;
            if (r3Var != null && r3Var.isShowing()) {
                this.f89429z.dismiss();
            }
            finish();
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Resources.NotFoundException {
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f89429z;
            if (r3Var != null && r3Var.isShowing()) {
                this.f89429z.dismiss();
            }
            if (n1Var instanceof gm1.n0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftAcceptUI", "NetSceneGetCardGiftInfo onSceneEnd fail, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                um1.r.e(this, str, true);
                return;
            } else {
                if (n1Var instanceof gm1.y) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftAcceptUI", "NetSceneGetCardGiftInfo onSceneEnd fail, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                    um1.r.e(this, str, true);
                    return;
                }
                return;
            }
        }
        if (!(n1Var instanceof gm1.n0)) {
            if (n1Var instanceof gm1.y) {
                com.tencent.mm.ui.widget.dialog.r3 r3Var2 = this.f89429z;
                if (r3Var2 != null && r3Var2.isShowing()) {
                    this.f89429z.dismiss();
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftAcceptUI", "accept gift card is success!", null);
                this.B = (gm1.y) n1Var;
                Intent intent = new Intent(this, (Class<?>) CardGiftReceiveUI.class);
                intent.putExtra("key_order_id", this.f89411e);
                intent.putExtra("key_biz_uin", this.f89412f);
                intent.putExtra("key_gift_into", this.B.f254551f);
                intent.putExtra("key_from_group_chat_room", !x8.K0(this.f89414h));
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/card/ui/CardGiftAcceptUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                startActivity((Intent) arrayList.get(0));
                ie0.a.f(this, "com/tencent/mm/plugin/card/ui/CardGiftAcceptUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                finish();
                return;
            }
            return;
        }
        gm1.n0 n0Var = (gm1.n0) n1Var;
        this.A = n0Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftAcceptUI", "ignore:%b", Boolean.valueOf(n0Var.f254481n));
        if (this.A.f254481n) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CardGiftAcceptUI", "NetScenePreAcceptGiftCard ignore is true~so ignore it", null);
            K6();
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var3 = this.f89429z;
        if (r3Var3 != null && r3Var3.isShowing()) {
            this.f89429z.dismiss();
        }
        gm1.n0 n0Var2 = this.A;
        if (n0Var2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CardGiftAcceptUI", "preAcceptGiftCard is null", null);
        } else {
            this.f89419p.setText(n0Var2.f254479i);
            TextView textView = this.f89418o;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String str2 = this.A.f254476f;
            float textSize = this.f89418o.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(this, str2, textSize));
            gm1.n0 n0Var3 = this.A;
            int i18 = n0Var3.f254478h;
            if (i18 == 0) {
                if (x8.K0(n0Var3.f254480m)) {
                    this.f89421r.setVisibility(0);
                    this.f89421r.setText(getResources().getString(R.string.ash));
                    this.f89421r.setOnClickListener(this);
                } else {
                    this.f89421r.setVisibility(0);
                    this.f89421r.setText(this.A.f254480m);
                    this.f89421r.setOnClickListener(this);
                }
            } else if (i18 == 1 || i18 != 2 || x8.K0(n0Var3.f254480m)) {
                this.f89421r.setVisibility(8);
                this.f89421r.setOnClickListener(null);
            } else {
                this.f89421r.setVisibility(0);
                this.f89421r.setBackgroundDrawable(null);
                this.f89421r.setText(this.A.f254480m);
                this.f89421r.setTextColor(getResources().getColor(R.color.a0c));
                this.f89421r.setTextSize(1, 17.0f);
                this.f89421r.setOnClickListener(null);
            }
            if (!x8.K0(this.A.f254484q)) {
                this.f89421r.setVisibility(8);
                this.f89424u.setVisibility(8);
                this.f89422s.setVisibility(0);
                this.f89423t.setText(this.A.f254484q);
            }
            if (!x8.K0(this.A.f254485r)) {
                this.f89422s.setVisibility(8);
                this.f89424u.setVisibility(0);
                this.f89425v.setText(this.A.f254485r);
            }
            if (!x8.K0(this.A.f254477g)) {
                int iB = is4.a.b(this, 15);
                wu0.f fVar = new wu0.f();
                fVar.f417286g = vj0.b.D();
                fVar.f417285f = gm1.q.m(this.A.f254477g);
                fVar.f417281b = true;
                fVar.f417299t = true;
                fVar.f417300u = iB;
                fVar.f417280a = true;
                fVar.f417294o = R.drawable.cbt;
                vu0.a.b().h(this.A.f254477g, this.f89417n, fVar.a());
            }
            if (!x8.K0(this.A.f254482o)) {
                vu0.a.b().g(this.A.f254482o, this.f89420q);
            }
            if (!x8.K0(this.A.f254483p) && this.f89421r.getVisibility() == 0) {
                int iD = oj.d(x8.e(this.A.f254483p, getResources().getColor(R.color.f35627h9)));
                int color = getResources().getColor(R.color.f35335f);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(color);
                gradientDrawable.setStroke(2, iD);
                gradientDrawable.setCornerRadius(6.0f);
                this.f89421r.setBackground(gradientDrawable);
                this.f89421r.setTextColor(iD);
            }
            if (!x8.K0(this.A.f254483p) && this.f89423t.getVisibility() == 0) {
                this.f89423t.setTextColor(oj.d(x8.e(this.A.f254483p, getResources().getColor(R.color.f35627h9))));
                int color2 = getResources().getColor(R.color.f35627h9);
                if (!x8.K0(this.A.f254483p)) {
                    color2 = x8.e(this.A.f254483p, color2);
                }
                int iD2 = oj.d(color2);
                ImageView imageView = this.f89426w;
                Drawable drawable = imageView.getDrawable();
                y3.b.h(drawable, ColorStateList.valueOf(iD2));
                imageView.setImageDrawable(drawable);
            }
            if (!x8.K0(this.A.f254483p) && this.f89425v.getVisibility() == 0) {
                this.f89425v.setTextColor(oj.d(x8.e(this.A.f254483p, getResources().getColor(R.color.f35627h9))));
                int color3 = getResources().getColor(R.color.f35627h9);
                if (!x8.K0(this.A.f254483p)) {
                    color3 = x8.e(this.A.f254483p, color3);
                }
                int iD3 = oj.d(color3);
                ImageView imageView2 = this.f89427x;
                Drawable drawable2 = imageView2.getDrawable();
                y3.b.h(drawable2, ColorStateList.valueOf(iD3));
                imageView2.setImageDrawable(drawable2);
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f89421r.getLayoutParams();
                marginLayoutParams.topMargin -= is4.a.b(this, 20);
                this.f89421r.setLayoutParams(marginLayoutParams);
            }
            if (this.f89421r.getVisibility() == 0 && this.f89424u.getVisibility() == 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) this.f89421r.getLayoutParams();
                marginLayoutParams2.bottomMargin += is4.a.b(this, 28);
                this.f89421r.setLayoutParams(marginLayoutParams2);
            }
        }
        RelativeLayout relativeLayout = this.f89416m;
        ScaleAnimation scaleAnimation = new ScaleAnimation(0.0f, 0.96f, 0.0f, 0.96f, 1, 0.5f, 1, 0.5f);
        scaleAnimation.setDuration(300L);
        scaleAnimation.setInterpolator(new OvershootInterpolator());
        scaleAnimation.setFillAfter(true);
        ScaleAnimation scaleAnimation2 = new ScaleAnimation(0.96f, 1.0f, 0.96f, 1.0f, 1, 0.5f, 1, 0.5f);
        scaleAnimation2.setDuration(100L);
        scaleAnimation2.setFillAfter(true);
        scaleAnimation.setAnimationListener(new um1.f0(relativeLayout, scaleAnimation2));
        if (relativeLayout != null) {
            relativeLayout.startAnimation(scaleAnimation);
        }
        oj.m0(this, getResources().getColor(R.color.f35334e));
        View contentView = getContentView();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(contentView, arrayList2.toArray(), "com/tencent/mm/plugin/card/ui/CardGiftAcceptUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        contentView.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(contentView, "com/tencent/mm/plugin/card/ui/CardGiftAcceptUI", "onSceneEnd", "(IILjava/lang/String;Lcom/tencent/mm/modelbase/NetSceneBase;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}

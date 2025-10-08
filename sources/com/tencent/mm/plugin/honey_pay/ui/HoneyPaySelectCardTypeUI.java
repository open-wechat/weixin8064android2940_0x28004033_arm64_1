package com.tencent.mm.plugin.honey_pay.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import ay2.b;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.honey_pay.model.HoneyPayCardType;
import com.tencent.mm.plugin.wallet_core.ui.d7;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.pluginsdk.ui.span.w0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import ey2.p1;
import ey2.q1;
import ey2.s1;
import ey2.v1;
import ie0.a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import wq4.gl3;

/* loaded from: classes4.dex */
public class HoneyPaySelectCardTypeUI extends HoneyPayBaseUI {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f133914m = 0;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f133915g;

    /* renamed from: h, reason: collision with root package name */
    public List f133916h;

    /* renamed from: i, reason: collision with root package name */
    public int f133917i;

    public static void M6(HoneyPaySelectCardTypeUI honeyPaySelectCardTypeUI, long j16, long j17, String str, String str2, String str3, String str4, String str5, String str6) {
        honeyPaySelectCardTypeUI.getClass();
        m2.j("MicroMsg.HoneyPaySelectCardTypeUI", "go to give card", null);
        Intent intent = new Intent(honeyPaySelectCardTypeUI, (Class<?>) HoneyPayGiveCardUI.class);
        intent.putExtra("key_max_credit_line", j16);
        intent.putExtra("key_min_credit_line", j17);
        intent.putExtra("key_true_name", str);
        intent.putExtra("key_take_message", str2);
        intent.putExtra("key_username", str3);
        intent.putExtra("key_wishing", str4);
        intent.putExtra("key_icon_url", str5);
        intent.putExtra("key_cardtype", honeyPaySelectCardTypeUI.f133917i);
        if (!x8.K0(str6)) {
            intent.putExtra("key_notice_item", str6);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        a.d(honeyPaySelectCardTypeUI, arrayList.toArray(), "com/tencent/mm/plugin/honey_pay/ui/HoneyPaySelectCardTypeUI", "gotoGiveCardUI", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        honeyPaySelectCardTypeUI.startActivity((Intent) arrayList.get(0));
        a.f(honeyPaySelectCardTypeUI, "com/tencent/mm/plugin/honey_pay/ui/HoneyPaySelectCardTypeUI", "gotoGiveCardUI", "(JJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bjy;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f133915g = (LinearLayout) $(R.id.h5d);
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean needExecuteBackListener() {
        return false;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (i16 == 1) {
            if (i17 == -1) {
                String stringExtra = intent.getStringExtra("Select_Conv_User");
                m2.j("MicroMsg.HoneyPaySelectCardTypeUI", "select friend: %s", stringExtra);
                m2.j("MicroMsg.HoneyPaySelectCardTypeUI", "do check user: %s", stringExtra);
                b bVar = new b(stringExtra, this.f133917i);
                bVar.N(this);
                doSceneProgress(bVar, true);
            } else {
                m2.j("MicroMsg.HoneyPaySelectCardTypeUI", "cancel add friend", null);
            }
        }
        super.onActivityResult(i16, i17, intent);
    }

    @Override // com.tencent.mm.plugin.honey_pay.ui.HoneyPayBaseUI, com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        View viewInflate;
        this.f133795f = R.color.f36064tm;
        super.onCreate(bundle);
        addSceneEndListener(2618);
        addSceneEndListener(2926);
        setMMTitle("");
        ArrayList<HoneyPayCardType> parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("key_card_type_list");
        if (parcelableArrayListExtra != null && !parcelableArrayListExtra.isEmpty()) {
            this.f133916h = new ArrayList();
            try {
                for (HoneyPayCardType honeyPayCardType : parcelableArrayListExtra) {
                    gl3 gl3Var = new gl3();
                    gl3Var.parseFrom(honeyPayCardType.f133793d);
                    this.f133916h.add(gl3Var);
                }
            } catch (IOException e16) {
                m2.n("MicroMsg.HoneyPaySelectCardTypeUI", e16, "", new Object[0]);
            }
        }
        initView();
        this.f133915g.removeAllViews();
        List list = this.f133916h;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (gl3 gl3Var2 : this.f133916h) {
            s1 s1Var = new s1(this, null);
            if (gl3Var2.f400024i == null) {
                AppCompatActivity context = getContext();
                viewInflate = LayoutInflater.from(context).inflate(R.layout.bjw, (ViewGroup) this.f133915g, false);
                s1Var.a(viewInflate, gl3Var2);
            } else {
                AppCompatActivity context2 = getContext();
                View viewInflate2 = LayoutInflater.from(context2).inflate(R.layout.bjx, (ViewGroup) this.f133915g, false);
                s1Var.a(viewInflate2, gl3Var2);
                s1Var.f224584d = (CdnImageView) viewInflate2.findViewById(R.id.h5b);
                s1Var.f224585e = (TextView) viewInflate2.findViewById(R.id.h5c);
                s1Var.f224584d.setUrl(gl3Var2.f400024i.f399147g);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) gl3Var2.f400024i.f399144d);
                spannableStringBuilder.append((CharSequence) gl3Var2.f400024i.f399145e);
                spannableStringBuilder.setSpan(new d7(2, new q1(s1Var, gl3Var2, context2)), gl3Var2.f400024i.f399144d.length(), spannableStringBuilder.length(), 34);
                s1Var.f224585e.setOnTouchListener(new w0(context2));
                s1Var.f224585e.setClickable(true);
                s1Var.f224585e.setText(spannableStringBuilder);
                viewInflate = viewInflate2;
            }
            this.f133915g.addView(viewInflate);
        }
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        removeSceneEndListener(2618);
        removeSceneEndListener(2926);
        super.onDestroy();
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (!(n1Var instanceof b)) {
            return true;
        }
        b bVar = (b) n1Var;
        bVar.R(new p1(this, bVar));
        return true;
    }

    @Override // com.tencent.mm.wallet_core.ui.WalletBaseUI, com.tencent.mm.plugin.secdata.ui.MMSecDataActivity, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet hashSet) {
        super.superImportUIComponents(hashSet);
        hashSet.add(v1.class);
    }
}

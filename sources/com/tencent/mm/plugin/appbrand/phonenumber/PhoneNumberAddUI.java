package com.tencent.mm.plugin.appbrand.phonenumber;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.phonenumber.widget.MMFormVerifyCodeInputView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.BaseLuggageActivity;
import com.tencent.mm.ui.r1;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lb1.b1;
import lb1.c1;
import lb1.d0;
import lb1.d1;
import lb1.e0;
import lb1.g0;
import lb1.j1;
import lb1.l1;
import lb1.l2;
import ue.y;
import ue.z;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberAddUI;", "Lcom/tencent/mm/ui/base/BaseLuggageActivity;", "<init>", "()V", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class PhoneNumberAddUI extends BaseLuggageActivity {
    public d0 C;

    @Override // com.tencent.mm.ui.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        e0 e0Var;
        String stringExtra = getIntent().getStringExtra("APPID");
        z zVar = y.f372556b;
        if (zVar != null ? zVar.i(stringExtra) : false) {
            setTheme(R.style.f50203t9);
        } else {
            setTheme(R.style.t_);
        }
        super.onCreate(bundle);
        setNavigationbarColor(a3.f181964e.getColor(R.color.f35331b));
        G6(a3.f181964e.getColor(R.color.f35332c));
        if (getSupportActionBar() != null) {
            getSupportActionBar().G(0.0f);
        }
        View view = null;
        m2.j("MicroMsg.PhoneNumberAddUI", "onCreate() appId:" + stringExtra, null);
        setTitle(a3.f181964e.getString(R.string.a3e));
        H6(new c1(this), 0, r1.BACK);
        g0 g0VarA = l1.f297216a.a();
        o.d(stringExtra);
        d0 d0VarEb = g0VarA.Eb(this, stringExtra, new d1(this));
        this.C = d0VarEb;
        if (d0VarEb != null) {
            b1 b1Var = (b1) d0VarEb;
            b1Var.f297092d = new j1(b1Var.f297089a, b1Var);
            l2.f297218a.b(b1Var.f297090b);
        }
        d0 d0Var = this.C;
        if (d0Var != null && (e0Var = ((b1) d0Var).f297092d) != null) {
            view = ((j1) e0Var).f297163c;
        }
        setContentView(view);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        MMFormVerifyCodeInputView mMFormVerifyCodeInputView;
        super.onDestroy();
        d0 d0Var = this.C;
        if (d0Var != null) {
            b1 b1Var = (b1) d0Var;
            e0 e0Var = b1Var.f297092d;
            if (e0Var != null && (mMFormVerifyCodeInputView = ((j1) e0Var).f297164d) != null) {
                e4 e4Var = mMFormVerifyCodeInputView.f82322q;
                if (e4Var != null) {
                    e4Var.d();
                }
                mMFormVerifyCodeInputView.f82314f.setText("");
                mMFormVerifyCodeInputView.f82315g.setVisibility(8);
                mMFormVerifyCodeInputView.f82321p = mMFormVerifyCodeInputView.f82320o;
                mMFormVerifyCodeInputView.f82316h.setVisibility(0);
            }
            l2.f297218a.c(b1Var.f297090b);
        }
    }
}

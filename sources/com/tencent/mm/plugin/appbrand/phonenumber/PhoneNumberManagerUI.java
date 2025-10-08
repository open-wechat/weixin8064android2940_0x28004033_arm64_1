package com.tencent.mm.plugin.appbrand.phonenumber;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.BaseLuggageActivity;
import com.tencent.mm.ui.r1;
import com.tencent.mm.ui.t1;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lb1.b2;
import lb1.c2;
import lb1.d2;
import lb1.e2;
import lb1.f2;
import lb1.g0;
import lb1.h0;
import lb1.i0;
import lb1.i2;
import lb1.l1;
import lb1.l2;
import lb1.o0;
import nh5.a;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/phonenumber/PhoneNumberManagerUI;", "Lcom/tencent/mm/ui/base/BaseLuggageActivity;", "<init>", "()V", "luggage-wechat-full-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class PhoneNumberManagerUI extends BaseLuggageActivity {
    public static final /* synthetic */ int E = 0;
    public h0 C;
    public boolean D;

    public final void L6(boolean z16) {
        this.D = z16;
        h0 h0Var = this.C;
        if (h0Var != null) {
            b2 b2Var = (b2) h0Var;
            boolean z17 = !z16;
            b2Var.f297099g = z17;
            i0 i0Var = b2Var.f297096d;
            if (i0Var != null) {
                ((i2) i0Var).a(z17, b2Var.f297097e);
            }
        }
    }

    public final void M6() {
        LinkedList linkedList = this.f185009y;
        if (!linkedList.isEmpty()) {
            linkedList.clear();
            supportInvalidateOptionsMenu();
        }
        h0 h0Var = this.C;
        if (h0Var != null) {
            boolean z16 = this.D;
            b2 b2Var = (b2) h0Var;
            ArrayList arrayList = b2Var.f297097e;
            arrayList.clear();
            arrayList.addAll(o0.f297233a.b());
            i0 i0Var = b2Var.f297096d;
            if (i0Var != null) {
                ((i2) i0Var).a(z16, arrayList);
            }
        }
        boolean z17 = this.D;
        t1 t1Var = t1.TEXT;
        if (z17) {
            F6(0, 0, getString(R.string.a3k), new c2(this), null, t1Var);
            H6(new d2(this), R.raw.actionbar_icon_dark_close, r1.CUSTOM);
        } else {
            F6(0, 0, getString(R.string.a3q), new e2(this), null, t1Var);
            H6(new f2(this), 0, r1.BACK);
        }
    }

    @Override // com.tencent.mm.ui.base.BaseLuggageActivity, com.tencent.mm.ui.BaseActivity
    public int getLayoutId() {
        return R.layout.f44120eo;
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (!this.D) {
            super.onBackPressed();
        } else {
            L6(false);
            M6();
        }
    }

    @Override // com.tencent.mm.ui.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        i0 i0Var;
        setTheme(R.style.f50202t8);
        super.onCreate(bundle);
        G6(a3.f181964e.getColor(R.color.f35332c));
        setNavigationbarColor(a3.f181964e.getColor(R.color.f35331b));
        if (getSupportActionBar() != null) {
            getSupportActionBar().G(0.0f);
        }
        setTitle(a3.f181964e.getString(R.string.a3r));
        String stringExtra = getIntent().getStringExtra("APPID");
        boolean z16 = x8.f182599a;
        View view = null;
        a.c(null, false);
        m2.j("MicroMsg.PhoneNumberManagerUI", "onCreate() appId:" + stringExtra, null);
        String stringExtra2 = getIntent().getStringExtra("PAGEPATH");
        g0 g0VarA = l1.f297216a.a();
        o.d(stringExtra);
        o.d(stringExtra2);
        h0 h0VarI1 = g0VarA.I1(this, stringExtra, stringExtra2);
        this.C = h0VarI1;
        if (h0VarI1 != null) {
            b2 b2Var = (b2) h0VarI1;
            b2Var.f297096d = new i2(b2Var.f297093a, b2Var);
            ArrayList arrayList = b2Var.f297097e;
            arrayList.clear();
            arrayList.addAll(o0.f297233a.b());
            l2.f297218a.b(b2Var.f297094b);
        }
        h0 h0Var = this.C;
        if (h0Var != null && (i0Var = ((b2) h0Var).f297096d) != null) {
            view = ((i2) i0Var).f297150d;
        }
        setContentView(view);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        h0 h0Var = this.C;
        if (h0Var != null) {
            l2.f297218a.c(((b2) h0Var).f297094b);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        M6();
    }
}

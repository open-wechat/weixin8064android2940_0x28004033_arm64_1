package com.tencent.mm.plugin.setting.ui.setting.permission;

import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MapExpandKt;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import s35.k;
import sp3.b;
import sp3.c;
import sp3.d;
import tw4.a;
import yt4.e1;
import yt4.n0;
import zt4.i;

@a(32)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b'\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/setting/ui/setting/permission/BaseSettingPermissionUI;", "Lcom/tencent/mm/ui/MMActivity;", "Ls35/k;", "mStatusBarHeightCallback", "Ls35/k;", "<init>", "()V", "plugin-setting_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public abstract class BaseSettingPermissionUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public final String f151909e = "BaseSettingPermissionUI";
    private k mStatusBarHeightCallback;

    public abstract int K6();

    public abstract int L6();

    public abstract int M6();

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ckn;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        setSelfNavigationBarVisible(8);
        getContext().getWindow().addFlags(2097280);
        getContext().getWindow().addFlags(67108864);
        getContext().getWindow().clearFlags(67108864);
        getContext().getWindow().getDecorView().setSystemUiVisibility(1792);
        getContext().getWindow().addFlags(Integer.MIN_VALUE);
        getContext().getWindow().setStatusBarColor(getResources().getColor(R.color.f35332c));
        getContext().getWindow().setNavigationBarColor(0);
        getContext().getWindow().setFormat(-3);
        getContext().getWindow().setSoftInputMode(51);
        setMMTitle("");
        View viewFindViewById = findViewById(R.id.f40035aa1);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new d(this));
        }
        TextView textView = (TextView) findViewById(R.id.obc);
        if (textView != null) {
            textView.setText(getString(M6()));
        }
        oj.o0(((TextView) findViewById(R.id.obc)).getPaint(), 0.8f);
        ((FrameLayout) findViewById(R.id.f43515oc0)).setPadding(0, nk.h(getContext()), 0, 0);
        View viewInflate = ad.b(this).inflate(K6(), (ViewGroup) null);
        ((e1) ((n0) bv4.n0.c(n0.class))).getClass();
        HashMap map = i.f447428e;
        o.d(viewInflate);
        MapExpandKt.visitChild(viewInflate, new sp3.a(map, this));
        ((ScrollView) findViewById(R.id.mcq)).addView(viewInflate);
        TextView textView2 = (TextView) findViewById(R.id.koc);
        if (textView2 != null) {
            textView2.setText(getString(M6()));
        }
        oj.o0(((TextView) findViewById(R.id.koc)).getPaint(), 0.8f);
        supportLightStatusBar();
        TextView textView3 = (TextView) findViewById(R.id.moj);
        if (textView3 != null) {
            textView3.setGravity(17);
            String string = getString(L6());
            o.f(string, "getString(...)");
            String string2 = getString(R.string.ime);
            o.f(string2, "getString(...)");
            String string3 = getString(R.string.imf);
            o.f(string3, "getString(...)");
            String strConcat = string.concat(string2);
            int I = wk5.n0.I(strConcat, string3, 0, false, 6, null);
            int length = string3.length() + I;
            if (I <= 0 || length >= strConcat.length()) {
                textView3.setText(strConcat);
            } else {
                SpannableString spannableString = new SpannableString(strConcat);
                spannableString.setSpan(new b(this), I, length, 33);
                textView3.setText(spannableString);
                textView3.setMovementMethod(LinkMovementMethod.getInstance());
            }
        }
        ScrollView scrollView = (ScrollView) findViewById(R.id.mcq);
        if (scrollView != null) {
            scrollView.setOnScrollChangeListener(new c(is4.a.b(getContext(), 64), (TextView) findViewById(R.id.obc)));
        }
    }
}

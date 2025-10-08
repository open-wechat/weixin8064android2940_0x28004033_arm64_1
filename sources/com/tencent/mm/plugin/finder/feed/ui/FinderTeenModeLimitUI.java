package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.teenmode.FinderTeenModeLimitVM;
import com.tencent.mm.ui.MMFragmentActivity;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderTeenModeLimitUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderTeenModeLimitUI extends MMFinderUI {

    /* renamed from: t */
    public static final /* synthetic */ int f103811t = 0;

    /* renamed from: q */
    public View f103812q;

    /* renamed from: r */
    public boolean f103813r;

    /* renamed from: s */
    public int f103814s = -1;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 127;
    }

    public final void T6(String str, int i16, boolean z16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (this.f103813r) {
            jSONObject.put("limit_type", "1");
        } else {
            jSONObject.put("limit_type", "2");
        }
        if (z16) {
            jSONObject.put("valid_result", i16);
        }
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3 f3Var = (fk2.f3) mVarC;
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        fk2.f3.Ma(f3Var, 1, str, strR, jzVar != null ? jzVar.J3() : null, null, 16, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b9z;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        String string;
        String string2;
        Button button = (Button) findViewById(R.id.djn);
        if (button != null) {
            if (this.f103814s == 7) {
                string2 = getResources().getString(R.string.f6q);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
            } else {
                string2 = getResources().getString(R.string.f6r);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
            }
            button.setText(string2);
        }
        View viewFindViewById = findViewById(R.id.djn);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new vj(this));
        }
        TextView textView = (TextView) findViewById(R.id.ob3);
        if (textView != null) {
            boolean z16 = this.f103813r;
            xo2.g gVar = xo2.g.f425724a;
            if (!z16) {
                string = textView.getResources().getString(this.f103814s == 7 ? R.string.i3d : R.string.f7p, Integer.valueOf(gVar.c() / 60));
            } else if (this.f103814s == 7) {
                string = getResources().getString(R.string.i3c, gVar.b() + ":00", gVar.a() + ":00");
                kotlin.jvm.internal.o.d(string);
            } else {
                string = getResources().getString(R.string.f7o, Integer.valueOf(gVar.b()), Integer.valueOf(gVar.a()));
                kotlin.jvm.internal.o.d(string);
            }
            textView.setText(string);
        }
        View viewFindViewById2 = findViewById(R.id.hy_);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new wj(this));
        }
        View viewFindViewById3 = findViewById(R.id.hya);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f103812q = viewFindViewById3;
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new uj(this, null), 3, null);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity
    public boolean isSupportNavigationSwipeBack() {
        return false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws JSONException {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 12222) {
            if (i17 != -1) {
                if (i17 != 0) {
                    return;
                }
                T6("teenagemode_timelock_pwdvalidation_result", 0, true);
            } else {
                ((FinderTeenModeLimitVM) d05.u.f207372a.e(dz0.w6.class).a(FinderTeenModeLimitVM.class)).I3(this.f103813r, "VerifyPassword");
                setResult(-1);
                if (!(isFinishing() | isDestroyed())) {
                    finish();
                }
                T6("teenagemode_timelock_pwdvalidation_result", 1, true);
            }
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(11112);
        super.onBackPressed();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException, Resources.NotFoundException {
        super.onCreate(bundle);
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        getController().W0(this, getResources().getColor(R.color.aaw));
        this.f103813r = getIntent().getBooleanExtra("key_is_curfew", false);
        JSONObject jSONObject = new JSONObject();
        if (this.f103813r) {
            jSONObject.put("limit_type", "1");
        } else {
            jSONObject.put("limit_type", "2");
        }
        this.f103814s = getIntent().getIntExtra("key_finder_teen_mode_scene", -1);
        getIntent().putExtra("key_udf_kv", jSONObject.toString());
        ((FinderTeenModeLimitVM) d05.u.f207372a.e(dz0.w6.class).a(FinderTeenModeLimitVM.class)).f128535h = false;
        initView();
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderTeenModeLimitUI)).sd(this, qq1.a.Finder);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        ((FinderTeenModeLimitVM) d05.u.f207372a.e(dz0.w6.class).a(FinderTeenModeLimitVM.class)).f128535h = true;
    }
}

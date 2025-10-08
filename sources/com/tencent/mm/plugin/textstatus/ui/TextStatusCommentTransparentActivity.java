package com.tencent.mm.plugin.textstatus.ui;

import android.os.Bundle;
import android.os.Looper;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import kotlin.Metadata;

@tw4.a(35)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/textstatus/ui/TextStatusCommentTransparentActivity;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "com/tencent/mm/plugin/textstatus/ui/m4", "plugin-textstatus_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes7.dex */
public final class TextStatusCommentTransparentActivity extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public static final m4 f163562e = new m4(null);

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        setResult(-1);
        new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).postDelayed(new n4(this), 400L);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Sa(this);
        new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).postDelayed(new o4(this), 400L);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        qo4.l1.f(this);
        super.onCreate(bundle);
        setActionbarColor(0);
        getWindow().getDecorView().setSystemUiVisibility(1792);
        s35.n.e(getWindow());
        setNavigationbarColor(getResources().getColor(R.color.a9e));
        setMMTitle("");
        hideActionbarLine();
        hideActionBarOperationArea();
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        getWindow().setSoftInputMode(48);
        ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).Ca(this, new qo3.e(e64.p0.class, 9, true));
        e64.p0 p0Var = (e64.p0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(this, 9, e64.p0.class);
        if (p0Var != null) {
            p0Var.f219292m = getIntent().getIntExtra("KEY_CURRENT_SCENE", 0);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        String stringExtra = getIntent().getStringExtra("KEY_USER_NAME");
        String str = stringExtra == null ? "" : stringExtra;
        String stringExtra2 = getIntent().getStringExtra("KEY_STATUS_ID");
        String str2 = stringExtra2 == null ? "" : stringExtra2;
        new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).postUI(new q4(getIntent().getIntExtra("KEY_ACTION", 0), this, str, str2, getIntent().getBooleanExtra("KEY_IS_EXPIRED", false), getIntent().getLongExtra("KEY_REF_COMMENT_ID", 0L)));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Sa(this);
        new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).postDelayed(new r4(this), 400L);
    }
}

package com.tencent.mm.plugin.traceroute.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.MMProgressBar;
import java.util.ArrayList;
import java.util.Collections;
import nt0.n8;
import tw4.e1;
import tw4.u7;

/* loaded from: classes11.dex */
public class NetworkDiagnoseUI extends MMActivity {

    /* renamed from: o */
    public static final /* synthetic */ int f165334o = 0;

    /* renamed from: g */
    public ba4.m f165337g;

    /* renamed from: h */
    public MMProgressBar f165338h;

    /* renamed from: i */
    public TextView f165339i;

    /* renamed from: e */
    public int f165335e = 0;

    /* renamed from: f */
    public int f165336f = 0;

    /* renamed from: m */
    public final e4 f165340m = new e4(new q(this), true);

    /* renamed from: n */
    public final q3 f165341n = new r(this);

    public static void K6(NetworkDiagnoseUI networkDiagnoseUI, boolean z16) {
        networkDiagnoseUI.getClass();
        Intent intent = new Intent(networkDiagnoseUI, (Class<?>) NetworkDiagnoseReportUI.class);
        intent.putExtra("diagnose_result", z16);
        if (!z16) {
            networkDiagnoseUI.f165337g.getClass();
            intent.putExtra("diagnose_log_file_path", ba4.m.f13942i);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(networkDiagnoseUI, arrayList.toArray(), "com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseUI", "redirectToReportUI", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        networkDiagnoseUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(networkDiagnoseUI, "com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseUI", "redirectToReportUI", "(Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        networkDiagnoseUI.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.c7l;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f165339i = (TextView) findViewById(R.id.lzd);
        MMProgressBar mMProgressBar = (MMProgressBar) findViewById(R.id.cy8);
        this.f165338h = mMProgressBar;
        mMProgressBar.setOnProgressChangedListener(new s(this));
        setMMTitle("");
        setBackBtn(new t(this));
        new q3().postDelayed(new u(this), 200L);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (i16 != 4 || keyEvent.getRepeatCount() != 0) {
            return super.onKeyDown(i16, keyEvent);
        }
        e1.j(this, R.string.bau, R.string.bp9, R.string.zu, R.string.wx, new a0(this), new b0(this));
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        this.f165338h.setAutoProgress(false);
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        if (!n8.b().F()) {
            u7.k(this, null);
        } else {
            this.f165338h.setAutoProgress(true);
            super.onResume();
        }
    }
}

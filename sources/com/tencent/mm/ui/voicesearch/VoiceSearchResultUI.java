package com.tencent.mm.ui.voicesearch;

import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.ui.MMActivity;
import w45.u;

/* loaded from: classes7.dex */
public class VoiceSearchResultUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public ListView f197783e;

    /* renamed from: f, reason: collision with root package name */
    public u f197784f;

    /* renamed from: g, reason: collision with root package name */
    public String[] f197785g;

    /* renamed from: i, reason: collision with root package name */
    public TextView f197787i;

    /* renamed from: h, reason: collision with root package name */
    public String f197786h = null;

    /* renamed from: m, reason: collision with root package name */
    public int f197788m = -1;

    /* renamed from: n, reason: collision with root package name */
    public int f197789n = 1;

    /* renamed from: o, reason: collision with root package name */
    public int f197790o = 2;

    /* renamed from: p, reason: collision with root package name */
    public boolean f197791p = false;

    /* renamed from: q, reason: collision with root package name */
    public boolean f197792q = false;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.d4m;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x017a  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            Method dump skipped, instructions count: 637
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.voicesearch.VoiceSearchResultUI.initView():void");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        this.f197791p = false;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f197784f.c();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (4 == i16) {
            if (!this.f197791p) {
                g0 g0Var = g0.INSTANCE;
                StringBuilder sb6 = new StringBuilder();
                sb6.append(this.f197790o);
                sb6.append(",");
                sb6.append(this.f197788m);
                sb6.append(",");
                String[] strArr = this.f197785g;
                sb6.append(strArr == null ? 0 : strArr.length);
                sb6.append(",0");
                g0Var.kvStat(10452, sb6.toString());
            }
            if (this.f197792q) {
                moveTaskToBack(true);
                finish();
                return true;
            }
        }
        return super.onKeyDown(i16, keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f197791p = true;
    }
}

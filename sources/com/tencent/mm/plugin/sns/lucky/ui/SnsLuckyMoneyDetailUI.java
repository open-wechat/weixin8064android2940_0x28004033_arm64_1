package com.tencent.mm.plugin.sns.lucky.ui;

import android.content.res.Resources;
import android.view.KeyEvent;
import android.widget.AbsListView;
import android.widget.ListAdapter;
import android.widget.ListView;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI;
import ww3.e;
import ww3.f;
import ww3.g;
import ww3.i;

/* loaded from: classes.dex */
public class SnsLuckyMoneyDetailUI extends LuckyMoneyBaseUI {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f154213n = 0;

    /* renamed from: h, reason: collision with root package name */
    public ListView f154214h;

    /* renamed from: i, reason: collision with root package name */
    public i f154215i;

    /* renamed from: m, reason: collision with root package name */
    public final AbsListView.OnScrollListener f154216m = new e(this);

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45530cv3;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() throws Resources.NotFoundException {
        getResources().getDrawable(R.drawable.f38705c91);
        setMMTitle(R.string.jcj);
        setBackBtn(new f(this));
        this.f154214h = (ListView) findViewById(R.id.izx);
        i iVar = new i(getContext());
        this.f154215i = iVar;
        this.f154214h.setAdapter((ListAdapter) iVar);
        this.f154214h.setOnScrollListener(this.f154216m);
        this.f154214h.setOnItemClickListener(new g(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0026 A[DONT_GENERATE] */
    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r4) throws android.content.res.Resources.NotFoundException {
        /*
            r3 = this;
            super.onCreate(r4)
            r3.initView()
            android.content.Intent r4 = r3.getIntent()
            java.lang.String r0 = "key_feedid"
            java.lang.String r4 = r4.getStringExtra(r0)
            java.lang.Class<e13.b> r0 = e13.b.class
            monitor-enter(r0)
            r1 = 0
            if (r4 == 0) goto L26
            java.lang.String r2 = e13.b.f217708b     // Catch: java.lang.Throwable -> L23
            boolean r4 = r4.equals(r2)     // Catch: java.lang.Throwable -> L23
            if (r4 == 0) goto L26
            java.util.List r4 = e13.b.f217707a     // Catch: java.lang.Throwable -> L23
            monitor-exit(r0)
            goto L28
        L23:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        L26:
            monitor-exit(r0)
            r4 = r1
        L28:
            if (r4 == 0) goto L38
            int r0 = r4.size()
            if (r0 != 0) goto L31
            goto L38
        L31:
            ww3.i r0 = r3.f154215i
            r0.f417797d = r4
            r0.notifyDataSetChanged()
        L38:
            android.content.res.Resources r4 = r3.getResources()
            r0 = 2131102236(0x7f060a1c, float:1.7816904E38)
            int r4 = r4.getColor(r0)
            android.view.Window r0 = r3.getWindow()
            r0.setStatusBarColor(r4)
            r3.setMMSubTitle(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.lucky.ui.SnsLuckyMoneyDetailUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.luckymoney.ui.LuckyMoneyBaseUI
    public boolean onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        return false;
    }
}

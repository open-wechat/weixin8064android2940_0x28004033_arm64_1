package com.tencent.mm.plugin.scanner.history.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.scanner.l1;
import com.tencent.mm.ui.MMActivity;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import mn3.b;
import mn3.d;
import mn3.h;

/* loaded from: classes10.dex */
public class ScannerHistoryUI extends MMActivity {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f149402m = 0;

    /* renamed from: e, reason: collision with root package name */
    public ListView f149403e;

    /* renamed from: f, reason: collision with root package name */
    public View f149404f;

    /* renamed from: g, reason: collision with root package name */
    public h f149405g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f149406h;

    /* renamed from: i, reason: collision with root package name */
    public View f149407i;

    public final void K6() {
        if (l1.da().fa().getCount() > 0) {
            this.f149403e.setVisibility(0);
            View view = this.f149404f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/scanner/history/ui/ScannerHistoryUI", "doUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(view, "com/tencent/mm/plugin/scanner/history/ui/ScannerHistoryUI", "doUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view2 = this.f149407i;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/history/ui/ScannerHistoryUI", "doUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(view2, "com/tencent/mm/plugin/scanner/history/ui/ScannerHistoryUI", "doUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            enableOptionMenu(true);
        } else {
            this.f149403e.setVisibility(8);
            View view3 = this.f149404f;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/scanner/history/ui/ScannerHistoryUI", "doUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            a.f(view3, "com/tencent/mm/plugin/scanner/history/ui/ScannerHistoryUI", "doUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f149407i;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/scanner/history/ui/ScannerHistoryUI", "doUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            a.f(view4, "com/tencent/mm/plugin/scanner/history/ui/ScannerHistoryUI", "doUpdate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            enableOptionMenu(false);
        }
        this.f149405g.notifyDataSetChanged();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.chu;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.i9w);
        setBackBtn(new mn3.a(this));
        this.f149403e = (ListView) findViewById(R.id.m_f);
        LinearLayout linearLayout = (LinearLayout) View.inflate(getBaseContext(), R.layout.cht, null);
        this.f149406h = linearLayout;
        this.f149403e.addHeaderView(linearLayout);
        h hVar = new h(this);
        this.f149405g = hVar;
        this.f149403e.setAdapter((ListAdapter) hVar);
        this.f149403e.setOnItemClickListener(new b(this));
        this.f149403e.setOnItemLongClickListener(new mn3.c(this));
        addTextOptionMenu(0, getString(R.string.arp), new d(this));
        this.f149404f = findViewById(R.id.cho);
        View viewInflate = View.inflate(this, R.layout.chs, null);
        this.f149407i = viewInflate;
        LinearLayout linearLayout2 = this.f149406h;
        if (linearLayout2 != null) {
            linearLayout2.addView(viewInflate);
        }
        ((TextView) this.f149407i.findViewById(R.id.h0q)).setText(R.string.fwe);
        K6();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}

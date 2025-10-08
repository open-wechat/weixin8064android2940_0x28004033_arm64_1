package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import tw4.t4;

/* loaded from: classes12.dex */
public class BizTimeLineNewMsgUI extends MMActivity {

    /* renamed from: e, reason: collision with root package name */
    public TextView f88647e;

    /* renamed from: f, reason: collision with root package name */
    public ListView f88648f;

    /* renamed from: g, reason: collision with root package name */
    public View f88649g;

    /* renamed from: h, reason: collision with root package name */
    public ProgressBar f88650h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f88651i;

    /* renamed from: m, reason: collision with root package name */
    public View f88652m;

    /* renamed from: n, reason: collision with root package name */
    public View f88653n;

    /* renamed from: o, reason: collision with root package name */
    public View f88654o;

    /* renamed from: p, reason: collision with root package name */
    public k3 f88655p;

    /* renamed from: t, reason: collision with root package name */
    public o55.r f88659t;

    /* renamed from: u, reason: collision with root package name */
    public com.tencent.mm.storage.y0 f88660u;

    /* renamed from: q, reason: collision with root package name */
    public int f88656q = 1;

    /* renamed from: r, reason: collision with root package name */
    public int f88657r = 0;

    /* renamed from: s, reason: collision with root package name */
    public int f88658s = 0;

    /* renamed from: v, reason: collision with root package name */
    public int f88661v = 0;

    /* renamed from: w, reason: collision with root package name */
    public long f88662w = 0;

    /* renamed from: x, reason: collision with root package name */
    public final t4 f88663x = new x3(this);

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44331ln;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        List listD1;
        super.onCreate(bundle);
        TextView textView = (TextView) $(R.id.dfo);
        this.f88647e = textView;
        textView.setText(R.string.akt);
        setMMTitle(getString(R.string.alm));
        this.f88661v = getIntent().getIntExtra("biz_time_line_line_session_id", 0);
        this.f88662w = System.currentTimeMillis() / 1000;
        int intExtra = getIntent().getIntExtra("biz_time_line_line_enter_scene", 1);
        this.f88656q = intExtra;
        if (intExtra == 1) {
            com.tencent.mm.storage.n1 n1VarSa = bu0.x2.Sa();
            listD1 = n1VarSa.R0(n1VarSa.f183627d.l("BizTimeLineSingleMsgInfo", null, "status!=?", new String[]{"4"}, null, null, "createTime DESC "));
        } else {
            listD1 = bu0.x2.Sa().d1(20);
        }
        this.f88655p = new k3(this, listD1, this.f88656q, this.f88661v, this.f88662w);
        ListView listView = (ListView) $(R.id.ar8);
        this.f88648f = listView;
        View viewInflate = getLayoutInflater().inflate(R.layout.l_, (ViewGroup) null);
        this.f88649g = viewInflate;
        this.f88650h = (ProgressBar) viewInflate.findViewById(R.id.f40134ar4);
        this.f88651i = (TextView) this.f88649g.findViewById(R.id.ar5);
        this.f88652m = this.f88649g.findViewById(R.id.aun);
        this.f88653n = this.f88649g.findViewById(R.id.f40133ar3);
        this.f88654o = this.f88649g.findViewById(R.id.arb);
        listView.addFooterView(this.f88649g);
        this.f88648f.setAdapter((ListAdapter) this.f88655p);
        this.f88648f.setFooterDividersEnabled(false);
        this.f88648f.setOnScrollListener(new t3(this));
        this.f88648f.setEmptyView(this.f88647e);
        if (this.f88656q == 1 && this.f88649g != null) {
            this.f88650h.setVisibility(8);
            this.f88651i.setText(getString(R.string.all));
            this.f88649g.setBackgroundResource(R.drawable.f37802hg);
            View view = this.f88652m;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/brandservice/ui/timeline/BizTimeLineNewMsgUI", "showMoreData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/brandservice/ui/timeline/BizTimeLineNewMsgUI", "showMoreData", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f88649g.setOnClickListener(new w3(this));
        }
        this.f88648f.setOnTouchListener(new u3(this));
        this.f88659t = new o55.r(this);
        this.f88655p.f88746i = new v3(this);
        setBackBtn(new s3(this));
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        contextMenu.add(0, 1, 0, R.string.akr);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        k3 k3Var = this.f88655p;
        k3Var.getClass();
        com.tencent.mm.storage.n1 n1VarSa = bu0.x2.Sa();
        n1VarSa.f183628e.j(k3Var.f88750p);
        ((on0.f) k3Var.f88747m).e(new l3(k3Var));
        com.tencent.mm.storage.n1 n1VarSa2 = bu0.x2.Sa();
        n1VarSa2.f183627d.i("BizTimeLineSingleMsgInfo", "update BizTimeLineSingleMsgInfo set status = 4 where status != 4");
        com.tencent.mm.storage.d1 d1Var = new com.tencent.mm.storage.d1();
        d1Var.f183308a = com.tencent.mm.storage.e1.UPDATE;
        n1VarSa2.x0(d1Var);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f88655p.getClass();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}

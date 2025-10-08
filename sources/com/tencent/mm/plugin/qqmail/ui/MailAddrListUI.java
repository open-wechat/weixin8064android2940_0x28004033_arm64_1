package com.tencent.mm.plugin.qqmail.ui;

import android.os.Bundle;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import bh3.a2;
import bh3.c2;
import bh3.t1;
import bh3.u1;
import bh3.v1;
import bh3.w1;
import bh3.x1;
import bh3.y1;
import bh3.z1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.k7;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.List;
import tw4.e1;
import ug3.s;
import xg3.t;
import xg3.y;
import xg3.z;

/* loaded from: classes6.dex */
public class MailAddrListUI extends MMActivity {

    /* renamed from: g */
    public ListView f145658g;

    /* renamed from: i */
    public c2 f145660i;

    /* renamed from: m */
    public List f145661m;

    /* renamed from: e */
    public r3 f145656e = null;

    /* renamed from: f */
    public TextView f145657f = null;

    /* renamed from: h */
    public z f145659h = null;

    /* renamed from: n */
    public final y f145662n = new t1(this);

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cbd;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f145658g = (ListView) findViewById(R.id.ldz);
        this.f145657f = (TextView) findViewById(R.id.dfx);
        this.f145660i = new c2(this, this);
        k7 k7Var = new k7(true, true);
        k7Var.f197216i = new u1(this);
        addSearchMenu(true, k7Var);
        this.f145658g.setAdapter((ListAdapter) this.f145660i);
        this.f145658g.setOnItemClickListener(new v1(this));
        this.f145658g.setOnScrollListener(new w1(this));
        this.f145661m = this.f145659h.e(null);
        this.f145660i.notifyDataSetChanged();
        setBackBtn(new x1(this));
        setToTop(new y1(this));
        addTextOptionMenu(0, getString(R.string.hjj), new z1(this));
        enableOptionMenu(!this.f145661m.isEmpty());
        this.f145656e = e1.P(getContext(), getString(R.string.yv), getString(R.string.hji), true, true, new a2(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.hjk);
        this.f145661m = new ArrayList();
        this.f145659h = ((s) ((t) n0.c(t.class))).aa().f423474b;
        initView();
        this.f145659h.b(this.f145662n);
        this.f145659h.d();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f145659h.f(this.f145662n);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f145660i.notifyDataSetChanged();
    }
}

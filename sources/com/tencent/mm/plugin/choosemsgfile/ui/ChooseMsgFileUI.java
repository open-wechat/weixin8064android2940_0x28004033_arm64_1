package com.tencent.mm.plugin.choosemsgfile.ui;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.remark.RepairerConfigProfileSelectChatImage;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import qo4.l1;

/* loaded from: classes13.dex */
public class ChooseMsgFileUI extends MMActivity implements f0 {

    /* renamed from: z */
    public static final /* synthetic */ int f90211z = 0;

    /* renamed from: e */
    public String f90212e;

    /* renamed from: f */
    public String f90213f;

    /* renamed from: g */
    public String f90214g;

    /* renamed from: h */
    public int f90215h;

    /* renamed from: i */
    public String f90216i;

    /* renamed from: m */
    public com.tencent.mm.plugin.choosemsgfile.logic.ui.u f90217m;

    /* renamed from: o */
    public TextView f90219o;

    /* renamed from: p */
    public TextView f90220p;

    /* renamed from: q */
    public RecyclerView f90221q;

    /* renamed from: r */
    public TextView f90222r;

    /* renamed from: s */
    public TextView f90223s;

    /* renamed from: t */
    public ImageButton f90224t;

    /* renamed from: u */
    public TextView f90225u;

    /* renamed from: v */
    public Button f90226v;

    /* renamed from: w */
    public ProgressDialog f90227w;

    /* renamed from: y */
    public int f90229y;

    /* renamed from: n */
    public final go1.b f90218n = new go1.b();

    /* renamed from: x */
    public boolean f90228x = true;

    public static void K6(ChooseMsgFileUI chooseMsgFileUI) {
        chooseMsgFileUI.getClass();
        i1 i1Var = new i1((Context) chooseMsgFileUI.getContext(), 1, false);
        i1Var.f198461i = new z(chooseMsgFileUI);
        i1Var.f198469q = new a0(chooseMsgFileUI);
        i1Var.u();
    }

    @Override // com.tencent.mm.plugin.choosemsgfile.ui.f0
    public void A(boolean z16, int i16) {
        m2.j("MicroMsg.ChooseMsgFileUI", "[onDataLoaded] isFirst:%s addCount:%s", Boolean.valueOf(z16), Integer.valueOf(i16));
        if (!z16) {
            if (i16 <= 0) {
                this.f90221q.getAdapter().notifyItemChanged(0);
                return;
            } else {
                this.f90221q.getAdapter().notifyItemRangeInserted(0, i16);
                this.f90221q.getAdapter().notifyItemRangeChanged(i16, this.f90229y + i16);
                return;
            }
        }
        L6(false, null);
        this.f90221q.getAdapter().notifyDataSetChanged();
        int itemCount = this.f90221q.getAdapter().getItemCount();
        RecyclerView recyclerView = this.f90221q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(itemCount - 1));
        Collections.reverse(arrayList);
        ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/choosemsgfile/ui/ChooseMsgFileUI", "onDataLoaded", "(ZI)V", "Undefined", "scrollToPosition", "(I)V");
        recyclerView.Z0(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(recyclerView, "com/tencent/mm/plugin/choosemsgfile/ui/ChooseMsgFileUI", "onDataLoaded", "(ZI)V", "Undefined", "scrollToPosition", "(I)V");
        if (i16 > 0) {
            this.f90219o.setVisibility(8);
            this.f90221q.setVisibility(0);
        } else {
            this.f90219o.setVisibility(0);
            this.f90221q.setVisibility(8);
            this.f90219o.setText(getString(R.string.b7a));
        }
    }

    public final void L6(boolean z16, String str) {
        m2.j("MicroMsg.ChooseMsgFileUI", "[setProgress] isVisible:%s", Boolean.valueOf(z16));
        if (z16) {
            if (str == null) {
                str = getString(R.string.ggc);
            }
            this.f90227w = r3.g(this, str, true, 0, null);
        } else {
            ProgressDialog progressDialog = this.f90227w;
            if (progressDialog == null || !progressDialog.isShowing()) {
                return;
            }
            this.f90227w.dismiss();
            this.f90227w = null;
        }
    }

    public final void M6(String str) {
        if ("image".equals(str) || "video".equals(str) || FlattProperty.PROC_ALL.equals(str)) {
            this.f90224t.setVisibility(0);
            this.f90225u.setVisibility(0);
        } else {
            this.f90224t.setVisibility(4);
            this.f90225u.setVisibility(4);
        }
        if (!FlattProperty.PROC_ALL.equals(this.f90214g)) {
            this.f90222r.setVisibility(4);
            this.f90223s.setVisibility(4);
            return;
        }
        this.f90222r.setVisibility(0);
        this.f90223s.setVisibility(0);
        if (FlattProperty.PROC_ALL.equals(str)) {
            this.f90223s.setText("");
            return;
        }
        StringBuilder sb6 = new StringBuilder("(");
        if ("image".equals(str)) {
            sb6.append(getString(R.string.b7e));
        } else if ("video".equals(str)) {
            sb6.append(getString(R.string.b7f));
        } else if ("file".equals(str)) {
            sb6.append(getString(R.string.b7d));
        }
        sb6.append(")");
        this.f90223s.setText(sb6.toString());
    }

    @Override // com.tencent.mm.plugin.choosemsgfile.ui.f0
    public void O(boolean z16) {
        if (z16) {
            L6(true, null);
        } else {
            this.f90229y = ((GridLayoutManager) this.f90221q.getLayoutManager()).y();
        }
    }

    @Override // com.tencent.mm.plugin.choosemsgfile.ui.f0
    public go1.b X5() {
        return this.f90218n;
    }

    @Override // com.tencent.mm.plugin.choosemsgfile.ui.f0
    public View getChildAt(int i16) {
        return this.f90221q.getChildAt(i16);
    }

    @Override // com.tencent.mm.plugin.choosemsgfile.ui.f0
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.yj;
    }

    @Override // com.tencent.mm.plugin.choosemsgfile.ui.f0
    public String getUserName() {
        return this.f90212e;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f90219o = (TextView) findViewById(R.id.kfa);
        this.f90220p = (TextView) findViewById(R.id.cql);
        this.f90221q = (RecyclerView) findViewById(R.id.e2d);
        this.f90222r = (TextView) findViewById(R.id.e4a);
        this.f90223s = (TextView) findViewById(R.id.e4d);
        this.f90224t = (ImageButton) findViewById(R.id.kmr);
        this.f90225u = (TextView) findViewById(R.id.kmt);
        this.f90226v = (Button) findViewById(R.id.nsj);
    }

    @Override // com.tencent.mm.plugin.choosemsgfile.ui.f0
    public void m2() {
        x3.h(new p(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        l1.f(this);
        super.onCreate(bundle);
        if (qy1.d.g().c(new RepairerConfigProfileSelectChatImage()) == 1) {
            setActionbarColor(is4.a.d(this, R.color.j7));
        }
        String stringExtra = getIntent().getStringExtra("USERNAME");
        this.f90212e = stringExtra;
        this.f90213f = go1.d.f(stringExtra);
        String stringExtra2 = getIntent().getStringExtra("TYPE");
        if (!x8.K0(stringExtra2)) {
            if (FlattProperty.PROC_ALL.equals(stringExtra2) || "image".equals(stringExtra2) || "video".equals(stringExtra2) || "file".equals(stringExtra2)) {
                m2.j("MicroMsg.MsgFileUtils", "type is invalid, use default type", null);
            }
            this.f90214g = stringExtra2;
            this.f90215h = getIntent().getIntExtra("COUNT", 9);
            this.f90216i = getIntent().getStringExtra("EXTENSION");
            m2.j("MicroMsg.ChooseMsgFileUI", "select msg file from username:%s nickname:%s, type:%s, count:%d", this.f90212e, this.f90213f, this.f90214g, Integer.valueOf(this.f90215h));
            m2.j("MicroMsg.ChooseMsgFileUI", "select msg file from extension:%s", this.f90216i);
            this.f90218n.b(this.f90215h);
            this.f90217m = new com.tencent.mm.plugin.choosemsgfile.logic.ui.u(this);
            initView();
            this.f90221q.setLayoutManager(this.f90217m.b(this));
            RecyclerView recyclerView = this.f90221q;
            com.tencent.mm.plugin.choosemsgfile.logic.ui.u uVar = this.f90217m;
            uVar.getClass();
            recyclerView.N(new com.tencent.mm.plugin.choosemsgfile.logic.ui.r(uVar, this));
            RecyclerView recyclerView2 = this.f90221q;
            com.tencent.mm.plugin.choosemsgfile.logic.ui.u uVar2 = this.f90217m;
            com.tencent.mm.plugin.choosemsgfile.logic.ui.c cVar = new com.tencent.mm.plugin.choosemsgfile.logic.ui.c(uVar2.f90147b, uVar2.f90148c);
            uVar2.f90180d = cVar;
            cVar.f90145g = new com.tencent.mm.plugin.choosemsgfile.logic.ui.p(uVar2);
            recyclerView2.setAdapter(cVar);
            this.f90221q.setHasFixedSize(true);
            this.f90221q.f(new o(this));
            setMMTitle(this.f90213f);
            setBackBtn(new r(this));
            addTextOptionMenu(0, getString(R.string.sg), new s(this));
            this.f90224t.setOnClickListener(new t(this));
            this.f90225u.setOnClickListener(new u(this));
            this.f90222r.setOnClickListener(new v(this));
            this.f90223s.setOnClickListener(new w(this));
            this.f90226v.setOnClickListener(new y(this));
            com.tencent.mm.plugin.choosemsgfile.logic.ui.u uVar3 = this.f90217m;
            String str = this.f90214g;
            String str2 = this.f90216i;
            uVar3.getClass();
            m2.j("MicroMsg.ChooseMsgFileUIController", "onCreate", null);
            uVar3.f90181e.alive();
            uVar3.c(true, str, str2);
            M6(this.f90214g);
            l1.c(this);
        }
        m2.j("MicroMsg.MsgFileUtils", "type is null, use default type", null);
        stringExtra2 = FlattProperty.PROC_ALL;
        this.f90214g = stringExtra2;
        this.f90215h = getIntent().getIntExtra("COUNT", 9);
        this.f90216i = getIntent().getStringExtra("EXTENSION");
        m2.j("MicroMsg.ChooseMsgFileUI", "select msg file from username:%s nickname:%s, type:%s, count:%d", this.f90212e, this.f90213f, this.f90214g, Integer.valueOf(this.f90215h));
        m2.j("MicroMsg.ChooseMsgFileUI", "select msg file from extension:%s", this.f90216i);
        this.f90218n.b(this.f90215h);
        this.f90217m = new com.tencent.mm.plugin.choosemsgfile.logic.ui.u(this);
        initView();
        this.f90221q.setLayoutManager(this.f90217m.b(this));
        RecyclerView recyclerView3 = this.f90221q;
        com.tencent.mm.plugin.choosemsgfile.logic.ui.u uVar4 = this.f90217m;
        uVar4.getClass();
        recyclerView3.N(new com.tencent.mm.plugin.choosemsgfile.logic.ui.r(uVar4, this));
        RecyclerView recyclerView22 = this.f90221q;
        com.tencent.mm.plugin.choosemsgfile.logic.ui.u uVar22 = this.f90217m;
        com.tencent.mm.plugin.choosemsgfile.logic.ui.c cVar2 = new com.tencent.mm.plugin.choosemsgfile.logic.ui.c(uVar22.f90147b, uVar22.f90148c);
        uVar22.f90180d = cVar2;
        cVar2.f90145g = new com.tencent.mm.plugin.choosemsgfile.logic.ui.p(uVar22);
        recyclerView22.setAdapter(cVar2);
        this.f90221q.setHasFixedSize(true);
        this.f90221q.f(new o(this));
        setMMTitle(this.f90213f);
        setBackBtn(new r(this));
        addTextOptionMenu(0, getString(R.string.sg), new s(this));
        this.f90224t.setOnClickListener(new t(this));
        this.f90225u.setOnClickListener(new u(this));
        this.f90222r.setOnClickListener(new v(this));
        this.f90223s.setOnClickListener(new w(this));
        this.f90226v.setOnClickListener(new y(this));
        com.tencent.mm.plugin.choosemsgfile.logic.ui.u uVar32 = this.f90217m;
        String str3 = this.f90214g;
        String str22 = this.f90216i;
        uVar32.getClass();
        m2.j("MicroMsg.ChooseMsgFileUIController", "onCreate", null);
        uVar32.f90181e.alive();
        uVar32.c(true, str3, str22);
        M6(this.f90214g);
        l1.c(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.plugin.choosemsgfile.logic.ui.u uVar = this.f90217m;
        uVar.getClass();
        m2.j("MicroMsg.ChooseMsgFileUIController", "onDestroy", null);
        uVar.f90181e.dead();
        go1.b bVar = this.f90218n;
        synchronized (bVar) {
            m2.j("MicroMsg.ChooseMsgFileHelper", "uninit", null);
            ((ConcurrentHashMap) bVar.f254801b).clear();
            bVar.f254801b = null;
            ((HashSet) bVar.f254803d).clear();
            bVar.f254803d = null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        this.f90217m.getClass();
        m2.j("MicroMsg.ChooseMsgFileUIController", "onPause", null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.plugin.choosemsgfile.logic.ui.u uVar = this.f90217m;
        uVar.getClass();
        m2.j("MicroMsg.ChooseMsgFileUIController", "onResume", null);
        uVar.f90180d.notifyDataSetChanged();
    }
}

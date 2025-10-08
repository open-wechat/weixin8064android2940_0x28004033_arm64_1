package com.tencent.mm.plugin.shake.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.m5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import nt0.n8;
import tw4.t4;
import wq4.n64;
import wq4.p64;

/* loaded from: classes9.dex */
public class ShakeItemListUI extends MMActivity {

    /* renamed from: g */
    public y f152343g;

    /* renamed from: h */
    public ListView f152344h;

    /* renamed from: i */
    public View f152345i;

    /* renamed from: m */
    public int f152346m;

    /* renamed from: o */
    public int f152348o;

    /* renamed from: e */
    public long f152341e = 0;

    /* renamed from: f */
    public boolean f152342f = false;

    /* renamed from: n */
    public vu0.a f152347n = null;

    /* renamed from: p */
    public final t4 f152349p = new u(this);

    public int K6(int i16) {
        return (i16 == -12 || i16 == 11) ? R.string.j2g : i16 != 100 ? i16 != -6 ? (i16 == -5 || i16 == 4) ? R.string.j30 : i16 != 5 ? R.string.j2_ : R.string.j3k : R.string.j3k : R.string.j2d;
    }

    public final void L6(eq3.r rVar) {
        rd5.u0 u0Var = rd5.t0.f344539d;
        aq3.a aVar = new aq3.a(null, 103);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.w(aVar, 100L, null);
        p64 p64Var = new p64();
        try {
            p64Var.parseFrom(rVar.field_lvbuffer);
            LinkedList linkedList = p64Var.f407153i;
            if (linkedList != null && linkedList.size() == 1) {
                n64 n64Var = (n64) p64Var.f407153i.get(0);
                iv0.r rVarA = jq3.v.a(n64Var);
                Intent intent = new Intent();
                if (n64Var.f405428q != null) {
                    intent.putExtra("key_copyright", true);
                }
                intent.putExtra("key_music_wrapper", rVarA);
                intent.putExtra("key_offset", rVarA.f272609f);
                intent.putExtra("key_pure", n64Var.f405436y);
                intent.putExtra("key_byuser", n64Var.f405418d);
                intent.putExtra("key_history", true);
                oq4.l.j(getContext(), "mv", ".ui.shake.MusicMainUINew", intent, null);
                return;
            }
            LinkedList linkedList2 = p64Var.f407153i;
            if (linkedList2 == null || linkedList2.size() <= 1) {
                return;
            }
            n64 n64Var2 = (n64) p64Var.f407153i.get(0);
            iv0.r rVarA2 = jq3.v.a(n64Var2);
            ArrayList arrayList = new ArrayList();
            for (int i16 = 1; i16 < p64Var.f407153i.size(); i16++) {
                iv0.r rVarA3 = jq3.v.a((n64) p64Var.f407153i.get(i16));
                if (rVarA2 != null) {
                    arrayList.add(rVarA3);
                }
            }
            Intent intent2 = new Intent();
            intent2.putExtra("key_music_wrapper", rVarA2);
            intent2.putExtra("key_offset", rVarA2.f272609f);
            intent2.putExtra("key_pure", n64Var2.f405436y);
            intent2.putExtra("key_recommend_list", arrayList);
            intent2.putExtra("key_byuser", n64Var2.f405418d);
            intent2.putExtra("key_history", true);
            oq4.l.j(getContext(), "mv", ".ui.shake.MusicMainUINew", intent2, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.ShakeItemListUI", e16, "catch Exception in NewShake History", new Object[0]);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.cmj;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f152347n = new vu0.a(this);
        int iJ1 = x8.j1((Integer) n8.b().q().l(12290, null), 0);
        this.f152346m = getIntent().getIntExtra("_key_show_type_", 0);
        String stringExtra = getIntent().getStringExtra("_key_title_");
        if (!x8.K0(stringExtra)) {
            setMMTitle(stringExtra);
        }
        this.f152342f = getIntent().getBooleanExtra("_key_show_from_shake_", false);
        addTextOptionMenu(0, getString(R.string.sl), new n(this));
        this.f152344h = (ListView) findViewById(R.id.k5q);
        View viewInflate = getLayoutInflater().inflate(R.layout.cml, (ViewGroup) null);
        this.f152345i = viewInflate;
        viewInflate.findViewById(R.id.mqo).setOnClickListener(new o(this));
        this.f152344h.addFooterView(this.f152345i);
        if (this.f152346m == -1) {
            View viewFindViewById = this.f152345i.findViewById(R.id.mqo);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeItemListUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/shake/ui/ShakeItemListUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewFindViewById2 = this.f152345i.findViewById(R.id.mqo);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/shake/ui/ShakeItemListUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/shake/ui/ShakeItemListUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        y yVar = new y(this, this);
        this.f152343g = yVar;
        yVar.f152600o = this.f152346m;
        yVar.o();
        if (this.f152343g.getCount() <= 0) {
            this.f152344h.setVisibility(8);
            TextView textView = (TextView) findViewById(R.id.k5s);
            textView.setText(K6(this.f152346m));
            textView.setVisibility(0);
            enableOptionMenu(false);
        } else {
            this.f152344h.setAdapter((ListAdapter) this.f152343g);
            this.f152344h.setOnItemClickListener(new p(this, iJ1));
            this.f152344h.setOnItemLongClickListener(new q(this, new m5(this)));
        }
        setBackBtn(new r(this));
        setToTop(new s(this));
        this.f152344h.setOnTouchListener(new t(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        eq3.h0.ma().add(this.f152343g);
        this.f152343g.o();
        m2.j("MicroMsg.ShakeItemListUI", "onResume", null);
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
        this.f152348o = ((eq3.r) this.f152343g.getItem(adapterContextMenuInfo.position)).field_shakeItemID;
        contextMenu.add(adapterContextMenuInfo.position, 0, 0, R.string.t0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        this.f152343g.c();
        y yVar = this.f152343g;
        rw4.g gVar = yVar.f152602q;
        if (gVar != null) {
            gVar.a();
            yVar.f152602q = null;
        }
        eq3.h0.ma().remove(this.f152343g);
        m2.j("MicroMsg.ShakeItemListUI", "onPause", null);
        vu0.a aVar = this.f152347n;
        if (aVar != null) {
            aVar.c();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }
}

package com.tencent.mm.plugin.emoji.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Vector;

/* loaded from: classes10.dex */
public class EmojiMineUI extends MMActivity implements View.OnClickListener, ht4.o0 {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f92399v = 0;

    /* renamed from: e, reason: collision with root package name */
    public RecyclerView f92400e;

    /* renamed from: f, reason: collision with root package name */
    public qu1.q f92401f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.plugin.emoji.model.n f92402g;

    /* renamed from: h, reason: collision with root package name */
    public View f92403h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f92404i;

    /* renamed from: m, reason: collision with root package name */
    public View f92405m;

    /* renamed from: n, reason: collision with root package name */
    public View f92406n;

    /* renamed from: o, reason: collision with root package name */
    public ViewGroup f92407o;

    /* renamed from: p, reason: collision with root package name */
    public ViewGroup f92408p;

    /* renamed from: q, reason: collision with root package name */
    public ViewGroup f92409q;

    /* renamed from: r, reason: collision with root package name */
    public ViewGroup f92410r;

    /* renamed from: s, reason: collision with root package name */
    public ViewGroup f92411s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f92412t;

    /* renamed from: u, reason: collision with root package name */
    public final jq.a f92413u = new f2(this);

    public void K6() {
        if (this.f92411s != null) {
            if (this.f92402g.f92190b.isEmpty()) {
                this.f92412t.setVisibility(8);
            } else {
                this.f92412t.setVisibility(0);
            }
        }
    }

    public final boolean L6(int i16) {
        Intent intent = new Intent();
        intent.setClass(this, EmojiCustomUI.class);
        intent.putExtra("key_emoji_panel_type", i16);
        intent.putExtra("key_from_settings_mine", true);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(this, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "startEmojiCustom", "(I)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "startEmojiCustom", "(I)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return true;
    }

    public final void M6() {
        if (!((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).da().f92245a.f92261c) {
            Vector vector = ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).da().f92245a.f92266h;
            if ((vector != null ? vector.size() : 0) <= 0) {
                View view = this.f92403h;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
        }
        View view2 = this.f92403h;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).da().f92245a.getClass();
        if (w4.y(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            this.f92404i.setText(R.string.c09);
            View view3 = this.f92405m;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f92406n;
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).da().f92245a.f92259a) {
            View view5 = this.f92405m;
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = this.f92406n;
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f92404i.setText(R.string.bwf);
            return;
        }
        View view7 = this.f92405m;
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(0);
        Collections.reverse(arrayList7);
        ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view7, "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view8 = this.f92406n;
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(8);
        Collections.reverse(arrayList8);
        ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
        ie0.a.f(view8, "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f92404i.setText(R.string.f47050bx1);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a7r;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        setMMTitle(R.string.iqm);
        super.initView();
        this.f92400e = (RecyclerView) findViewById(R.id.f40795dc5);
        this.f92401f = new qu1.q(new qu1.j(this, 24, 7));
        this.f92400e.setLayoutManager(new LinearLayoutManager(this));
        this.f92400e.setAdapter(this.f92401f);
        this.f92400e.N(new qu1.h(this, 1));
        com.tencent.mm.plugin.emoji.model.n nVar = new com.tencent.mm.plugin.emoji.model.n(bq.v.f17352a.d() && Boolean.valueOf(((com.tencent.mm.feature.emoji.f4) bv4.n0.c(com.tencent.mm.feature.emoji.f4.class)).fa()).booleanValue());
        this.f92402g = nVar;
        this.f92401f.f340218t.addAll(nVar.f92190b);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        ViewGroup viewGroup = (ViewGroup) View.inflate(getContext(), R.layout.a6r, null);
        this.f92411s = viewGroup;
        TextView textView = (TextView) viewGroup.findViewById(R.id.obm);
        this.f92412t = textView;
        textView.setText(R.string.iqo);
        this.f92412t.setVisibility(8);
        this.f92401f.P(this.f92411s, -1, true);
        this.f92407o = (ViewGroup) layoutInflaterFrom.inflate(R.layout.a6p, (ViewGroup) this.f92400e, false);
        this.f92408p = (ViewGroup) this.f92411s.findViewById(R.id.jkc);
        this.f92409q = (ViewGroup) this.f92411s.findViewById(R.id.dbz);
        this.f92410r = (ViewGroup) this.f92407o.findViewById(R.id.jkd);
        ((TextView) this.f92408p.findViewById(android.R.id.title)).setText(R.string.bvj);
        ((TextView) this.f92410r.findViewById(android.R.id.title)).setText(R.string.bwx);
        ((TextView) this.f92409q.findViewById(R.id.f40791dc1)).setText(R.string.bva);
        this.f92410r.findViewById(R.id.cgi).setBackgroundResource(0);
        this.f92408p.setOnClickListener(this);
        this.f92410r.setOnClickListener(this);
        this.f92409q.setOnClickListener(this);
        this.f92401f.K(this.f92407o, -2, true);
        if (com.tencent.mm.storage.l4.f183600d.aa()) {
            View viewFindViewById = this.f92411s.findViewById(R.id.cop);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "preSetAdapter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "preSetAdapter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = this.f92411s.findViewById(R.id.coj);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "preSetAdapter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "preSetAdapter", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f92411s.findViewById(R.id.cop).setOnClickListener(new EmojiMineUI$$a());
        }
        View viewFindViewById3 = findViewById(R.id.nui);
        this.f92403h = viewFindViewById3;
        TextView textView2 = (TextView) viewFindViewById3.findViewById(R.id.nuh);
        this.f92404i = textView2;
        textView2.setText(R.string.c09);
        this.f92405m = this.f92403h.findViewById(R.id.dc7);
        this.f92406n = this.f92403h.findViewById(R.id.dc8);
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).da().b();
        M6();
        this.f92405m.setOnClickListener(this);
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).da().a(this.f92413u);
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        r4.f().b().add(this);
        K6();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view == this.f92408p) {
            L6(0);
            ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view == this.f92410r) {
            Intent intent = new Intent();
            intent.setClass(this, EmojiPaidUI.class);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "startEmojiPaid", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            startActivity((Intent) arrayList2.get(0));
            ie0.a.f(this, "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "startEmojiPaid", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view == this.f92409q) {
            L6(1);
            ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view == this.f92405m) {
            com.tencent.mm.plugin.emoji.sync.k kVar = ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).da().f92245a;
            kVar.f92259a = true;
            kVar.f();
            M6();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmojiMineUI", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        super.onCreate(bundle);
        initView();
        int intExtra = getIntent().getIntExtra(String.valueOf(10931), 0);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.kvStat(10931, String.valueOf(intExtra));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.emoji.EmojiMineUI", "jacks statistics enter Emoji Setting UI:%d", Integer.valueOf(intExtra));
        setBackBtn(new g2(this));
        addTextOptionMenu(0, getString(R.string.f47054by1), new h2(this));
        if (!((Boolean) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_EMOJI_SYNC_STORE_EMOJI_UPLODD_FINISH_BOOLEAN, Boolean.FALSE)).booleanValue()) {
            wt1.s.b(true);
        }
        g0Var.idkeyStat(406L, 3L, 1L, false);
        g0Var.idkeyStat(406L, 5L, System.currentTimeMillis() - jCurrentTimeMillis, false);
        g0Var.c(12740, 4, "", "", "", 24, 24);
        jq.q.f281984a.a();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).da().c(this.f92413u);
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        r4.f().b().remove(this);
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        if ("event_update_group".equals(str)) {
            this.f92402g.reset();
            this.f92401f.f340218t.clear();
            this.f92401f.f340218t.addAll(this.f92402g.f92190b);
            this.f92401f.notifyDataSetChanged();
            K6();
        }
    }
}

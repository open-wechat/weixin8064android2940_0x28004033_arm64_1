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
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.storage.r4;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Vector;
import kotlin.Metadata;
import org.chromium.base.BaseSwitches;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\nB\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016\u00a8\u0006\u000b"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity;", "Lcom/tencent/mm/ui/MMActivity;", "Landroid/view/View$OnClickListener;", "Lht4/o0;", "Landroid/view/View;", BaseSwitches.V, "Loh5/f0;", "onClick", "<init>", "()V", "com/tencent/mm/plugin/emoji/ui/p3", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EmoticonNewPersonCenterManagerActivity extends MMActivity implements View.OnClickListener, ht4.o0 {

    /* renamed from: v, reason: collision with root package name */
    public static final /* synthetic */ int f92470v = 0;

    /* renamed from: g, reason: collision with root package name */
    public RecyclerView f92473g;

    /* renamed from: h, reason: collision with root package name */
    public qu1.q f92474h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.plugin.emoji.model.n f92475i;

    /* renamed from: m, reason: collision with root package name */
    public long f92476m;

    /* renamed from: n, reason: collision with root package name */
    public View f92477n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f92478o;

    /* renamed from: p, reason: collision with root package name */
    public View f92479p;

    /* renamed from: q, reason: collision with root package name */
    public View f92480q;

    /* renamed from: r, reason: collision with root package name */
    public ViewGroup f92481r;

    /* renamed from: s, reason: collision with root package name */
    public ViewGroup f92482s;

    /* renamed from: e, reason: collision with root package name */
    public final String f92471e = "MicroMsg.emoji.EmoticonNewPersonCenterManagerActivity";

    /* renamed from: f, reason: collision with root package name */
    public final int f92472f = 3;

    /* renamed from: t, reason: collision with root package name */
    public final q3 f92483t = new q3(this);

    /* renamed from: u, reason: collision with root package name */
    public final int f92484u = -1;

    public final void K6(String str, String str2, HashMap map) {
        map.put("page_id", 50301);
        map.put("page_name", "EmoAlbumManagePage");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc(str, str2, map, 35262);
    }

    public final void L6() {
        if (!((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).da().f92245a.f92261c) {
            Vector vector = ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).da().f92245a.f92266h;
            if ((vector != null ? vector.size() : 0) <= 0) {
                View view = this.f92477n;
                kotlin.jvm.internal.o.d(view);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
        }
        View view2 = this.f92477n;
        kotlin.jvm.internal.o.d(view2);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).da().f92245a.getClass();
        if (w4.y(com.tencent.mm.sdk.platformtools.a3.f181960a)) {
            TextView textView = this.f92478o;
            kotlin.jvm.internal.o.d(textView);
            textView.setText(R.string.c09);
            View view3 = this.f92479p;
            kotlin.jvm.internal.o.d(view3);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view4 = this.f92480q;
            kotlin.jvm.internal.o.d(view4);
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).da().f92245a.f92259a) {
            View view5 = this.f92479p;
            kotlin.jvm.internal.o.d(view5);
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(8);
            Collections.reverse(arrayList5);
            ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view6 = this.f92480q;
            kotlin.jvm.internal.o.d(view6);
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView2 = this.f92478o;
            kotlin.jvm.internal.o.d(textView2);
            textView2.setText(R.string.bwf);
            return;
        }
        View view7 = this.f92479p;
        kotlin.jvm.internal.o.d(view7);
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(0);
        Collections.reverse(arrayList7);
        ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
        ie0.a.f(view7, "com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view8 = this.f92480q;
        kotlin.jvm.internal.o.d(view8);
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(8);
        Collections.reverse(arrayList8);
        ie0.a.d(view8, arrayList8.toArray(), "com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view8.setVisibility(((Integer) arrayList8.get(0)).intValue());
        ie0.a.f(view8, "com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "updateSyncView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        TextView textView3 = this.f92478o;
        kotlin.jvm.internal.o.d(textView3);
        textView3.setText(R.string.f47050bx1);
    }

    public final void M6(boolean z16) {
        int size;
        com.tencent.mm.plugin.emoji.model.n nVar = this.f92475i;
        if (nVar != null) {
            kotlin.jvm.internal.o.d(nVar);
            size = nVar.f92190b.size();
        } else {
            size = 0;
        }
        if (z16 && size > 0) {
            size--;
        }
        setMMTitle(getString(R.string.ncs, Integer.valueOf(size)));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a7r;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        LinkedList linkedList;
        setTitle(R.string.iqm);
        super.initView();
        this.f92473g = (RecyclerView) findViewById(R.id.f40795dc5);
        this.f92474h = new qu1.q(new p3(this, this, 24, 7));
        RecyclerView recyclerView = this.f92473g;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(this));
        }
        RecyclerView recyclerView2 = this.f92473g;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f92474h);
        }
        RecyclerView recyclerView3 = this.f92473g;
        if (recyclerView3 != null) {
            recyclerView3.N(new qu1.h(this, 1));
        }
        com.tencent.mm.plugin.emoji.model.n nVar = new com.tencent.mm.plugin.emoji.model.n(bq.v.f17352a.d() && ((com.tencent.mm.feature.emoji.f4) bv4.n0.c(com.tencent.mm.feature.emoji.f4.class)).fa());
        this.f92475i = nVar;
        qu1.q qVar = this.f92474h;
        if (qVar != null && (linkedList = qVar.f340218t) != null) {
            LinkedList linkedList2 = nVar.f92190b;
            kotlin.jvm.internal.o.d(linkedList2);
            linkedList.addAll(linkedList2);
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.a6p, (ViewGroup) this.f92473g, false);
        kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.f92481r = viewGroup;
        View viewFindViewById = viewGroup.findViewById(R.id.jkd);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewFindViewById;
        this.f92482s = viewGroup2;
        View viewFindViewById2 = viewGroup2.findViewById(android.R.id.title);
        kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        ((TextView) viewFindViewById2).setText(R.string.bwx);
        ViewGroup viewGroup3 = this.f92482s;
        kotlin.jvm.internal.o.d(viewGroup3);
        viewGroup3.findViewById(R.id.cgi).setBackgroundResource(0);
        ViewGroup viewGroup4 = this.f92482s;
        kotlin.jvm.internal.o.d(viewGroup4);
        viewGroup4.setOnClickListener(this);
        qu1.q qVar2 = this.f92474h;
        kotlin.jvm.internal.o.d(qVar2);
        ViewGroup viewGroup5 = this.f92481r;
        kotlin.jvm.internal.o.d(viewGroup5);
        qVar2.K(viewGroup5, -2, true);
        View viewFindViewById3 = findViewById(R.id.nui);
        this.f92477n = viewFindViewById3;
        kotlin.jvm.internal.o.d(viewFindViewById3);
        View viewFindViewById4 = viewFindViewById3.findViewById(R.id.nuh);
        kotlin.jvm.internal.o.e(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView = (TextView) viewFindViewById4;
        this.f92478o = textView;
        textView.setText(R.string.c09);
        View view = this.f92477n;
        kotlin.jvm.internal.o.d(view);
        this.f92479p = view.findViewById(R.id.dc7);
        View view2 = this.f92477n;
        kotlin.jvm.internal.o.d(view2);
        this.f92480q = view2.findViewById(R.id.dc8);
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).da().b();
        L6();
        View view3 = this.f92479p;
        kotlin.jvm.internal.o.d(view3);
        view3.setOnClickListener(this);
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).da().a(this.f92483t);
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        r4.f().b().add(this);
        M6(false);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (intent != null) {
            int intExtra = intent.getIntExtra("sortRet", -1);
            if (intExtra == 0) {
                K6("emo_album_manage_page_finish_button", "view_clk", new HashMap());
            } else if (intExtra == this.f92484u) {
                K6("emo_album_manage_page_cancel_button", "view_clk", new HashMap());
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view != this.f92482s) {
            if (view == this.f92479p) {
                com.tencent.mm.plugin.emoji.sync.k kVar = ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).da().f92245a;
                kVar.f92259a = true;
                kVar.f();
                L6();
            }
            ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        Intent intent = new Intent();
        intent.setClass(this, EmojiPaidUI.class);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(this, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "startEmojiPaid", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        startActivity((Intent) arrayList2.get(0));
        ie0.a.f(this, "com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "startEmojiPaid", "()Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        K6("emo_album_manage_page_add_cell", "view_clk", new HashMap());
        ie0.a.h(this, "com/tencent/mm/plugin/emoji/ui/EmoticonNewPersonCenterManagerActivity", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Throwable {
        this.f92476m = System.currentTimeMillis();
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent != null && intent.getIntExtra("10931", 0) == this.f92472f) {
            hu1.t tVar = new hu1.t();
            p6 p6Var = (p6) bv4.n0.c(p6.class);
            if (p6Var != null) {
                ((com.tencent.mm.feature.emoji.t3) p6Var).aa(this, tVar);
            }
            finish();
        }
        initView();
        int intExtra = getIntent().getIntExtra("10931", 0);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.kvStat(10931, String.valueOf(intExtra));
        com.tencent.mm.sdk.platformtools.m2.j(this.f92471e, "statistics enter Emoji Setting UI:%d", Integer.valueOf(intExtra));
        setBackBtn(new r3(this));
        addTextOptionMenu(0, getString(R.string.f47054by1), new s3(this));
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_EMOJI_SYNC_STORE_EMOJI_UPLODD_FINISH_BOOLEAN, Boolean.FALSE);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
        if (!((Boolean) objM).booleanValue()) {
            wt1.s.b(true);
        }
        g0Var.idkeyStat(406L, 3L, 1L, false);
        g0Var.idkeyStat(406L, 5L, System.currentTimeMillis() - this.f92476m, false);
        g0Var.c(12740, 4, "", "", "", 24, 24);
        jq.q.f281984a.a();
        K6("", "page_in", new HashMap());
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).da().c(this.f92483t);
        ((com.tencent.mm.feature.emoji.b0) bv4.n0.c(com.tencent.mm.feature.emoji.b0.class)).getClass();
        r4.f().b().remove(this);
        HashMap map = new HashMap();
        map.put("stay_time", Long.valueOf(System.currentTimeMillis() - this.f92476m));
        K6("", "page_out", map);
    }

    @Override // ht4.o0
    public void onNotifyChange(String str, ht4.u0 u0Var) {
        if (kotlin.jvm.internal.o.b("event_update_group", str)) {
            com.tencent.mm.plugin.emoji.model.n nVar = this.f92475i;
            kotlin.jvm.internal.o.d(nVar);
            nVar.reset();
            qu1.q qVar = this.f92474h;
            kotlin.jvm.internal.o.d(qVar);
            qVar.f340218t.clear();
            qu1.q qVar2 = this.f92474h;
            kotlin.jvm.internal.o.d(qVar2);
            LinkedList linkedList = qVar2.f340218t;
            com.tencent.mm.plugin.emoji.model.n nVar2 = this.f92475i;
            kotlin.jvm.internal.o.d(nVar2);
            linkedList.addAll(nVar2.f92190b);
            qu1.q qVar3 = this.f92474h;
            kotlin.jvm.internal.o.d(qVar3);
            qVar3.notifyDataSetChanged();
        }
    }
}

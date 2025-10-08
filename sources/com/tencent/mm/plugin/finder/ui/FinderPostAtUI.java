package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.regex.Pattern;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.k04;
import wq4.x01;
import wq4.y01;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0004\u0005\u0006\u0007\bB\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderPostAtUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "com/tencent/mm/plugin/finder/ui/qa", "com/tencent/mm/plugin/finder/ui/ra", "com/tencent/mm/plugin/finder/ui/sa", "com/tencent/mm/plugin/finder/ui/ab", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderPostAtUI extends MMFinderUI implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int A = 0;

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f120991t;

    /* renamed from: v, reason: collision with root package name */
    public int f120993v;

    /* renamed from: w, reason: collision with root package name */
    public long f120994w;

    /* renamed from: x, reason: collision with root package name */
    public int f120995x;

    /* renamed from: y, reason: collision with root package name */
    public RefreshLoadMoreLayout f120996y;

    /* renamed from: z, reason: collision with root package name */
    public RecyclerView f120997z;

    /* renamed from: q, reason: collision with root package name */
    public final ArrayList f120988q = new ArrayList();

    /* renamed from: r, reason: collision with root package name */
    public final ArrayList f120989r = new ArrayList();

    /* renamed from: s, reason: collision with root package name */
    public final cl2.p f120990s = new cl2.p("followList.fp");

    /* renamed from: u, reason: collision with root package name */
    public boolean f120992u = true;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b5k;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 20000 && intent != null && i17 == -1) {
            getIntent().putExtra("key_select_contact", intent.getByteArrayExtra("at_select_contact"));
            getIntent().putExtra("key_source", intent.getBooleanExtra("is_follow", false) ? 3 : 4);
            setResult(-1, getIntent());
            finish();
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        b32.s1 s1Var;
        super.onCreate(bundle);
        rg0.j1.d().a(713, this);
        this.f120993v = getIntent().getIntExtra("KEY_ENTER_SCENE", 0);
        this.f120994w = getIntent().getLongExtra("key_finder_object_id", 0L);
        this.f120995x = getIntent().getIntExtra("key_remind_finder_half_screen_source", 0);
        LinkedList linkedListHg = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).hg();
        if (linkedListHg != null) {
            Collections.sort(linkedListHg, eb.f121421d);
            Iterator it = linkedListHg.iterator();
            while (it.hasNext()) {
                k04 k04Var = (k04) it.next();
                if (k04Var == null) {
                    s1Var = null;
                } else {
                    s1Var = new b32.s1();
                    s1Var.field_username = k04Var.getString(0);
                    s1Var.field_nickname = k04Var.getString(2);
                    String string = k04Var.getString(1);
                    if (string == null) {
                        string = "";
                    }
                    s1Var.field_avatarUrl = string;
                    s1Var.field_authInfo = (FinderAuthInfo) k04Var.getCustom(3);
                    s1Var.field_user_flag = k04Var.getInteger(7);
                }
                if (s1Var != null) {
                    this.f120989r.add(s1Var);
                }
            }
        }
        Pattern pattern = ah0.v.f3296a;
        ah0.v.S(ah0.v.I(e65.u.d(), new fb(this)), new gb(this));
        rg0.j1.d().g(new g32.i5(this.f120991t));
        setResult(0, getIntent());
        if (this.f120993v == 1) {
            setMMTitle(getResources().getString(R.string.f47867ev3));
        } else {
            setMMTitle(getResources().getString(R.string.f47866ev2));
        }
        if (j45.t.b(this)) {
            hideTitleView();
            View viewFindViewById = findViewById(R.id.qkl);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderPostAtUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/ui/FinderPostAtUI", "initContentView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = (TextView) findViewById(R.id.qkm);
            kotlin.jvm.internal.o.d(textView);
            com.tencent.mm.ui.sj.a(textView);
            findViewById(R.id.lth).setOnClickListener(new bb(this));
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = (jz) d05.z.f207384a.a(context).e(jz.class);
            View viewFindViewById2 = findViewById(R.id.r0b);
            kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
            aVar.pe(viewFindViewById2, "remind_finder_half_screen");
            aVar.ae(viewFindViewById2, 32, 25496);
            oh5.l[] lVarArr = new oh5.l[4];
            lVarArr[0] = new oh5.l("comment_scene", jzVar != null ? Integer.valueOf(jzVar.f126830m) : null);
            lVarArr[1] = new oh5.l("finder_tab_context_id", jzVar != null ? jzVar.f126836q : null);
            lVarArr[2] = new oh5.l("remind_finder_half_screen_source", Integer.valueOf(this.f120995x));
            lVarArr[3] = new oh5.l("finder_context_id", jzVar != null ? jzVar.f126832o : null);
            aVar.Xd(viewFindViewById2, ph5.c1.j(lVarArr));
        }
        setBackBtn(new cb(this));
        View viewFindViewById3 = getContext().findViewById(R.id.m6e);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        RefreshLoadMoreLayout refreshLoadMoreLayout = (RefreshLoadMoreLayout) viewFindViewById3;
        this.f120996y = refreshLoadMoreLayout;
        this.f120997z = refreshLoadMoreLayout.getRecyclerView();
        FinderLinearLayoutManager finderLinearLayoutManager = new FinderLinearLayoutManager(this);
        RecyclerView recyclerView = this.f120997z;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView.setLayoutManager(finderLinearLayoutManager);
        RecyclerView recyclerView2 = this.f120997z;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView2.setAdapter(new ab(this));
        RecyclerView recyclerView3 = this.f120997z;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView3.setHasFixedSize(true);
        RecyclerView recyclerView4 = this.f120997z;
        if (recyclerView4 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        recyclerView4.setItemViewCacheSize(5);
        RecyclerView recyclerView5 = this.f120997z;
        if (recyclerView5 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        androidx.recyclerview.widget.c2 adapter = recyclerView5.getAdapter();
        kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.FinderPostAtUI.SelectAtContactAdapter");
        ((ab) adapter).notifyDataSetChanged();
        RefreshLoadMoreLayout refreshLoadMoreLayout2 = this.f120996y;
        if (refreshLoadMoreLayout2 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        refreshLoadMoreLayout2.setEnablePullDownHeader(false);
        RefreshLoadMoreLayout refreshLoadMoreLayout3 = this.f120996y;
        if (refreshLoadMoreLayout3 == null) {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
        View viewInflate = com.tencent.mm.ui.ad.b(getContext()).inflate(R.layout.bs5, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayout3.setLoadMoreFooter(viewInflate);
        RefreshLoadMoreLayout refreshLoadMoreLayout4 = this.f120996y;
        if (refreshLoadMoreLayout4 != null) {
            refreshLoadMoreLayout4.setActionCallback(new db(this));
        } else {
            kotlin.jvm.internal.o.o("rlLayout");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        rg0.j1.d().s(713, this);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        RecyclerView recyclerView = this.f120997z;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
        kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.FinderPostAtUI.SelectAtContactAdapter");
        if (((ab) adapter).f121193d) {
            return;
        }
        RecyclerView recyclerView2 = this.f120997z;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        androidx.recyclerview.widget.c2 adapter2 = recyclerView2.getAdapter();
        kotlin.jvm.internal.o.e(adapter2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.FinderPostAtUI.SelectAtContactAdapter");
        ((ab) adapter2).f121193d = true;
        RecyclerView recyclerView3 = this.f120997z;
        if (recyclerView3 == null) {
            kotlin.jvm.internal.o.o("recyclerView");
            throw null;
        }
        androidx.recyclerview.widget.c2 adapter3 = recyclerView3.getAdapter();
        kotlin.jvm.internal.o.e(adapter3, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.FinderPostAtUI.SelectAtContactAdapter");
        ((ab) adapter3).notifyItemInserted(0);
        rd5.u0 u0Var = rd5.t0.f344539d;
        hb hbVar = new hb(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(hbVar, 300L, false);
        if (j45.t.b(this)) {
            RecyclerView recyclerView4 = this.f120997z;
            if (recyclerView4 == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView4, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderPostAtUI", "onResume", "()V", "Undefined", "scrollToPosition", "(I)V");
            recyclerView4.Z0(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView4, "com/tencent/mm/plugin/finder/ui/FinderPostAtUI", "onResume", "()V", "Undefined", "scrollToPosition", "(I)V");
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        boolean z16;
        StringBuilder sb6 = new StringBuilder("errType ");
        sb6.append(i16);
        sb6.append(", errCode ");
        sb6.append(i17);
        sb6.append(", errMsg ");
        sb6.append(str);
        sb6.append(" scene type ");
        sb6.append(n1Var != null ? Integer.valueOf(n1Var.getType()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostAtUI", sb6.toString(), null);
        Integer numValueOf = n1Var != null ? Integer.valueOf(n1Var.getType()) : null;
        if (numValueOf != null && numValueOf.intValue() == 713 && i16 == 0 && i17 == 0) {
            kotlin.jvm.internal.o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.cgi.NetSceneFinderGetFollowList");
            g32.i5 i5Var = (g32.i5) n1Var;
            com.tencent.mm.protobuf.f fVar = i5Var.f235511g.f66620a.f66594a;
            x01 x01Var = fVar instanceof x01 ? (x01) fVar : null;
            if (!kotlin.jvm.internal.o.b(this.f120991t, x01Var != null ? x01Var.getByteString(1) : null)) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostAtUI", "not my buf, ignore!", null);
                return;
            }
            if (this.f120991t == null) {
                Pattern pattern = ah0.v.f3296a;
                ah0.v.I(e65.u.d(), new ib(this, n1Var));
                z16 = true;
            } else {
                z16 = false;
            }
            com.tencent.mm.protobuf.f fVar2 = i5Var.f235511g.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFollowListResponse");
            this.f120992u = ((y01) fVar2).getInteger(3) != 0;
            this.f120991t = i5Var.P();
            LinkedList linkedListO = i5Var.O();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPostAtUI", "firstPage " + z16 + ", get follow contact " + linkedListO.size(), null);
            ArrayList arrayList = this.f120988q;
            if (z16) {
                arrayList.clear();
            }
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedListO, 10));
            Iterator it = linkedListO.iterator();
            while (it.hasNext()) {
                arrayList2.add(b32.d.h((FinderContact) it.next(), null, false, 3, null));
            }
            arrayList.addAll(arrayList2);
            RecyclerView recyclerView = this.f120997z;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("recyclerView");
                throw null;
            }
            androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
            kotlin.jvm.internal.o.e(adapter, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.ui.FinderPostAtUI.SelectAtContactAdapter");
            ((ab) adapter).notifyDataSetChanged();
            RefreshLoadMoreLayout refreshLoadMoreLayout = this.f120996y;
            if (refreshLoadMoreLayout != null) {
                refreshLoadMoreLayout.N(linkedListO.size());
            } else {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
        }
    }
}

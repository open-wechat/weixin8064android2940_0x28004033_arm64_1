package com.tencent.mm.plugin.finder.ui;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderAddUserToBlackListEvent;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.ArrayList;
import java.util.regex.Pattern;
import kotlin.Metadata;
import org.json.JSONException;
import wq4.j01;
import wq4.k01;
import wq4.k92;
import wq4.ns0;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderFansListUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lcom/tencent/mm/modelbase/u0;", "Lpp2/xa;", "Lwq4/k92;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderFansListUI extends MMFinderUI implements com.tencent.mm.modelbase.u0, pp2.xa {
    public static final /* synthetic */ int A = 0;

    /* renamed from: q, reason: collision with root package name */
    public ListView f120882q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f120883r;

    /* renamed from: u, reason: collision with root package name */
    public boolean f120886u;

    /* renamed from: v, reason: collision with root package name */
    public o55.r f120887v;

    /* renamed from: w, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f120888w;

    /* renamed from: y, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.view.w2 f120890y;

    /* renamed from: z, reason: collision with root package name */
    public final FinderFansListUI$addBlackListListener$1 f120891z;

    /* renamed from: s, reason: collision with root package name */
    public final e f120884s = new e(this);

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList f120885t = new ArrayList();

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f120889x = oh5.h.a(new g5(this));

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.finder.ui.FinderFansListUI$addBlackListListener$1] */
    public FinderFansListUI() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f120891z = new IListener<FinderAddUserToBlackListEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.ui.FinderFansListUI$addBlackListListener$1
            {
                this.__eventId = 2076502958;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderAddUserToBlackListEvent event = (FinderAddUserToBlackListEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                dl.oa oaVar = event.f51604g;
                if (oaVar == null) {
                    return true;
                }
                String fansId = oaVar.f213753a;
                kotlin.jvm.internal.o.f(fansId, "fansId");
                int i16 = oaVar.f213754b;
                int i17 = FinderFansListUI.A;
                FinderFansListUI finderFansListUI = this.f120892d;
                finderFansListUI.getClass();
                ah0.v.V(new o5(i16, finderFansListUI, fansId));
                return true;
            }
        };
    }

    public static final void T6(FinderFansListUI finderFansListUI) {
        ListView listView = finderFansListUI.f120882q;
        if (listView == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        if (listView.getFooterViewsCount() == 0) {
            ListView listView2 = finderFansListUI.f120882q;
            if (listView2 != null) {
                listView2.addFooterView(View.inflate(finderFansListUI.getContext(), R.layout.agu, null));
            } else {
                kotlin.jvm.internal.o.o("listView");
                throw null;
            }
        }
    }

    public final void U6() {
        com.tencent.mm.protobuf.g gVar = this.f120888w;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        rg0.j1.d().g(new g32.g5(gVar, 0L, 0, np2.c.d(context)));
    }

    public final void V6() {
        k12.b bVar = k12.b.f285577e;
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        q12.b bVarT = k12.a.T(bVar, np2.c.e(context), false, 2, null);
        int integer = bVarT != null ? bVarT.D0().getInteger(20) : 0;
        if (integer == 0) {
            integer = getIntent().getIntExtra("fans_count", 0);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFansListUI", "update title %s", Integer.valueOf(integer));
        setMMTitle(getString(R.string.eqo, Integer.valueOf(integer)));
        if (integer != 0) {
            TextView textView = this.f120883r;
            if (textView == null) {
                kotlin.jvm.internal.o.o("emptyTip");
                throw null;
            }
            textView.setVisibility(8);
            addIconOptionMenu(0, R.raw.icons_outlined_search, new v5(this));
            return;
        }
        TextView textView2 = this.f120883r;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("emptyTip");
            throw null;
        }
        textView2.setVisibility(0);
        TextView textView3 = this.f120883r;
        if (textView3 != null) {
            textView3.setText(getString(R.string.cug));
        } else {
            kotlin.jvm.internal.o.o("emptyTip");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.afn;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        k92 req = (k92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        String string = req.getString(4);
        if (string == null) {
            string = "";
        }
        ah0.v.V(new o5(ret.getInteger(1), this, string));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        View viewFindViewById = findViewById(R.id.ceg);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f120882q = (ListView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.dft);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f120883r = (TextView) viewFindViewById2;
        V6();
        setBackBtn(new h5(this));
        this.f120887v = new o55.r(this);
        ListView listView = this.f120882q;
        if (listView == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        e eVar = this.f120884s;
        listView.setAdapter((ListAdapter) eVar);
        ListView listView2 = this.f120882q;
        if (listView2 == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        listView2.setSelector(new ColorDrawable(0));
        ListView listView3 = this.f120882q;
        if (listView3 == null) {
            kotlin.jvm.internal.o.o("listView");
            throw null;
        }
        listView3.setOnScrollListener(new i5(this));
        if (((Number) a20.f118939a.v().p()).intValue() > 0) {
            eVar.f121401h = new k5(this);
        }
        eVar.f121400g = new l5(this);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        rg0.j1.d().a(3531, this);
        initView();
        ah0.v.S(ah0.v.I(e65.u.d(), new m5(this)), new n5(this));
        U6();
        alive();
        ((kq1.a) ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Ld(this, qq1.c.FinderFansListUI)).sd(this, qq1.a.Finder);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        rg0.j1.d().s(3531, this);
        dead();
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFansListUI", "errType " + i16 + ", errCode " + i17 + ", errMsg " + str, null);
        if (i16 == 0 && i17 == 0) {
            kotlin.jvm.internal.o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.cgi.NetSceneFinderGetFansList");
            g32.g5 g5Var = (g32.g5) n1Var;
            com.tencent.mm.protobuf.f fVar = g5Var.f235466g.f66620a.f66594a;
            kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFansListRequest");
            if (!kotlin.jvm.internal.o.b(this.f120888w, ((j01) fVar).getByteString(3))) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFansListUI", "not my buf, ignore!", null);
                return;
            }
            com.tencent.mm.modelbase.o oVar = g5Var.f235466g;
            com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFansListResponse");
            this.f120886u = ((k01) fVar2).getInteger(2) != 0;
            if (this.f120888w == null) {
                this.f120885t.clear();
                Pattern pattern = ah0.v.f3296a;
                ah0.v.I(e65.u.d(), new p5(n1Var, this));
            }
            com.tencent.mm.protobuf.f fVar3 = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderGetFansListResponse");
            this.f120888w = ((k01) fVar3).getByteString(4);
            ah0.v.V(new q5(this, n1Var));
        }
    }
}

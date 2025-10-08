package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.go1;
import wq4.ny2;
import wq4.sx2;
import wq4.zw2;

@tw4.a(32)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\n\u0010\u000bR\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u0086.\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b\u00a8\u0006\f"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderGameSelectUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderGameLiveBaseUI;", "Landroid/view/View;", "x", "Landroid/view/View;", "getRoot", "()Landroid/view/View;", "setRoot", "(Landroid/view/View;)V", "root", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class FinderGameSelectUI extends FinderGameLiveBaseUI {
    public static final /* synthetic */ int C = 0;
    public boolean A;

    /* renamed from: v */
    public qd2.m f103478v;

    /* renamed from: w */
    public WxRecyclerView f103479w;

    /* renamed from: x, reason: from kotlin metadata */
    public View root;

    /* renamed from: y */
    public EditText f103481y;

    /* renamed from: z */
    public RelativeLayout f103482z;

    /* renamed from: t */
    public final String f103476t = "Finder.FinderGameSelectUI";

    /* renamed from: u */
    public final ArrayList f103477u = new ArrayList();
    public final oh5.g B = oh5.h.a(new f5(this));

    public static final void U6(FinderGameSelectUI finderGameSelectUI, ny2 ny2Var) {
        String string;
        String string2;
        String string3;
        finderGameSelectUI.getClass();
        StringBuilder sb6 = new StringBuilder("go postui, game:");
        zw2 zw2Var = (zw2) ny2Var.getCustom(1);
        sb6.append(zw2Var != null ? zw2Var.getString(1) : null);
        sb6.append(", ");
        zw2 zw2Var2 = (zw2) ny2Var.getCustom(1);
        sb6.append(zw2Var2 != null ? zw2Var2.getString(0) : null);
        com.tencent.mm.sdk.platformtools.m2.j(finderGameSelectUI.f103476t, sb6.toString(), null);
        Intent intent = new Intent();
        sx2 sx2Var = (sx2) ny2Var.getCustom(3);
        String str = "";
        if (sx2Var == null || (string = sx2Var.getString(1)) == null) {
            string = "";
        }
        intent.putExtra("COVER_URL", string);
        sx2 sx2Var2 = (sx2) ny2Var.getCustom(3);
        if (sx2Var2 == null || (string2 = sx2Var2.getString(0)) == null) {
            string2 = "";
        }
        intent.putExtra("DESC", string2);
        intent.putExtra("TICKET", "");
        zw2 zw2Var3 = (zw2) ny2Var.getCustom(1);
        if (zw2Var3 != null && (string3 = zw2Var3.getString(0)) != null) {
            str = string3;
        }
        intent.putExtra("APPID", str);
        intent.putExtra("POST_FROM_SCENE", 0);
        intent.putExtra("GameUserInfo", ny2Var.toByteArray());
        intent.putExtra("MINI_GAME_SCENE", 1);
    }

    public static final void V6(FinderGameSelectUI finderGameSelectUI) {
        finderGameSelectUI.getClass();
        dz0.na naVar = (dz0.na) bv4.n0.c(dz0.na.class);
        AppCompatActivity context = finderGameSelectUI.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Intent intent = new Intent();
        ((com.tencent.mm.plugin.finder.assist.j0) naVar).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.ActivityRouter", "enterFinderGameLiveSearchUI", null);
        intent.setClass(context, (Class) ((oh5.n) zp2.v0.D).getValue());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderGameSearchUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderGameSearchUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public final WxRecyclerView W6() {
        WxRecyclerView wxRecyclerView = this.f103479w;
        if (wxRecyclerView != null) {
            return wxRecyclerView;
        }
        kotlin.jvm.internal.o.o("rv");
        throw null;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity
    public int getCustomBounceId() {
        return R.id.goj;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ajx;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderGameLiveBaseUI, com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Object next;
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        setSelfNavigationBarVisible(8);
        getWindow().addFlags(67108864);
        getWindow().clearFlags(67108864);
        getWindow().getDecorView().setSystemUiVisibility(1792);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        getWindow().setFormat(-3);
        getWindow().setSoftInputMode(51);
        com.tencent.mm.plugin.finder.assist.b3.f96532a.a(findViewById(R.id.goq));
        go1 go1Var = new go1();
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("APP_LIST");
        if (byteArrayExtra == null) {
            go1Var = null;
        } else {
            try {
                go1Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        ArrayList arrayList = this.f103477u;
        if (go1Var != null) {
            LinkedList<ny2> list = go1Var.getList(1);
            kotlin.jvm.internal.o.f(list, "getGame_user_info_list(...)");
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
            for (ny2 ny2Var : list) {
                kotlin.jvm.internal.o.d(ny2Var);
                arrayList2.add(new qd2.m(ny2Var));
            }
            arrayList.addAll(arrayList2);
        }
        this.A = getIntent().getBooleanExtra("SHOW_SEARCH_LAYOUT", false);
        if (arrayList.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f103476t, "gameList empty", null);
            finish();
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((qd2.m) it.next()).f335604e = false;
        }
        String strV = rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_LIVE_GAME_SELECT_APPID_STRING_SYNC, "");
        Iterator it5 = arrayList.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next = null;
                break;
            }
            next = it5.next();
            zw2 zw2Var = (zw2) ((qd2.m) next).f335603d.getCustom(1);
            if (kotlin.jvm.internal.o.b(zw2Var != null ? zw2Var.getString(0) : null, strV)) {
                break;
            }
        }
        qd2.m mVar = (qd2.m) next;
        if (mVar != null) {
            mVar.f335604e = true;
            this.f103478v = mVar;
        }
        View viewFindViewById = findViewById(R.id.gor);
        findViewById(R.id.khs);
        View viewFindViewById2 = findViewById(R.id.goq);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        setRoot(viewFindViewById2);
        View viewFindViewById3 = findViewById(R.id.goj);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f103479w = (WxRecyclerView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.eyu);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        View viewFindViewById5 = findViewById(R.id.eyq);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f103481y = (EditText) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.eyt);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f103482z = (RelativeLayout) viewFindViewById6;
        ViewGroup.LayoutParams layoutParams = ((LinearLayout) ((oh5.n) this.B).getValue()).getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        int i16 = layoutParams2.leftMargin;
        int i17 = layoutParams2.topMargin;
        int i18 = layoutParams2.rightMargin;
        View view = this.root;
        if (view == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        layoutParams2.setMargins(i16, i17, i18, com.tencent.mm.ui.nk.c(view.getContext()));
        ld2.f fVar = ld2.f.f297606a;
        String strE = np2.c.e(this);
        View view2 = this.root;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        fVar.b(strE, "", view2, null);
        viewFindViewById.post(new g5(viewFindViewById));
        viewFindViewById.setOnClickListener(new h5(this));
        W6().setLayoutManager(new LinearLayoutManager(this));
        WxRecyclerView wxRecyclerViewW6 = W6();
        WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.feed.ui.FinderGameSelectUI$initViews$3
            @Override // c75.s
            public c75.r getItemConvert(int type) {
                if (type == qd2.m.class.hashCode()) {
                    return new qd2.l();
                }
                j42.k.a(this.this$0.f103476t, type);
                ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).getClass();
                return new com.tencent.mm.plugin.finder.convert.l2();
            }
        }, arrayList, false);
        wxRecyclerAdapter.f20416o = new i5(this);
        wxRecyclerViewW6.setAdapter(wxRecyclerAdapter);
        s65.a1.g(W6(), new j5());
        if (!this.A) {
            RelativeLayout relativeLayout = this.f103482z;
            if (relativeLayout != null) {
                relativeLayout.setVisibility(8);
                return;
            } else {
                kotlin.jvm.internal.o.o("searchViewContainer");
                throw null;
            }
        }
        EditText editText = this.f103481y;
        if (editText == null) {
            kotlin.jvm.internal.o.o("searchEdit");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams3 = editText.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams4 = layoutParams3 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.width = -2;
            layoutParams4.addRule(13);
        }
        EditText editText2 = this.f103481y;
        if (editText2 == null) {
            kotlin.jvm.internal.o.o("searchEdit");
            throw null;
        }
        editText2.setOnClickListener(new k5(this));
        EditText editText3 = this.f103481y;
        if (editText3 == null) {
            kotlin.jvm.internal.o.o("searchEdit");
            throw null;
        }
        editText3.setInputType(0);
        EditText editText4 = this.f103481y;
        if (editText4 == null) {
            kotlin.jvm.internal.o.o("searchEdit");
            throw null;
        }
        editText4.setFocusable(false);
        EditText editText5 = this.f103481y;
        if (editText5 == null) {
            kotlin.jvm.internal.o.o("searchEdit");
            throw null;
        }
        editText5.setFocusableInTouchMode(false);
        RelativeLayout relativeLayout2 = this.f103482z;
        if (relativeLayout2 == null) {
            kotlin.jvm.internal.o.o("searchViewContainer");
            throw null;
        }
        relativeLayout2.setOnClickListener(new l5(this));
    }

    public final void setRoot(View view) {
        kotlin.jvm.internal.o.g(view, "<set-?>");
        this.root = view;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(h12.d1.class);
    }
}

package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.kr1;
import wq4.sz1;
import wq4.t81;
import wq4.w02;

@tw4.a(32)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveAnchorCommentManagerUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes3.dex */
public final class FinderLiveAnchorCommentManagerUI extends MMLiveFinderUI {
    public static final /* synthetic */ int G = 0;
    public View A;
    public com.tencent.mm.plugin.finder.live.widget.zm B;
    public long C;
    public long D;

    /* renamed from: v, reason: collision with root package name */
    public WeImageView f103520v;

    /* renamed from: w, reason: collision with root package name */
    public RecyclerView f103521w;

    /* renamed from: x, reason: collision with root package name */
    public od2.p2 f103522x;

    /* renamed from: y, reason: collision with root package name */
    public View f103523y;

    /* renamed from: z, reason: collision with root package name */
    public ScrollView f103524z;

    /* renamed from: s, reason: collision with root package name */
    public final String f103517s = "Finder.FinderLiveAnchorCommentManagerUI";

    /* renamed from: t, reason: collision with root package name */
    public int f103518t = 5;

    /* renamed from: u, reason: collision with root package name */
    public final LinkedList f103519u = new LinkedList();
    public final int E = 111;
    public final int F = 112;

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    public static final void U6(FinderLiveAnchorCommentManagerUI finderLiveAnchorCommentManagerUI, int i16) throws Resources.NotFoundException {
        finderLiveAnchorCommentManagerUI.getClass();
        Intent intent = new Intent();
        if (i16 == finderLiveAnchorCommentManagerUI.E) {
            intent.setClassName(finderLiveAnchorCommentManagerUI.getContext(), "com.tencent.mm.ui.contact.SelectContactUI");
            intent.putExtra("list_type", 1);
            intent.putExtra("titile", finderLiveAnchorCommentManagerUI.getContext().getResources().getString(R.string.ece));
            intent.putExtra("without_openim", true);
            com.tencent.mm.ui.contact.h5.e();
            intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.g(com.tencent.mm.ui.contact.h5.f193827c & (-16777217), 131072));
            od2.p2 p2Var = finderLiveAnchorCommentManagerUI.f103522x;
            if (p2Var == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            intent.putExtra("block_contact", com.tencent.mm.sdk.platformtools.x8.c1(p2Var.v(), ","));
            intent.putExtra("Forbid_SelectChatRoom", true);
            intent.putExtra("can_go_to_profile", true);
            intent.putExtra("too_many_member_tip_string", finderLiveAnchorCommentManagerUI.getContext().getResources().getString(R.string.eab, String.valueOf(finderLiveAnchorCommentManagerUI.f103518t)));
            int i17 = finderLiveAnchorCommentManagerUI.f103518t;
            od2.p2 p2Var2 = finderLiveAnchorCommentManagerUI.f103522x;
            if (p2Var2 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            intent.putExtra("max_limit_num", i17 - ((ArrayList) p2Var2.v()).size());
        } else {
            intent.setClass(finderLiveAnchorCommentManagerUI.getContext(), FinderLiveDelManagerUI.class);
            sz1 sz1Var = new sz1();
            sz1Var.getList(0).addAll(finderLiveAnchorCommentManagerUI.f103519u);
            intent.putExtra("selectcontactitem", sz1Var.toByteArray());
        }
        finderLiveAnchorCommentManagerUI.startActivityForResult(intent, i16);
    }

    public final LinkedList V6(String str, String str2) {
        wk5.t tVar = new wk5.t(str2);
        String[] strArr = (String[]) tVar.e(str, 0).toArray(new String[0]);
        LinkedList linkedList = new LinkedList();
        for (String str3 : strArr) {
            linkedList.add(str3);
        }
        return linkedList;
    }

    public final void W6() {
        ma5.g gVarJ = new rb2.x0(np2.c.e(this), this.C, this.D).j();
        gVarJ.K(new t7(this));
        gVarJ.m(this);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.alm;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        String stringExtra;
        String stringExtra2;
        super.onActivityResult(i16, i17, intent);
        if (i16 == this.E) {
            if (intent == null || (stringExtra2 = intent.getStringExtra("Select_Contact")) == null) {
                return;
            }
            if (stringExtra2.length() == 0) {
                return;
            }
            String stringExtra3 = intent.getStringExtra("Select_Contact");
            LinkedList<String> linkedListV6 = V6(stringExtra3 != null ? stringExtra3 : "", ",");
            String strE = np2.c.e(this);
            long j16 = this.C;
            long j17 = this.D;
            t81 t81Var = new t81();
            for (String str : linkedListV6) {
                LinkedList list = t81Var.getList(0);
                w02 w02Var = new w02();
                w02Var.set(0, str);
                w02Var.set(1, 1);
                list.add(w02Var);
            }
            ma5.g gVarJ = new rb2.g1(strE, j16, j17, 1, t81Var, null, 32, null).j();
            gVarJ.K(new p7(this));
            gVarJ.m(this);
            return;
        }
        if (i16 != this.F || intent == null || (stringExtra = intent.getStringExtra("Select_Contact")) == null) {
            return;
        }
        if (stringExtra.length() == 0) {
            return;
        }
        String stringExtra4 = intent.getStringExtra("Select_Contact");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        LinkedList<String> linkedListV62 = V6(stringExtra4, ",");
        String strE2 = np2.c.e(this);
        long j18 = this.C;
        long j19 = this.D;
        sz1 sz1Var = new sz1();
        for (String str2 : linkedListV62) {
            LinkedList list2 = sz1Var.getList(0);
            w02 w02Var2 = new w02();
            w02Var2.set(0, str2);
            od2.p2 p2Var = this.f103522x;
            Object obj = null;
            if (p2Var == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            String string = w02Var2.getString(0);
            String str3 = string == null ? "" : string;
            Iterator it = p2Var.f318457g.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (kotlin.jvm.internal.o.b(((kr1) next).getString(0), str3)) {
                    obj = next;
                    break;
                }
            }
            kr1 kr1Var = (kr1) obj;
            w02Var2.set(1, Integer.valueOf(kr1Var != null ? kr1Var.getInteger(2) : 1));
            list2.add(w02Var2);
        }
        ma5.g gVarJ2 = new rb2.g1(strE2, j18, j19, 2, null, sz1Var, 16, null).j();
        gVarJ2.K(new q7(this));
        gVarJ2.m(this);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        s35.n.e(getWindow());
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        this.C = getIntent().getLongExtra("objectid", 0L);
        this.D = getIntent().getLongExtra("liveid", 0L);
        View viewFindViewById = findViewById(R.id.c7j);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f103520v = (WeImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.c7k);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f103521w = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.qhr);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f103523y = viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.hiq);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.A = viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.c7n);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f103524z = (ScrollView) viewFindViewById5;
        WeImageView weImageView = this.f103520v;
        if (weImageView == null) {
            kotlin.jvm.internal.o.o("closeBtn");
            throw null;
        }
        weImageView.setOnClickListener(new h7(this));
        od2.p2 p2Var = new od2.p2();
        this.f103522x = p2Var;
        RecyclerView recyclerView = this.f103521w;
        if (recyclerView == null) {
            kotlin.jvm.internal.o.o("managerList");
            throw null;
        }
        recyclerView.setAdapter(p2Var);
        GridLayoutManager gridLayoutManager = new GridLayoutManager((Context) getContext(), 4, 1, false);
        RecyclerView recyclerView2 = this.f103521w;
        if (recyclerView2 == null) {
            kotlin.jvm.internal.o.o("managerList");
            throw null;
        }
        recyclerView2.setLayoutManager(gridLayoutManager);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        com.tencent.mm.plugin.finder.live.widget.zm zmVar = new com.tencent.mm.plugin.finder.live.widget.zm(context, null, null, 6, null);
        this.B = zmVar;
        od2.p2 p2Var2 = this.f103522x;
        if (p2Var2 == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        p2Var2.f318454d = new i7(this);
        p2Var2.f318455e = new j7(this);
        p2Var2.f318456f = new k7(this);
        zmVar.K = new l7(this);
        zmVar.f113805J = m7.f104530d;
        zmVar.L = new n7(this);
        zmVar.N = new o7(this);
        zmVar.R();
        if (isFragmentMode()) {
            View view = this.f103523y;
            if (view == null) {
                kotlin.jvm.internal.o.o("avaterRoot");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.setMargins(0, 0, 0, 0);
            }
            view.setLayoutParams(layoutParams);
            RecyclerView recyclerView3 = this.f103521w;
            if (recyclerView3 == null) {
                kotlin.jvm.internal.o.o("managerList");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams2 = recyclerView3.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.setMargins(0, 48, 0, 0);
            }
            recyclerView3.setLayoutParams(layoutParams2);
            View view2 = this.A;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("nameView");
                throw null;
            }
            ViewGroup.LayoutParams layoutParams3 = view2.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.setMargins(0, 5, 0, 0);
            }
            view2.setLayoutParams(layoutParams3);
            ScrollView scrollView = this.f103524z;
            if (scrollView == null) {
                kotlin.jvm.internal.o.o("scrollView");
                throw null;
            }
            scrollView.setOnTouchListener(g7.f104320d);
        }
        W6();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.plugin.finder.live.widget.zm zmVar = this.B;
        if (zmVar != null) {
            zmVar.T();
        }
    }
}

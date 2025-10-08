package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Metadata;
import wq4.kr1;
import wq4.sz1;
import wq4.th1;
import wq4.w02;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveDelManagerUI;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveDelManagerUI extends MMActivity {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f103566n = 0;

    /* renamed from: f, reason: collision with root package name */
    public MMEditText f103568f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f103569g;

    /* renamed from: h, reason: collision with root package name */
    public RecyclerView f103570h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.widget.zm f103571i;

    /* renamed from: e, reason: collision with root package name */
    public final od2.f3 f103567e = new od2.f3();

    /* renamed from: m, reason: collision with root package name */
    public final LinkedList f103572m = new LinkedList();

    public final void K6() {
        int size = ((ArrayList) this.f103567e.v()).size();
        if (size > 0) {
            enableOptionMenu(1, true);
            updateOptionMenuText(1, getString(R.string.dc7, Integer.valueOf(size)));
        } else {
            enableOptionMenu(1, false);
            updateOptionMenuText(1, getString(R.string.dc6));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f44968aq0;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        FinderContact finderContact;
        super.onCreate(bundle);
        this.f103568f = (MMEditText) findViewById(R.id.f40656cs2);
        this.f103569g = (TextView) findViewById(R.id.f40657cs3);
        this.f103570h = (RecyclerView) findViewById(R.id.cs8);
        addTextOptionMenu(1, getString(R.string.dc6), new l9(this), null, com.tencent.mm.ui.xa.GREEN);
        setMMTitle(getString(R.string.dc8));
        setBackBtn(new m9(this));
        enableOptionMenu(1, false);
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f103571i = new com.tencent.mm.plugin.finder.live.widget.zm(context, null, null, 6, null);
        RecyclerView recyclerView = this.f103570h;
        od2.f3 f3Var = this.f103567e;
        if (recyclerView != null) {
            recyclerView.setAdapter(f3Var);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        RecyclerView recyclerView2 = this.f103570h;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(linearLayoutManager);
        }
        f3Var.f318117f = new n9(this);
        f3Var.f318118g = new o9(this);
        f3Var.f318119h = new p9(this);
        MMEditText mMEditText = this.f103568f;
        if (mMEditText != null) {
            mMEditText.addTextChangedListener(new q9(this));
        }
        MMEditText mMEditText2 = this.f103568f;
        if (mMEditText2 != null) {
            mMEditText2.setOnFocusChangeListener(new r9(this));
        }
        MMEditText mMEditText3 = this.f103568f;
        if (mMEditText3 != null) {
            mMEditText3.setOnEditorActionListener(new s9(this));
        }
        com.tencent.mm.plugin.finder.live.widget.zm zmVar = this.f103571i;
        if (zmVar != null) {
            zmVar.K = new t9(this);
        }
        if (zmVar != null) {
            zmVar.f113805J = i9.f104395d;
        }
        if (zmVar != null) {
            zmVar.L = new j9(this);
        }
        if (zmVar != null) {
            zmVar.N = new k9(this);
        }
        if (zmVar != null) {
            zmVar.R();
        }
        byte[] byteArrayExtra = getIntent().getByteArrayExtra("selectcontactitem");
        if (byteArrayExtra != null) {
            sz1 sz1Var = new sz1();
            sz1Var.parseFrom(byteArrayExtra);
            LinkedList<kr1> linkedList = new LinkedList();
            LinkedList<w02> list = sz1Var.getList(0);
            kotlin.jvm.internal.o.f(list, "getRoom_manager_list(...)");
            for (w02 w02Var : list) {
                kr1 kr1Var = new kr1();
                kr1Var.set(0, w02Var.getString(0));
                kr1Var.set(2, Integer.valueOf(w02Var.getInteger(1)));
                th1 th1Var = (th1) w02Var.getCustom(2);
                String string = null;
                kr1Var.set(4, (th1Var == null || (finderContact = (FinderContact) th1Var.getCustom(0)) == null) ? null : finderContact.getHeadUrl());
                th1 th1Var2 = (th1) w02Var.getCustom(2);
                if (th1Var2 != null) {
                    string = th1Var2.getString(6);
                }
                kr1Var.set(1, string);
                linkedList.add(kr1Var);
            }
            LinkedList linkedList2 = this.f103572m;
            linkedList2.clear();
            linkedList2.addAll(sz1Var.getList(0));
            f3Var.getClass();
            ArrayList arrayList = f3Var.f318116e;
            arrayList.clear();
            for (kr1 kr1Var2 : linkedList) {
                arrayList.add(new od2.e3(kr1Var2, false));
                f3Var.f318115d.add(new od2.e3(kr1Var2, false));
            }
            f3Var.notifyDataSetChanged();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.plugin.finder.live.widget.zm zmVar = this.f103571i;
        if (zmVar != null) {
            zmVar.T();
        }
    }
}

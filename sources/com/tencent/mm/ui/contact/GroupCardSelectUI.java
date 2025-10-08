package com.tencent.mm.ui.contact;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public class GroupCardSelectUI extends MMActivity {

    /* renamed from: f, reason: collision with root package name */
    public boolean f193500f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f193501g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f193502h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f193503i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f193504m;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f193505n;

    /* renamed from: q, reason: collision with root package name */
    public int f193508q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f193509r;

    /* renamed from: s, reason: collision with root package name */
    public ListView f193510s;

    /* renamed from: t, reason: collision with root package name */
    public c4 f193511t;

    /* renamed from: u, reason: collision with root package name */
    public List f193512u;

    /* renamed from: v, reason: collision with root package name */
    public View f193513v;

    /* renamed from: e, reason: collision with root package name */
    public boolean f193499e = true;

    /* renamed from: o, reason: collision with root package name */
    public boolean f193506o = false;

    /* renamed from: p, reason: collision with root package name */
    public List f193507p = null;

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bil;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f193510s = (ListView) findViewById(R.id.f41663gu0);
        if (this.f193509r) {
            this.f193511t = new cb(this, this.f193512u, this.f193507p, this.f193506o);
            this.f193510s.setBackgroundResource(R.color.f35701jf);
        } else {
            this.f193511t = new c4(this, this.f193512u, this.f193507p, this.f193506o);
        }
        this.f193510s.setAdapter((ListAdapter) this.f193511t);
        this.f193510s.setOnItemClickListener(new d4(this));
        this.f193513v = findViewById(R.id.gtu);
        if (this.f193511t.getCount() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GroupCardSelectUI", "show empty view", null);
            View view = this.f193513v;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/contact/GroupCardSelectUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/contact/GroupCardSelectUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            enableOptionMenu(1, false);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GroupCardSelectUI", "hide empty view", null);
            View view2 = this.f193513v;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/contact/GroupCardSelectUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/contact/GroupCardSelectUI", "initView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        setBackBtn(new e4(this));
        if (this.f193502h) {
            ListView listView = this.f193510s;
            View viewInflate = ad.b(this).inflate(R.layout.bip, (ViewGroup) null);
            ((TextView) viewInflate.findViewById(R.id.f40569ci2)).setText(R.string.f46804ay4);
            TextView textView = (TextView) viewInflate.findViewById(R.id.lu7);
            if (this.f193511t.getCount() <= 0) {
                textView.setVisibility(8);
            } else {
                textView.setVisibility(0);
            }
            listView.addHeaderView(viewInflate);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        lt4.i iVarB;
        ArrayList arrayList;
        super.onCreate(bundle);
        this.f193499e = getIntent().getBooleanExtra("group_select_type", true);
        this.f193500f = getIntent().getBooleanExtra("group_select_need_result", false);
        this.f193501g = getIntent().getBooleanExtra("group_select_only_need_self_owner", false);
        this.f193504m = getIntent().getBooleanExtra("group_select_filter_associate_chat_room", false);
        this.f193505n = getIntent().getStringArrayListExtra("group_select_block_chatroom");
        this.f193502h = getIntent().getBooleanExtra("group_select_show_create_new_group", false);
        this.f193509r = getIntent().getBooleanExtra("group_should_show_chatroom_member", false);
        getIntent().getIntExtra("group_select_chatroom_max_num", Integer.MAX_VALUE);
        boolean booleanExtra = getIntent().getBooleanExtra("privacy_from_select_contact_ui", false);
        if (this.f193501g && !this.f193502h) {
            setMMTitle(getString(R.string.f45893fp));
        } else if (booleanExtra) {
            setMMTitle(getString(R.string.jbv));
        } else {
            setMMTitle(getString(R.string.f45892fo));
        }
        boolean booleanExtra2 = getIntent().getBooleanExtra("group_multi_select", false);
        this.f193506o = booleanExtra2;
        if (booleanExtra2) {
            String stringExtra = getIntent().getStringExtra("already_select_contact");
            if (com.tencent.mm.sdk.platformtools.x8.K0(stringExtra)) {
                this.f193507p = new LinkedList();
            } else {
                String[] strArrSplit = stringExtra.split(",");
                int i16 = yy0.t1.f440489a;
                if (strArrSplit == null || strArrSplit.length == 0) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    for (String str : strArrSplit) {
                        arrayList.add(str);
                    }
                }
                this.f193507p = arrayList;
            }
            this.f193508q = getIntent().getIntExtra("max_limit_num", 0);
        }
        LinkedList linkedList = new LinkedList();
        if (getIntent().getBooleanExtra("grou_order_by_conversation_time", false)) {
            List<String> listC = es2.n.c();
            if (this.f193501g) {
                HashSet hashSet = new HashSet(((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().e1(nt0.s1.q()));
                for (String str2 : listC) {
                    ArrayList arrayList2 = this.f193505n;
                    if (arrayList2 == null || !arrayList2.contains(str2)) {
                        if (hashSet.contains(str2)) {
                            if (!this.f193504m ? true : !nt0.b2.C(str2)) {
                                linkedList.add(str2);
                            }
                        }
                    }
                }
            } else {
                for (String str3 : listC) {
                    ArrayList arrayList3 = this.f193505n;
                    if (arrayList3 == null || !arrayList3.contains(str3)) {
                        if (!this.f193504m ? true : !nt0.b2.C(str3)) {
                            linkedList.add(str3);
                        }
                    }
                }
            }
        } else {
            boolean zA = com.tencent.mm.contact.d.f61766g.a();
            lt4.a aVar = gl.b2.M1;
            ht4.e0 e0Var = com.tencent.mm.contact.l.f61773z2;
            lt4.i iVarD = new lt4.k0(aVar.z(), 1, 0).d(aVar.g(32, 0));
            if (zA) {
                lt4.a aVar2 = gl.b2.R1;
                iVarB = aVar2.i(2L).b(aVar2.i(4L));
            } else {
                lt4.a aVar3 = gl.b2.I1;
                iVarB = aVar3.p("'@chatroom'").b(aVar3.p("'@im.chatroom'"));
            }
            ((lt4.u) iVarD).f(iVarB);
            lt4.i0 i0Var = gl.b2.G1;
            lt4.a USERNAME = gl.b2.I1;
            kotlin.jvm.internal.o.f(USERNAME, "USERNAME");
            lt4.d0 d0VarH = i0Var.h(USERNAME);
            d0VarH.f300465d = iVarD;
            linkedList.addAll(d0VarH.a().l(rg0.j1.u().f345459f));
        }
        if (linkedList.isEmpty()) {
            this.f193512u = new LinkedList();
        } else {
            this.f193512u = zu4.e.f447591a.e(linkedList);
        }
        initView();
        if (this.f193506o) {
            addTextOptionMenu(1, getString(R.string.f46430vn), new f4(this), null, com.tencent.mm.ui.xa.GREEN);
            enableOptionMenu(1, false);
            if (this.f193506o && this.f193503i) {
                enableOptionMenu(1, true);
                updateOptionMenuText(1, getString(R.string.f46430vn));
            }
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }
}

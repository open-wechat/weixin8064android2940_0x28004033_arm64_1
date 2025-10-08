package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import dz0.pa;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import wq4.k91;

/* loaded from: classes.dex */
public final class o9 extends UIComponent implements pp2.v7 {
    public int A;

    /* renamed from: d, reason: collision with root package name */
    public final String f110846d;

    /* renamed from: e, reason: collision with root package name */
    public View f110847e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f110848f;

    /* renamed from: g, reason: collision with root package name */
    public RecyclerView f110849g;

    /* renamed from: h, reason: collision with root package name */
    public ProgressBar f110850h;

    /* renamed from: i, reason: collision with root package name */
    public o55.r f110851i;

    /* renamed from: m, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.i1 f110852m;

    /* renamed from: n, reason: collision with root package name */
    public od2.v8 f110853n;

    /* renamed from: o, reason: collision with root package name */
    public final int[] f110854o;

    /* renamed from: p, reason: collision with root package name */
    public int f110855p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f110856q;

    /* renamed from: r, reason: collision with root package name */
    public LinkedList f110857r;

    /* renamed from: s, reason: collision with root package name */
    public int f110858s;

    /* renamed from: t, reason: collision with root package name */
    public long f110859t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f110860u;

    /* renamed from: v, reason: collision with root package name */
    public int f110861v;

    /* renamed from: w, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f110862w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f110863x;

    /* renamed from: y, reason: collision with root package name */
    public int f110864y;

    /* renamed from: z, reason: collision with root package name */
    public long f110865z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o9(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110846d = "FinderLiveVisitorRoleUIC";
        this.f110848f = true;
        this.f110854o = new int[2];
        this.f110857r = new LinkedList();
        this.f110858s = 1;
        this.f110859t = Long.MIN_VALUE;
        this.f110860u = true;
        this.f110861v = 1;
        this.f110862w = kotlinx.coroutines.y0.a(((kotlinx.coroutines.b3) kotlinx.coroutines.r3.a(null, 1, null)).plus(kotlinx.coroutines.p1.f293216c));
        this.f110863x = true;
    }

    public final Intent B3() {
        md2.k4.f304092a.V2(this.f110857r, this.f110858s, this.f110859t);
        Intent intent = new Intent();
        int i16 = this.f110855p;
        if (i16 == 1) {
            intent.putExtra("KEY_IS_FROM_SETTING", this.f110856q);
        } else if (i16 == 2) {
            intent.putExtra("KEY_HAS_CHANGE_ROLE", this.f110861v != this.f110858s);
        }
        return intent;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object C3(kotlin.coroutines.Continuation r18) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.viewmodel.o9.C3(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void D3(int i16) {
        boolean z16 = md2.j4.f304079a.E() ? true : this.f110859t - ((long) kc.e()) <= 0;
        md2.k4.f304092a.H(this.f110857r);
        od2.v8 v8Var = this.f110853n;
        if (v8Var != null) {
            v8Var.v(i16, this.f110857r, z16);
        }
        od2.v8 v8Var2 = this.f110853n;
        if (v8Var2 != null) {
            v8Var2.notifyDataSetChanged();
        }
    }

    public final void E3() {
        String str = "before removeAliasInfo size:" + this.f110857r.size();
        String str2 = this.f110846d;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        Iterator it = this.f110857r.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            k91 k91Var = (k91) next;
            if (k91Var.getInteger(2) == 2) {
                it.remove();
                com.tencent.mm.sdk.platformtools.m2.j(str2, "removeAliasInfo:" + ah0.b0.g(k91Var), null);
                break;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(str2, "after removeAliasInfo size:" + this.f110857r.size(), null);
        md2.k4.f304092a.T2(this.f110857r);
    }

    public final void F3() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f110846d, "setActivityResult fromSetting:" + this.f110856q + ", " + md2.k4.f304092a.O2(this.f110846d, this.f110857r, this.f110858s, this.f110859t), null);
        getActivity().setResult(-1, B3());
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f110846d, "requestCode:" + i16 + ",resultCode:" + i17 + ",data:" + intent, null);
            if (i17 == -1) {
                String str = "";
                if (intent == null || (stringExtra = intent.getStringExtra("KEY_ALIAS_VISITOR_NICKNAME")) == null) {
                    stringExtra = "";
                }
                if (intent == null || (stringExtra2 = intent.getStringExtra("KEY_ALIAS_VISITOR_AVATAR")) == null) {
                    stringExtra2 = "";
                }
                if (intent != null && (stringExtra3 = intent.getStringExtra("KEY_ALIAS_VISITOR_USERNAME")) != null) {
                    str = stringExtra3;
                }
                k91 k91Var = new k91();
                k91Var.set(0, stringExtra);
                k91Var.set(1, stringExtra2);
                k91Var.set(3, str);
                k91Var.set(2, 2);
                E3();
                if (this.f110857r.size() > 0) {
                    this.f110857r.add(1, k91Var);
                } else {
                    this.f110857r.add(k91Var);
                }
                od2.v8 v8Var = this.f110853n;
                if (v8Var != null) {
                    v8Var.v(this.f110858s, this.f110857r, true);
                }
                od2.v8 v8Var2 = this.f110853n;
                if (v8Var2 != null) {
                    v8Var2.notifyDataSetChanged();
                }
                md2.k4.f304092a.T2(this.f110857r);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        int i16;
        if (this.f110848f && ((i16 = this.f110855p) == 1 || i16 == 2)) {
            F3();
        }
        getActivity().finish();
        if (this.f110855p != 0) {
            getActivity().overridePendingTransition(R.anim.f34573p, R.anim.f34724e1);
        }
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        View view;
        this.f110847e = findViewById(R.id.ief);
        this.f110850h = (ProgressBar) findViewById(R.id.imc);
        boolean zG = md2.j4.f304079a.g();
        this.f110848f = zG;
        if (zG) {
            View view2 = this.f110847e;
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveVisitorRoleUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveVisitorRoleUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            View view3 = this.f110847e;
            if (view3 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveVisitorRoleUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveVisitorRoleUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ProgressBar progressBar = this.f110850h;
            if (progressBar != null) {
                progressBar.setVisibility(8);
            }
        }
        if (getIntent().getBooleanExtra("intent_status_from_privacy_to_video_setting", false) && (view = this.f110847e) != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveVisitorRoleUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLiveVisitorRoleUIC", "onCreate", "(Landroid/os/Bundle;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f110849g = (RecyclerView) findViewById(R.id.p4b);
        od2.v8 v8Var = new od2.v8();
        this.f110853n = v8Var;
        v8Var.f318643d = new c9(this);
        v8Var.f318644e = new d9(this);
        RecyclerView recyclerView = this.f110849g;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
            recyclerView.setAdapter(this.f110853n);
            recyclerView.P(new e9(this));
        }
        this.f110855p = getIntent().getIntExtra("KEY_SOURCE", 0);
        this.f110856q = getIntent().getBooleanExtra("KEY_IS_FROM_SETTING", true);
        this.f110860u = getIntent().getBooleanExtra("KEY_CAN_MODEI_ALIAS", true);
        if (this.f110856q || this.f110855p == 2) {
            this.f110857r = ld2.g2.f297647a.b();
            k12.b bVar = k12.b.f285577e;
            this.f110858s = bVar.u1().getInteger(4);
            this.f110859t = bVar.u1().getLong(5);
        } else {
            Serializable serializableExtra = getIntent().getSerializableExtra("KEY_VISITOR_ROLE_LIST");
            List<byte[]> list = serializableExtra instanceof List ? (List) serializableExtra : null;
            if (list != null) {
                md2.k4 k4Var = md2.k4.f304092a;
                LinkedList linkedList = this.f110857r;
                if (linkedList == null) {
                    linkedList = new LinkedList();
                } else {
                    linkedList.clear();
                }
                for (byte[] bArr : list) {
                    k91 k91Var = new k91();
                    k91Var.parseFrom(bArr);
                    linkedList.add(k91Var);
                }
            }
            this.f110858s = getIntent().getIntExtra("KEY_VISITOR_ROLE", 1);
            this.f110859t = getIntent().getLongExtra("KEY_MODIFY_TIME", Long.MIN_VALUE);
        }
        if (this.f110857r.size() > 0) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_ALIAS_GUIDE_SHOW_BOOLEAN_SYNC, Boolean.TRUE);
        }
        this.f110861v = this.f110858s;
        String str = "parseInten fromSetting:" + this.f110856q + ',' + md2.k4.f304092a.O2(this.f110846d, this.f110857r, this.f110858s, this.f110859t);
        String str2 = this.f110846d;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        D3(this.f110858s);
        com.tencent.mm.sdk.platformtools.m2.j(str2, "onCreate enableVisitorRoleEntrance:" + this.f110848f, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        kotlinx.coroutines.y0.e(this.f110862w, null, 1, null);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        ((dz0.d2) ((pa) bv4.n0.c(pa.class))).getClass();
        ((dz0.w6) bv4.n0.c(dz0.w6.class)).N.e(65536, 9);
    }
}

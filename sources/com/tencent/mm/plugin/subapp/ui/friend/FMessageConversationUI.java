package com.tencent.mm.plugin.subapp.ui.friend;

import android.os.Bundle;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.booter.notification.x;
import com.tencent.mm.modelsimple.h1;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.q6;
import com.tencent.mm.storage.s6;
import com.tencent.mm.ui.MMActivity;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import je0.c;
import nt0.n8;
import nt0.w1;
import p90.j;
import r53.i3;
import rg0.j1;
import rz0.p0;
import tw4.t4;
import v24.n;
import v24.o;
import v24.p;
import v24.q;
import v24.r;
import v24.s;
import v24.t;
import v24.u;
import v24.v;
import yv0.w;
import yy0.e;

/* loaded from: classes7.dex */
public class FMessageConversationUI extends MMActivity {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f162267q = 0;

    /* renamed from: e, reason: collision with root package name */
    public ListView f162268e;

    /* renamed from: f, reason: collision with root package name */
    public n f162269f;

    /* renamed from: g, reason: collision with root package name */
    public View f162270g;

    /* renamed from: h, reason: collision with root package name */
    public View f162271h;

    /* renamed from: n, reason: collision with root package name */
    public long f162274n;

    /* renamed from: o, reason: collision with root package name */
    public String f162275o;

    /* renamed from: i, reason: collision with root package name */
    public int f162272i = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f162273m = 0;

    /* renamed from: p, reason: collision with root package name */
    public final t4 f162276p = new v(this);

    public final void K6() {
        if (this.f162269f.getCount() > 0) {
            View viewFindViewById = this.f162270g.findViewById(R.id.mfo);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationUI", "updateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            a.f(viewFindViewById, "com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationUI", "updateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = this.f162271h.findViewById(R.id.f39439lm);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationUI", "updateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            a.f(viewFindViewById2, "com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationUI", "updateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewFindViewById3 = this.f162270g.findViewById(R.id.mfo);
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationUI", "updateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        a.f(viewFindViewById3, "com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationUI", "updateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById4 = this.f162271h.findViewById(R.id.f39439lm);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationUI", "updateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
        a.f(viewFindViewById4, "com/tencent/mm/plugin/subapp/ui/friend/FMessageConversationUI", "updateStatus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45161bb1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void initView() {
        this.f162269f = new n(getContext());
        w.aa().add(this.f162269f);
        ((u1) ((i3) j1.s(i3.class))).fa().a(this.f162269f);
        this.f162269f.f196428h = new o(this);
        this.f162268e = (ListView) findViewById(R.id.g_b);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.f45165bb5, (ViewGroup) null);
        this.f162270g = viewInflate;
        viewInflate.findViewById(R.id.mfo).setOnClickListener(new p(this));
        this.f162268e.addHeaderView(this.f162270g);
        View viewInflate2 = LayoutInflater.from(getContext()).inflate(R.layout.f45162bb2, (ViewGroup) null);
        this.f162271h = viewInflate2;
        viewInflate2.findViewById(R.id.f39437lk).setOnClickListener(new q(this));
        this.f162268e.addHeaderView(this.f162271h);
        this.f162268e.setAdapter((ListAdapter) this.f162269f);
        K6();
        this.f162268e.setOnTouchListener(new r(this));
        this.f162268e.setOnItemLongClickListener(new s(this, new o55.r(this)));
        this.f162268e.setOnItemClickListener(new v24.a(getContext(), this.f162269f, this.f162268e.getHeaderViewsCount() > 0));
        addTextOptionMenu(0, getString(R.string.gum), new t(this));
        setBackBtn(new u(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setMMTitle(R.string.fbf);
        hideActionbarLine();
        try {
            ((x) n8.f()).h();
        } catch (Exception e16) {
            m2.n("MicroMsg.FMessageConversationUI", e16, "try cancel notification fail", new Object[0]);
        }
        if (!j1.a()) {
            finish();
            return;
        }
        initView();
        if (j1.a() && p0.a() && !p0.g()) {
            HashSet hashSet = e.f440396a;
            if (r4.G().getInt("ADDRBOOK_HAD_UPDATE_KEY", 0) != 1) {
                boolean z16 = (w1.q() & 256) == 0;
                m2.j("MicroMsg.FMessageConversationUI", "mark addr book had update. %b", Boolean.valueOf(z16));
                if (z16) {
                    e.a(e.f440397b);
                }
            }
        }
        ((kq1.a) ((kq1.a) ((lq1.v) n0.c(lq1.v.class))).Ld(this, qq1.c.FMessageConversationUI)).sd(this, qq1.a.NewFriends);
        if (w.aa().R0() > 0) {
            ((o90.e) ((j) n0.c(j.class))).getClass();
            h1.M("fmessage", 2);
        }
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) contextMenuInfo;
        q6 q6Var = (q6) this.f162269f.getItem(adapterContextMenuInfo.position);
        if (q6Var == null) {
            m2.e("MicroMsg.FMessageConversationUI", "onItemLongClick, item is null, pos = " + adapterContextMenuInfo.position, null);
            return;
        }
        if (!x8.K0(q6Var.field_displayName)) {
            x90.x xVar = (x90.x) n0.c(x90.x.class);
            String str = q6Var.field_displayName;
            ((w90.e) xVar).getClass();
            contextMenu.setHeaderTitle(a0.i(this, str));
        }
        contextMenu.add(0, 0, 0, R.string.f46338t0);
        this.f162274n = q6Var.field_fmsgSysRowId;
        this.f162275o = q6Var.field_talker;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (this.f162269f != null) {
            w.aa().remove(this.f162269f);
            ((u1) ((i3) j1.s(i3.class))).fa().e(this.f162269f);
        }
        if (!j1.b().m()) {
            m2.s("MicroMsg.FMessageConversationUI", "account not init.", null);
            return;
        }
        s6 s6VarAa = w.aa();
        if (s6VarAa.f183776d.i("fmessage_conversation", "update fmessage_conversation set isNew = 0")) {
            s6VarAa.doNotify();
        } else {
            m2.e("MicroMsg.FMessageConversationStorage", "clearAllNew fail", null);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (w.aa().R0() > 0) {
            ((o90.e) ((j) n0.c(j.class))).getClass();
            h1.M("fmessage", 2);
        }
        n8.b().q().w(143618, 0);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (j1.a()) {
            return;
        }
        finish();
    }
}

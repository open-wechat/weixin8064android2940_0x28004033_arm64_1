package com.tencent.mm.ui.chatting.component;

import android.content.Intent;
import android.view.View;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

@ym.c(exportInterface = hx4.l1.class)
/* loaded from: classes7.dex */
public class tg extends a implements hx4.l1 {

    /* renamed from: e, reason: collision with root package name */
    public View f188142e;

    /* renamed from: n, reason: collision with root package name */
    public ArrayList f188148n;

    /* renamed from: p, reason: collision with root package name */
    public TextView f188150p;

    /* renamed from: q, reason: collision with root package name */
    public ListView f188151q;

    /* renamed from: r, reason: collision with root package name */
    public View f188152r;

    /* renamed from: s, reason: collision with root package name */
    public com.tencent.mm.ui.chatting.x6 f188153s;

    /* renamed from: f, reason: collision with root package name */
    public boolean f188143f = false;

    /* renamed from: g, reason: collision with root package name */
    public boolean f188144g = false;

    /* renamed from: h, reason: collision with root package name */
    public boolean f188145h = false;

    /* renamed from: i, reason: collision with root package name */
    public boolean f188146i = false;

    /* renamed from: m, reason: collision with root package name */
    public long f188147m = -1;

    /* renamed from: o, reason: collision with root package name */
    public boolean f188149o = false;

    /* renamed from: t, reason: collision with root package name */
    public boolean f188154t = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f188155u = true;

    /* renamed from: v, reason: collision with root package name */
    public boolean f188156v = false;

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        this.f188156v = true;
        com.tencent.mm.ui.chatting.x6 x6Var = this.f188153s;
        if (x6Var != null) {
            x6Var.c();
        }
    }

    @Override // ym.d
    public void K(int i16, int i17, Intent intent) {
        if (((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class))).R && this.f188154t) {
            k0();
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        this.f188143f = this.f186947d.f315264l.getBooleanExtra("show_search_chat_content_result", false).booleanValue();
        this.f188148n = this.f186947d.f315264l.getStringArrayList("highlight_keyword_list");
        this.f188147m = this.f186947d.f315264l.getLongExtra("msg_local_id", -1L);
        this.f188144g = this.f186947d.f315264l.getBooleanExtra("from_global_search", false).booleanValue();
        this.f188145h = this.f186947d.f315264l.getBooleanExtra("from_date_search", false).booleanValue();
        this.f186947d.f315264l.getBooleanExtra("img_gallery_enter_from_chatting_ui", false).booleanValue();
        this.f188146i = this.f186947d.f315264l.getBooleanExtra("from_service_notify_content_search", false).booleanValue();
    }

    public void i0(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.SearchComponent", "search result count %d, in edit mode %B, can report %B", Integer.valueOf(i16), Boolean.valueOf(this.f188154t), Boolean.valueOf(this.f188155u));
        if (this.f188154t) {
            if (this.f188155u && i16 >= 0) {
                this.f188155u = false;
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10811, 2);
            }
            if (i16 > 0) {
                this.f188151q.setVisibility(0);
                this.f186947d.N(8);
                this.f188150p.setVisibility(8);
                View view = this.f188152r;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/SearchComponent", "changeViewShow", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/ui/chatting/component/SearchComponent", "changeViewShow", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (i16 == 0) {
                this.f188151q.setVisibility(8);
                this.f186947d.N(8);
                this.f188150p.setVisibility(0);
                View view2 = this.f188152r;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/component/SearchComponent", "changeViewShow", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/ui/chatting/component/SearchComponent", "changeViewShow", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            this.f188151q.setVisibility(8);
            this.f186947d.N(0);
            this.f188150p.setVisibility(8);
            View view3 = this.f188152r;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/ui/chatting/component/SearchComponent", "changeViewShow", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/ui/chatting/component/SearchComponent", "changeViewShow", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void j0() {
        this.f188154t = true;
        this.f186947d.N(8);
        View view = this.f188142e;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/SearchComponent", "enterEditSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/component/SearchComponent", "enterEditSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            com.tencent.mm.ui.chatting.x6 x6Var = this.f188153s;
            if (x6Var != null) {
                x6Var.f193290o = this.f186947d.v();
            }
        } else {
            w3.d(this.f186947d.f315264l, R.id.mdk);
            View viewC = this.f186947d.c(R.id.mds);
            this.f188142e = viewC;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewC, arrayList2.toArray(), "com/tencent/mm/ui/chatting/component/SearchComponent", "enterEditSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewC.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewC, "com/tencent/mm/ui/chatting/component/SearchComponent", "enterEditSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f188152r = this.f186947d.c(R.id.mdi);
            this.f186947d.o().setFocusable(false);
            this.f186947d.o().setFocusableInTouchMode(false);
            this.f188152r.setOnClickListener(new qg(this));
            View view2 = this.f188152r;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/ui/chatting/component/SearchComponent", "enterEditSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/chatting/component/SearchComponent", "enterEditSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f188150p = (TextView) this.f186947d.c(R.id.dfr);
            com.tencent.mm.ui.chatting.x6 x6Var2 = new com.tencent.mm.ui.chatting.x6(this.f186947d.g(), new com.tencent.mm.storage.i8(), this.f186947d.v(), this.f186947d.r(), this.f186947d.A() || ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) this.f186947d.f315255c.a(hx4.g.class))).f187076s);
            this.f188153s = x6Var2;
            x6Var2.f193294s = new rg(this);
            ListView listView = (ListView) this.f186947d.c(R.id.mdj);
            this.f188151q = listView;
            listView.setVisibility(0);
            this.f188151q.setAdapter((ListAdapter) this.f188153s);
            this.f188151q.setOnItemClickListener(new sg(this));
            this.f188151q.setOnTouchListener(new og(this));
        }
        i0(-1);
    }

    public void k0() {
        this.f188154t = false;
        this.f188155u = true;
        TextView textView = this.f188150p;
        if (textView != null) {
            textView.setVisibility(8);
        }
        View view = this.f188152r;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/SearchComponent", "exitEditSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/component/SearchComponent", "exitEditSearchMode", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ListView listView = this.f188151q;
        if (listView != null) {
            listView.setVisibility(8);
        }
        this.f186947d.N(0);
        this.f186947d.w();
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void x() {
        if (this.f188154t) {
            k0();
            ((e5) ((hx4.x) this.f186947d.f315255c.a(hx4.x.class))).l0();
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void y() {
        if (this.f188147m >= 0 && !this.f188156v) {
            com.tencent.mm.sdk.platformtools.x3.i(new pg(this), 2000L);
        }
        if (this.f188143f || this.f188144g || this.f188145h || this.f188146i) {
            long longExtra = this.f186947d.f315264l.getLongExtra("msg_local_id", -1L);
            String stringExtra = this.f186947d.f315264l.getStringExtra("Chat_User");
            int intExtra = this.f186947d.f315264l.getIntExtra("SELECTION_TOP_OFFSET", 0);
            ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) this.f186947d.f315255c.a(hx4.w.class))).O0(stringExtra, longExtra, false, true, false, intExtra, false, hy4.m.ACTION_POSITION);
        }
    }
}

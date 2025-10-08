package com.tencent.mm.ui.chatting.component;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

@ym.c(exportInterface = hx4.m.class)
/* loaded from: classes7.dex */
public final class a1 extends a implements hx4.m {
    public int A;
    public int B;

    /* renamed from: e */
    public View f186948e;

    /* renamed from: f */
    public TextView f186949f;

    /* renamed from: g */
    public WeImageView f186950g;

    /* renamed from: h */
    public View f186951h;

    /* renamed from: i */
    public LinearLayout f186952i;

    /* renamed from: m */
    public TextView f186953m;

    /* renamed from: n */
    public WeImageView f186954n;

    /* renamed from: o */
    public View f186955o;

    /* renamed from: p */
    public boolean f186956p;

    /* renamed from: q */
    public com.tencent.mm.storage.i8 f186957q;

    /* renamed from: r */
    public com.tencent.mm.storage.i8 f186958r;

    /* renamed from: s */
    public com.tencent.mm.storage.i8 f186959s;

    /* renamed from: t */
    public com.tencent.mm.storage.i8 f186960t;

    /* renamed from: u */
    public com.tencent.mm.storage.i8 f186961u;

    /* renamed from: v */
    public boolean f186962v;

    /* renamed from: y */
    public int f186965y;

    /* renamed from: w */
    public boolean f186963w = true;

    /* renamed from: x */
    public long f186964x = -1;

    /* renamed from: z */
    public final HashSet f186966z = new HashSet();

    /* JADX WARN: Removed duplicated region for block: B:169:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x013e  */
    @Override // ym.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void R(long r19, java.lang.String r21) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 556
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.a1.R(long, java.lang.String):void");
    }

    @Override // ym.d
    public void S() {
        this.f186956p = true;
        this.A = 0;
        this.B = 0;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatItemQuickSelectComponent", "onEnterEditMode", null);
        k0();
        o0();
        hx4.r0 r0Var = (hx4.r0) this.f186947d.f315255c.a(hx4.r0.class);
        x0 x0Var = new x0(this);
        tb tbVar = (tb) r0Var;
        tbVar.f188114p.b(R.string.sg);
        TextView textView = tbVar.f188114p.f195787e;
        if (textView != null) {
            textView.setVisibility(8);
        }
        com.tencent.mm.ui.j jVar = tbVar.f188114p;
        jVar.f195803u = false;
        jVar.c(x0Var);
        q0("onEnterEditMode");
    }

    @Override // ym.d
    public void T() {
        n0("onEnterSearch");
    }

    @Override // ym.d
    public void U() throws Resources.NotFoundException {
        this.f186956p = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatItemQuickSelectComponent", "onExitEditMode", null);
        q0("state");
        this.f186957q = null;
        this.f186958r = null;
        this.f186959s = null;
        this.f186960t = null;
        this.f186961u = null;
        n0("onExitEditMode");
        ((tb) ((hx4.r0) this.f186947d.f315255c.a(hx4.r0.class))).B();
        tb tbVar = (tb) ((hx4.r0) this.f186947d.f315255c.a(hx4.r0.class));
        tbVar.u0(tbVar.D);
        com.tencent.mm.ui.j jVar = tbVar.f188114p;
        jVar.f195803u = true;
        TextView textView = jVar.f195787e;
        if (textView != null && jVar.f195801s > 0) {
            textView.setVisibility(0);
            textView.setText(Integer.toString(jVar.f195801s));
        }
        tbVar.f188114p.a(0);
        View view = this.f186955o;
        if (view != null) {
            this.f186947d.o().removeFooterView(view);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatItemQuickSelectComponent", "remove list_footer_fake_view", null);
            this.f186955o = null;
        }
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        Boolean booleanExtra = this.f186947d.f315264l.getBooleanExtra("key_record_msg_select", false);
        kotlin.jvm.internal.o.f(booleanExtra, "getBooleanExtra(...)");
        this.f186962v = booleanExtra.booleanValue();
        this.f186964x = this.f186947d.f315264l.getLongExtra("key_record_select_min_msg_id", -1L);
        this.f186965y = this.f186947d.f315264l.getIntExtra("key_record_select_msg_num", 0);
        if (this.f186962v) {
            o0();
        }
        ArrayList<String> stringArrayList = this.f186947d.f315264l.getStringArrayList("key_record_selected_msg_list");
        if (stringArrayList != null) {
            Iterator<String> it = stringArrayList.iterator();
            while (it.hasNext()) {
                this.f186966z.add(Long.valueOf(com.tencent.mm.sdk.platformtools.x8.U(it.next(), 0L)));
            }
        }
        StringBuilder sb6 = new StringBuilder("lastSelectMinMsgId=");
        sb6.append(this.f186964x);
        sb6.append(", lastSelectMsgNum=");
        sb6.append(this.f186965y);
        sb6.append(", lastSelectedMsgList=");
        sb6.append(stringArrayList != null ? Integer.valueOf(stringArrayList.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatItemQuickSelectComponent", sb6.toString(), null);
        n0("chatting init");
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x00ff  */
    @Override // ym.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b0() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 453
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.a1.b0():void");
    }

    @Override // ym.d
    public void f0(View view, int i16, int i17, int i18, int i19) {
        if (p0()) {
            y0(view instanceof RecyclerView ? (RecyclerView) view : null);
            if (i19 > 0) {
                if (i0()) {
                    u0();
                    return;
                } else if (j0()) {
                    w0();
                    return;
                } else {
                    n0("onScrollToUp");
                    return;
                }
            }
            if (i19 < 0) {
                if (j0()) {
                    w0();
                } else if (i0()) {
                    u0();
                } else {
                    n0("onScrollToDown");
                }
            }
        }
    }

    public final boolean i0() {
        com.tencent.mm.storage.i8 i8Var = this.f186960t;
        if (i8Var == null || this.f186958r == null) {
            return false;
        }
        long createTime = i8Var != null ? i8Var.getCreateTime() : Long.MIN_VALUE;
        com.tencent.mm.storage.i8 i8Var2 = this.f186958r;
        return createTime > (i8Var2 != null ? i8Var2.getCreateTime() : Database.DictDefaultMatchValue);
    }

    public final boolean j0() {
        com.tencent.mm.storage.i8 i8Var;
        if (this.f186957q == null || (i8Var = this.f186959s) == null) {
            return false;
        }
        long createTime = i8Var != null ? i8Var.getCreateTime() : Database.DictDefaultMatchValue;
        com.tencent.mm.storage.i8 i8Var2 = this.f186957q;
        return createTime < (i8Var2 != null ? i8Var2.getCreateTime() : Long.MIN_VALUE);
    }

    public void k0() {
        if (this.f186955o == null) {
            View viewInflate = this.f186947d.g().getLayoutInflater().inflate(R.layout.xo, (ViewGroup) null);
            this.f186955o = viewInflate;
            if (viewInflate != null) {
                this.f186947d.o().addFooterView(viewInflate);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatItemQuickSelectComponent", "add new list_footer_fake_view", null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00a4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Long l0(int r8) {
        /*
            r7 = this;
            nx4.c r0 = r7.f186947d
            com.tencent.mm.ui.chatting.manager.i r0 = r0.f315255c
            java.lang.Class<hx4.w> r1 = hx4.w.class
            ym.e r0 = r0.a(r1)
            hx4.w r0 = (hx4.w) r0
            com.tencent.mm.ui.chatting.adapter.k r0 = (com.tencent.mm.ui.chatting.adapter.k) r0
            com.tencent.mm.storage.i8 r1 = r0.getItem(r8)
            r2 = 0
            if (r1 != 0) goto L16
            return r2
        L16:
            boolean r0 = r0.B0(r1)
            r3 = 1
            if (r0 == 0) goto Lbe
            nx4.c r0 = r7.f186947d
            com.tencent.mm.pluginsdk.ui.tools.m3 r0 = r0.o()
            boolean r4 = r0 instanceof androidx.recyclerview.widget.RecyclerView
            if (r4 == 0) goto L2a
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            goto L2b
        L2a:
            r0 = r2
        L2b:
            if (r0 == 0) goto L32
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
            goto L33
        L32:
            r0 = r2
        L33:
            boolean r4 = r0 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r4 == 0) goto L3a
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
            goto L3b
        L3a:
            r0 = r2
        L3b:
            r4 = 2
            if (r0 != 0) goto L3f
            goto L79
        L3f:
            nx4.c r5 = r7.f186947d
            int r5 = r5.m()
            int r5 = r5 + r8
            android.view.View r0 = r0.findViewByPosition(r5)
            if (r0 == 0) goto L54
            r5 = 2131299953(0x7f090e71, float:1.8217922E38)
            android.view.View r0 = r0.findViewById(r5)
            goto L55
        L54:
            r0 = r2
        L55:
            if (r0 != 0) goto L58
            goto L79
        L58:
            int r5 = r0.getVisibility()
            r6 = 8
            if (r5 != r6) goto L7b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "visibility of checkBox item="
            r0.<init>(r5)
            r0.append(r8)
            java.lang.String r5 = " is GONE!"
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            java.lang.String r5 = "MicroMsg.ChatItemQuickSelectComponent"
            com.tencent.mm.sdk.platformtools.m2.s(r5, r0, r2)
        L79:
            r0 = r2
            goto L8b
        L7b:
            int[] r5 = new int[r4]
            r0.getLocationOnScreen(r5)
            r5 = r5[r3]
            int r0 = r0.getHeight()
            int r5 = r5 + r0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
        L8b:
            android.view.View r5 = r7.f186948e
            if (r5 == 0) goto La0
            int[] r4 = new int[r4]
            r5.getLocationOnScreen(r4)
            r4 = r4[r3]
            int r5 = r5.getHeight()
            int r4 = r4 + r5
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto La1
        La0:
            r4 = r2
        La1:
            r5 = 0
            if (r0 == 0) goto Lb1
            if (r4 == 0) goto Lb1
            int r0 = r0.intValue()
            int r4 = r4.intValue()
            if (r0 <= r4) goto Lb1
            r5 = r3
        Lb1:
            if (r5 == 0) goto Lbe
            r7.f186959s = r1
            long r0 = r1.getMsgId()
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
            return r8
        Lbe:
            r7.f186959s = r2
            int r8 = r8 + r3
            java.lang.Long r8 = r7.l0(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.a1.l0(int):java.lang.Long");
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x009a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Long m0(int r8) {
        /*
            r7 = this;
            nx4.c r0 = r7.f186947d
            com.tencent.mm.ui.chatting.manager.i r0 = r0.f315255c
            java.lang.Class<hx4.w> r1 = hx4.w.class
            ym.e r0 = r0.a(r1)
            hx4.w r0 = (hx4.w) r0
            com.tencent.mm.ui.chatting.adapter.k r0 = (com.tencent.mm.ui.chatting.adapter.k) r0
            com.tencent.mm.storage.i8 r1 = r0.getItem(r8)
            r2 = 0
            if (r1 != 0) goto L16
            return r2
        L16:
            boolean r0 = r0.B0(r1)
            r3 = 1
            if (r0 == 0) goto Lb4
            nx4.c r0 = r7.f186947d
            com.tencent.mm.pluginsdk.ui.tools.m3 r0 = r0.o()
            boolean r4 = r0 instanceof androidx.recyclerview.widget.RecyclerView
            if (r4 == 0) goto L2a
            androidx.recyclerview.widget.RecyclerView r0 = (androidx.recyclerview.widget.RecyclerView) r0
            goto L2b
        L2a:
            r0 = r2
        L2b:
            if (r0 == 0) goto L32
            androidx.recyclerview.widget.RecyclerView$LayoutManager r0 = r0.getLayoutManager()
            goto L33
        L32:
            r0 = r2
        L33:
            boolean r4 = r0 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r4 == 0) goto L3a
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0
            goto L3b
        L3a:
            r0 = r2
        L3b:
            r4 = 2
            if (r0 != 0) goto L3f
            goto L79
        L3f:
            nx4.c r5 = r7.f186947d
            int r5 = r5.m()
            int r5 = r5 + r8
            android.view.View r0 = r0.findViewByPosition(r5)
            if (r0 == 0) goto L54
            r5 = 2131299953(0x7f090e71, float:1.8217922E38)
            android.view.View r0 = r0.findViewById(r5)
            goto L55
        L54:
            r0 = r2
        L55:
            if (r0 != 0) goto L58
            goto L79
        L58:
            int r5 = r0.getVisibility()
            r6 = 8
            if (r5 != r6) goto L7b
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r5 = "visibility of checkBox item="
            r0.<init>(r5)
            r0.append(r8)
            java.lang.String r5 = " is GONE!"
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            java.lang.String r5 = "MicroMsg.ChatItemQuickSelectComponent"
            com.tencent.mm.sdk.platformtools.m2.s(r5, r0, r2)
        L79:
            r0 = r2
            goto L86
        L7b:
            int[] r5 = new int[r4]
            r0.getLocationOnScreen(r5)
            r0 = r5[r3]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L86:
            android.view.View r5 = r7.f186951h
            if (r5 == 0) goto L96
            int[] r4 = new int[r4]
            r5.getLocationOnScreen(r4)
            r4 = r4[r3]
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L97
        L96:
            r4 = r2
        L97:
            r5 = 0
            if (r0 == 0) goto La7
            if (r4 == 0) goto La7
            int r0 = r0.intValue()
            int r4 = r4.intValue()
            if (r0 >= r4) goto La7
            r5 = r3
        La7:
            if (r5 == 0) goto Lb4
            r7.f186960t = r1
            long r0 = r1.getMsgId()
            java.lang.Long r8 = java.lang.Long.valueOf(r0)
            return r8
        Lb4:
            r7.f186960t = r2
            int r8 = r8 - r3
            java.lang.Long r8 = r7.m0(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.a1.m0(int):java.lang.Long");
    }

    public final void n0(String str) {
        View view = this.f186948e;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/ChatItemQuickSelectComponent", "hideAllQuickSelectView", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/component/ChatItemQuickSelectComponent", "hideAllQuickSelectView", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f186951h;
        if (view2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/ui/chatting/component/ChatItemQuickSelectComponent", "hideAllQuickSelectView", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/ui/chatting/component/ChatItemQuickSelectComponent", "hideAllQuickSelectView", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void o0() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatItemQuickSelectComponent", "initViews: chattingQuickSelectRootUp=" + this.f186948e + ", chattingQuickSelectRootDown=" + this.f186951h, null);
        if (this.f186948e == null || this.f186951h == null) {
            ViewStub viewStub = (ViewStub) this.f186947d.c(R.id.skh);
            this.f186948e = viewStub != null ? viewStub.inflate() : null;
            View viewC = this.f186947d.c(R.id.skd);
            if (viewC instanceof LinearLayout) {
            }
            View viewC2 = this.f186947d.c(R.id.skj);
            this.f186949f = viewC2 instanceof TextView ? (TextView) viewC2 : null;
            View viewC3 = this.f186947d.c(R.id.skf);
            this.f186950g = viewC3 instanceof WeImageView ? (WeImageView) viewC3 : null;
            ViewStub viewStub2 = (ViewStub) this.f186947d.c(R.id.skg);
            this.f186951h = viewStub2 != null ? viewStub2.inflate() : null;
            View viewC4 = this.f186947d.c(R.id.skc);
            this.f186952i = viewC4 instanceof LinearLayout ? (LinearLayout) viewC4 : null;
            View viewC5 = this.f186947d.c(R.id.ski);
            this.f186953m = viewC5 instanceof TextView ? (TextView) viewC5 : null;
            View viewC6 = this.f186947d.c(R.id.ske);
            this.f186954n = viewC6 instanceof WeImageView ? (WeImageView) viewC6 : null;
            TextView textView = this.f186949f;
            if (textView != null) {
                com.tencent.mm.ui.sj.b(textView);
            }
            TextView textView2 = this.f186953m;
            if (textView2 != null) {
                com.tencent.mm.ui.sj.b(textView2);
            }
        }
    }

    public final boolean p0() {
        return this.f186956p || this.f186962v;
    }

    public final void q0(String str) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(str);
        sb6.append(": ");
        sb6.append("mFirstSelectMsg: " + v0(this.f186957q) + " mLastSelectMsg: " + v0(this.f186958r) + " mTopCanSelectMsg: " + v0(this.f186959s) + " mBottomCanSelectMsg: " + v0(this.f186960t) + " mLastTopCanSelectMsg: " + v0(null) + " mLastBottomCanSelectMsg: " + v0(this.f186961u));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatItemQuickSelectComponent", sb6.toString(), null);
    }

    public final void r0(boolean z16) {
        if (z16) {
            TextView textView = this.f186953m;
            if (textView != null) {
                textView.setText(R.string.n6w);
            }
            TextView textView2 = this.f186953m;
            if (textView2 != null) {
                textView2.setTextColor(this.f186947d.g().getColor(R.color.a5));
            }
            WeImageView weImageView = this.f186954n;
            if (weImageView != null) {
                weImageView.setIconColor(this.f186947d.g().getColor(R.color.a5));
            }
            View view = this.f186951h;
            if (view != null) {
                view.setOnClickListener(new y0(this));
            }
            LinearLayout linearLayout = this.f186952i;
            if (linearLayout != null) {
                linearLayout.setBackgroundResource(R.drawable.cyf);
                return;
            }
            return;
        }
        TextView textView3 = this.f186953m;
        if (textView3 != null) {
            textView3.setText(this.f186947d.g().getString(R.string.n6v, 100));
        }
        TextView textView4 = this.f186953m;
        if (textView4 != null) {
            textView4.setTextColor(this.f186947d.g().getColor(R.color.a84));
        }
        WeImageView weImageView2 = this.f186954n;
        if (weImageView2 != null) {
            weImageView2.setIconColor(this.f186947d.g().getColor(R.color.a84));
        }
        View view2 = this.f186951h;
        if (view2 != null) {
            view2.setOnClickListener(null);
        }
        LinearLayout linearLayout2 = this.f186952i;
        if (linearLayout2 != null) {
            linearLayout2.setBackgroundResource(R.drawable.cyg);
        }
    }

    public final void s0(boolean z16) {
        if (z16) {
            TextView textView = this.f186949f;
            if (textView != null) {
                textView.setText(R.string.n6w);
            }
            TextView textView2 = this.f186949f;
            if (textView2 != null) {
                textView2.setTextColor(this.f186947d.g().getColor(R.color.a5));
            }
            WeImageView weImageView = this.f186950g;
            if (weImageView != null) {
                weImageView.setIconColor(this.f186947d.g().getColor(R.color.a5));
            }
            View view = this.f186948e;
            if (view != null) {
                view.setOnClickListener(new z0(this));
            }
            View view2 = this.f186948e;
            if (view2 != null) {
                view2.setBackgroundResource(R.drawable.cyf);
                return;
            }
            return;
        }
        TextView textView3 = this.f186949f;
        if (textView3 != null) {
            textView3.setText(this.f186947d.g().getString(R.string.n6v, 100));
        }
        TextView textView4 = this.f186949f;
        if (textView4 != null) {
            textView4.setTextColor(this.f186947d.g().getColor(R.color.a84));
        }
        WeImageView weImageView2 = this.f186950g;
        if (weImageView2 != null) {
            weImageView2.setIconColor(this.f186947d.g().getColor(R.color.a84));
        }
        View view3 = this.f186948e;
        if (view3 != null) {
            view3.setOnClickListener(null);
        }
        View view4 = this.f186948e;
        if (view4 != null) {
            view4.setBackgroundResource(R.drawable.cyg);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u0() {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.a1.u0():void");
    }

    public final String v0(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            return LiteAppCenter.FRAMEWORK_TYPE_NONE;
        }
        return "{id=" + i8Var.getMsgId() + ", ct=" + i8Var.getCreateTime() + '}';
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x00fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void w0() {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.component.a1.w0():void");
    }

    public final void y0(RecyclerView recyclerView) {
        if (p0()) {
            RecyclerView.LayoutManager layoutManager = recyclerView != null ? recyclerView.getLayoutManager() : null;
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager == null) {
                return;
            }
            int iW = linearLayoutManager.w();
            int iY = linearLayoutManager.y();
            if (iW == -1 || iY == -1) {
                return;
            }
            int iM = iW - this.f186947d.m();
            int iM2 = (iY - this.f186947d.m()) - ((BaseChattingUIFragment) this.f186947d.f315265m).j0().getFooterViewsCount();
            l0(iM);
            m0(iM2);
            com.tencent.mm.storage.i8 i8Var = this.f186959s;
            if (kotlin.jvm.internal.o.b(null, i8Var != null ? Long.valueOf(i8Var.getMsgId()) : null)) {
                com.tencent.mm.storage.i8 i8Var2 = this.f186961u;
                Long lValueOf = i8Var2 != null ? Long.valueOf(i8Var2.getMsgId()) : null;
                com.tencent.mm.storage.i8 i8Var3 = this.f186960t;
                if (kotlin.jvm.internal.o.b(lValueOf, i8Var3 != null ? Long.valueOf(i8Var3.getMsgId()) : null)) {
                    return;
                }
            }
            this.f186961u = this.f186960t;
        }
    }
}

package com.tencent.mm.ui.conversation;

import android.content.Context;
import android.content.res.Resources;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GetConvEvent;
import com.tencent.mm.autogen.mmdata.rpt.TopSessionFoldStruct;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.nk;
import dl.qf;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes7.dex */
public class o5 implements nt0.i8, ht4.x0, s53.z {
    public boolean A;
    public m05.b B;
    public final IListener C;
    public boolean D;
    public int E;
    public int F;
    public long G;

    /* renamed from: d */
    public r3 f195041d;

    /* renamed from: e */
    public Context f195042e;

    /* renamed from: f */
    public ConversationListView f195043f;

    /* renamed from: g */
    public yp4.b f195044g;

    /* renamed from: h */
    public LinearLayout f195045h;

    /* renamed from: i */
    public View f195046i;

    /* renamed from: m */
    public TextView f195047m;

    /* renamed from: n */
    public int f195048n;

    /* renamed from: o */
    public int f195049o;

    /* renamed from: p */
    public int f195050p;

    /* renamed from: q */
    public int f195051q;

    /* renamed from: r */
    public int f195052r;

    /* renamed from: s */
    public int f195053s;

    /* renamed from: t */
    public int f195054t;

    /* renamed from: u */
    public int f195055u = -1;

    /* renamed from: v */
    public boolean f195056v;

    /* renamed from: w */
    public int f195057w;

    /* renamed from: x */
    public int f195058x;

    /* renamed from: y */
    public boolean f195059y;

    /* renamed from: z */
    public boolean f195060z;

    public o5() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.C = new IListener<GetConvEvent>(b0Var) { // from class: com.tencent.mm.ui.conversation.FolderHelper$convBoxEventListener$1
            {
                this.__eventId = -1733768384;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                w8 w8Var;
                HashMap mapO;
                Collection collectionValues;
                oh5.f0 f0Var;
                SparseArray[] sparseArrayArrP;
                SparseArray sparseArray;
                int size;
                int i16;
                oh5.f0 f0Var2;
                oh5.f0 f0Var3;
                oh5.f0 f0Var4;
                oh5.f0 f0Var5;
                HashMap mapO2;
                Collection collectionValues2;
                GetConvEvent event = (GetConvEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                qf qfVar = event.f51735g;
                int i17 = qfVar.f213914c;
                o5 o5Var = this.f194428d;
                ArrayList arrayList = null;
                if (i17 != 0) {
                    if (i17 != 1 || (w8Var = qfVar.f213912a) == null) {
                        return true;
                    }
                    r3 r3Var = o5Var.f195041d;
                    if (r3Var != null && (mapO = r3Var.o()) != null && (collectionValues = mapO.values()) != null) {
                        arrayList = new ArrayList();
                        for (Object obj : collectionValues) {
                            if (bu0.z.l(((com.tencent.mm.storage.p3) obj).l1())) {
                                arrayList.add(obj);
                            }
                        }
                    }
                    w8Var.a(arrayList);
                    return true;
                }
                r3 r3Var2 = o5Var.f195041d;
                if (r3Var2 == null || (sparseArrayArrP = r3Var2.p()) == null || (sparseArray = (SparseArray) ph5.z.L(sparseArrayArrP)) == null) {
                    f0Var = null;
                } else {
                    r3 r3Var3 = o5Var.f195041d;
                    if (r3Var3 == null || (mapO2 = r3Var3.o()) == null || (collectionValues2 = mapO2.values()) == null) {
                        size = 0;
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj2 : collectionValues2) {
                            if (((com.tencent.mm.storage.q3) nt0.n8.b().s()).L((com.tencent.mm.storage.p3) obj2)) {
                                arrayList2.add(obj2);
                            }
                        }
                        size = arrayList2.size();
                    }
                    int size2 = sparseArray.size();
                    if (size2 >= 0) {
                        int i18 = 0;
                        i16 = 0;
                        while (true) {
                            String str = (String) sparseArray.get(i18);
                            if (i18 < o5Var.f195054t + size) {
                                com.tencent.mm.storage.p3 p3VarM = o5Var.m(str);
                                if (kotlin.jvm.internal.o.b(p3VarM != null ? p3VarM.Z0() : null, "conversationboxservice") || kotlin.jvm.internal.o.b(str, "conversationboxservice") || kotlin.jvm.internal.o.b(str, qfVar.f213913b)) {
                                    i16++;
                                }
                            }
                            if (i18 == size2) {
                                break;
                            }
                            i18++;
                        }
                    } else {
                        i16 = 0;
                    }
                    if (kotlin.jvm.internal.o.b(sparseArray.get(o5Var.f195054t + size), "conversationboxservice")) {
                        i16++;
                    }
                    int i19 = size + o5Var.f195054t + i16;
                    String str2 = (String) sparseArray.get(i19);
                    f0Var = oh5.f0.f319900a;
                    if (str2 != null) {
                        com.tencent.mm.storage.p3 p3VarM2 = o5Var.m(str2);
                        if (p3VarM2 != null) {
                            w8 w8Var2 = qfVar.f213912a;
                            if (w8Var2 != null) {
                                w8Var2.b(p3VarM2.F0() + 1000);
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FolderHelper", "handleGetConvEvent updateConvTime: " + p3VarM2.F0() + ", talker: " + p3VarM2.l1() + ", position: " + i19 + ", offset: " + i16, null);
                            f0Var5 = f0Var;
                        } else {
                            f0Var5 = null;
                        }
                        if (f0Var5 == null) {
                            w8 w8Var3 = qfVar.f213912a;
                            if (w8Var3 != null) {
                                w8Var3.b(0L);
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FolderHelper", "handleGetConvEvent updateConvTime: 0", null);
                        }
                        f0Var2 = f0Var;
                    } else {
                        f0Var2 = null;
                    }
                    if (f0Var2 == null) {
                        int i26 = size2 < 1 ? 0 : size2 - 1;
                        String str3 = (String) sparseArray.get(i26);
                        if (str3 != null) {
                            com.tencent.mm.storage.p3 p3VarM3 = o5Var.m(str3);
                            if (p3VarM3 != null) {
                                w8 w8Var4 = qfVar.f213912a;
                                if (w8Var4 != null) {
                                    w8Var4.b(p3VarM3.F0() - 1000);
                                }
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FolderHelper", "handleGetConvEvent updateConvTime _lastUserName:" + str3 + " pos:" + i26, null);
                                f0Var4 = f0Var;
                            } else {
                                f0Var4 = null;
                            }
                            if (f0Var4 == null) {
                                w8 w8Var5 = qfVar.f213912a;
                                if (w8Var5 != null) {
                                    w8Var5.b(0L);
                                }
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FolderHelper", "handleGetConvEvent updateConvTime: 0, pos item is empty for findConversationWithDB", null);
                            }
                            f0Var3 = f0Var;
                        } else {
                            f0Var3 = null;
                        }
                        if (f0Var3 == null) {
                            w8 w8Var6 = qfVar.f213912a;
                            if (w8Var6 != null) {
                                w8Var6.b(0L);
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FolderHelper", "handleGetConvEvent updateConvTime: 0, pos item is empty", null);
                        }
                    }
                }
                if (f0Var != null) {
                    return true;
                }
                w8 w8Var7 = qfVar.f213912a;
                if (w8Var7 != null) {
                    w8Var7.b(0L);
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FolderHelper", "handleGetConvEvent updateConvTime: 0, pos is empty", null);
                return true;
            }
        };
        this.E = -1;
        this.F = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(com.tencent.mm.ui.conversation.o5 r8, s53.d0 r9, com.tencent.mm.storage.i8 r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.o5.a(com.tencent.mm.ui.conversation.o5, s53.d0, com.tencent.mm.storage.i8, boolean):void");
    }

    public static /* synthetic */ void h(o5 o5Var, int i16, boolean z16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkFoldBannerVisible");
        }
        if ((i17 & 2) != 0) {
            z16 = true;
        }
        o5Var.f(i16, z16);
    }

    public final void A(int i16, View view, TextView textView, int i17) {
        if (i16 == 131072) {
            if (view != null) {
                view.setRotation(0.0f);
            }
            if (textView != null) {
                Resources resources = textView.getResources();
                textView.setText(resources != null ? resources.getString(R.string.b1p, Integer.valueOf(i17)) : null);
            }
            this.f195057w = i17;
            return;
        }
        if (view != null) {
            view.setRotation(180.0f);
        }
        if (textView == null) {
            return;
        }
        Resources resources2 = textView.getResources();
        textView.setText(resources2 != null ? resources2.getString(R.string.b1q) : null);
    }

    public final void B(boolean z16) {
        if (this.f195042e == null || !rg0.j1.a() || this.f195045h == null || this.f195043f == null || this.f195041d == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FolderHelper", "acc is not ready!", null);
        } else {
            ah0.v.T(100L, new n5(this, z16));
        }
    }

    @Override // nt0.i8
    public void Q() {
        B(true);
    }

    @Override // s53.z
    public void T0(s53.e0 e0Var, s53.d0 d0Var) {
        ((rd5.t0) rd5.t0.f344539d).h(new g5(d0Var, this), "FolderHelper");
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0200  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int b(com.tencent.mm.storage.p3 r17, boolean r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.o5.b(com.tencent.mm.storage.p3, boolean, boolean):int");
    }

    public final void c(int i16, boolean z16) {
        if (z16) {
            try {
                i16 -= nk.c(this.f195042e);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FolderHelper", e16, "", new Object[0]);
                return;
            }
        }
        int iH = nk.h(this.f195042e);
        int iA = nk.a(this.f195042e);
        int iH2 = is4.a.h(this.f195042e, R.dimen.b2);
        int i17 = (i16 - iA) - iH2;
        this.f195051q = i17;
        this.f195053s = i16 - iH2;
        this.f195052r = iA + iH;
        this.f195054t = i17 / this.f195048n;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FolderHelper", "configParams, height: " + i16, null);
    }

    public final void d(com.tencent.mm.storage.p3 conv) {
        kotlin.jvm.internal.o.g(conv, "conv");
        String strZ0 = conv.Z0();
        if (!(strZ0 == null || strZ0.length() == 0) || com.tencent.mm.storage.d3.Q3(conv.l1())) {
            return;
        }
        conv.h2(536870912);
        boolean zS = s();
        zu4.g gVar = zu4.h.f447592a;
        if (!zS) {
            String strL1 = conv.l1();
            kotlin.jvm.internal.o.f(strL1, "getUsername(...)");
            gVar.d(strL1, conv.Z0(), conv.D0());
        } else {
            conv.W1("message_fold");
            String strL12 = conv.l1();
            kotlin.jvm.internal.o.f(strL12, "getUsername(...)");
            gVar.d(strL12, "message_fold", conv.D0());
        }
    }

    public final void e(String str, boolean z16) {
        com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(str);
        if (kotlin.jvm.internal.o.b(p3VarP != null ? p3VarP.Z0() : null, "message_fold")) {
            if (z16) {
                p3VarP.f2(536870912);
            }
            zu4.g gVar = zu4.h.f447592a;
            String strL1 = p3VarP.l1();
            kotlin.jvm.internal.o.f(strL1, "getUsername(...)");
            gVar.d(strL1, "", p3VarP.D0());
        }
    }

    public final void f(int i16, boolean z16) {
        LinearLayout linearLayout;
        LinearLayout linearLayout2 = this.f195045h;
        if (!(linearLayout2 != null && linearLayout2.getVisibility() == i16) && (linearLayout = this.f195045h) != null) {
            linearLayout.setVisibility(i16);
        }
        if (i16 == 0) {
            boolean z17 = com.tencent.mm.sdk.platformtools.r4.M("message_fold_config2").n("fold_button_status_int_sync", 65536) == 131072;
            int i17 = z17 ? 131072 : 262144;
            View view = this.f195046i;
            TextView textView = this.f195047m;
            int iB = (z16 && z17) ? zu4.h.f447592a.b() : this.f195057w;
            A(i17, view, textView, iB);
        }
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 stg, Object obj) {
        kotlin.jvm.internal.o.g(stg, "stg");
        kotlin.jvm.internal.o.g(obj, "obj");
        if (rg0.j1.a() && stg == nt0.n8.b().q()) {
            int iO1 = com.tencent.mm.sdk.platformtools.x8.o1(obj, 0);
            if (8193 == iO1) {
                B(true);
            }
            if (42 == iO1) {
                B(true);
                return;
            }
            return;
        }
        if (stg instanceof com.tencent.mm.storage.o7) {
            String str = (String) obj;
            if (i16 == 5) {
                if (com.tencent.mm.storage.d3.Q3(str)) {
                    ah0.v.V(new h5(this));
                } else {
                    B(true);
                }
                ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
                if (nt0.s1.y(str)) {
                    if (((k05.c) ((iw.j) bv4.n0.c(iw.j.class))).da() == 0) {
                        ((com.tencent.mm.storage.q3) nt0.n8.b().s()).k("conversationboxservice");
                    } else {
                        ((k05.c) ((iw.j) bv4.n0.c(iw.j.class))).Fa(false);
                    }
                }
                zu4.n.f447596a.a(str);
                l73.c.f296390a.c(str, "");
            }
        }
    }

    public final void i(boolean z16, int i16) {
        b4 b4VarN = n("message_fold");
        if (b4VarN != null) {
            A(z16 ? 131072 : 262144, b4VarN.f194573u, b4VarN.f194574v, i16);
        }
        LinearLayout linearLayout = this.f195045h;
        boolean z17 = false;
        if (linearLayout != null && linearLayout.getVisibility() == 0) {
            z17 = true;
        }
        if (z17) {
            A(z16 ? 131072 : 262144, this.f195046i, this.f195047m, i16);
        }
        if (q()) {
            return;
        }
        this.f195057w = i16;
    }

    public final boolean j(boolean z16) {
        Map mapO;
        boolean z17 = l("message_fold") != null;
        if (!z16 && z17) {
            return false;
        }
        r3 r3Var = this.f195041d;
        if (r3Var == null || (mapO = r3Var.o()) == null) {
            mapO = ph5.q0.f327432d;
        }
        Collection collectionValues = Collections.synchronizedMap(mapO).values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            com.tencent.mm.storage.p3 p3Var = (com.tencent.mm.storage.p3) obj;
            if (com.tencent.mm.storage.o7.f183669b.contains(Integer.valueOf(p3Var.M1)) && ((com.tencent.mm.storage.q3) nt0.n8.b().s()).L(p3Var) && !com.tencent.mm.storage.d3.Q3(p3Var.l1())) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size() + (s() ? zu4.h.f447592a.b() : 0);
        boolean zP = p(size);
        StringBuilder sb6 = new StringBuilder("checkIfShowFoldItem, ifShow:");
        sb6.append(zP);
        sb6.append(", existFoldItem:");
        sb6.append(z17);
        sb6.append(", topSize:");
        sb6.append(size);
        sb6.append(", forceShowBanner:");
        sb6.append(z16);
        sb6.append(", isCollapse:");
        sb6.append(com.tencent.mm.sdk.platformtools.r4.M("message_fold_config2").n("fold_button_status_int_sync", 65536) == 131072);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FolderHelper", sb6.toString(), null);
        return zP;
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0132  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void k(com.tencent.mm.ui.conversation.b4 r20, com.tencent.mm.storage.p3 r21, android.view.View r22, int r23, android.view.ViewGroup r24) {
        /*
            Method dump skipped, instructions count: 662
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.o5.k(com.tencent.mm.ui.conversation.b4, com.tencent.mm.storage.p3, android.view.View, int, android.view.ViewGroup):void");
    }

    public final com.tencent.mm.storage.p3 l(String str) {
        r3 r3Var = this.f195041d;
        if (r3Var != null) {
            return (com.tencent.mm.storage.p3) r3Var.n(str);
        }
        return null;
    }

    public final com.tencent.mm.storage.p3 m(String str) {
        com.tencent.mm.storage.p3 p3Var;
        r3 r3Var = this.f195041d;
        return (r3Var == null || (p3Var = (com.tencent.mm.storage.p3) r3Var.n(str)) == null) ? ((com.tencent.mm.storage.q3) nt0.n8.b().s()).p(str) : p3Var;
    }

    public final b4 n(String str) {
        ConversationListView conversationListView = this.f195043f;
        if (conversationListView != null) {
            int childCount = conversationListView.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = conversationListView.getChildAt(i16);
                View viewFindViewById = childAt != null ? childAt.findViewById(R.id.cj1) : null;
                if (viewFindViewById != null && (viewFindViewById.getTag() instanceof b4)) {
                    Object tag = viewFindViewById.getTag();
                    kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.conversation.ConversationWithCacheAdapter.ViewHolder");
                    b4 b4Var = (b4) tag;
                    if (kotlin.jvm.internal.o.b(b4Var.f194566n, str)) {
                        return b4Var;
                    }
                }
            }
        }
        return null;
    }

    public final Collection o() {
        Map mapO;
        r3 r3Var = this.f195041d;
        if (r3Var == null || (mapO = r3Var.o()) == null) {
            mapO = ph5.q0.f327432d;
        }
        Collection collectionValues = Collections.synchronizedMap(mapO).values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!com.tencent.mm.storage.d3.Q3(((com.tencent.mm.storage.p3) obj).l1())) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean p(int i16) {
        if (this.E == -1) {
            this.E = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_msg_fold_limit_num, Integer.MAX_VALUE);
        }
        return i16 <= this.E && ((float) (i16 * this.f195048n)) >= ((float) this.f195051q) * 1.0f;
    }

    public final boolean q() {
        HashMap mapO;
        Collection collectionValues;
        r3 r3Var = this.f195041d;
        Object obj = null;
        if (r3Var != null && (mapO = r3Var.o()) != null && (collectionValues = mapO.values()) != null) {
            Iterator it = collectionValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                int i16 = ((com.tencent.mm.storage.p3) next).M1;
                if (i16 == 66 || i16 == 132) {
                    obj = next;
                    break;
                }
            }
            obj = (com.tencent.mm.storage.p3) obj;
        }
        return obj != null || this.A;
    }

    public final void r() {
        HashMap mapO;
        if (((com.tencent.mm.storage.q3) nt0.n8.b().s()).p("message_fold") != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FolderHelper", "fold item exist", null);
            return;
        }
        com.tencent.mm.storage.p3 p3Var = new com.tencent.mm.storage.p3();
        p3Var.M1 = 262144;
        p3Var.e2("message_fold");
        Context context = this.f195042e;
        p3Var.t1(context != null ? context.getString(R.string.b1q) : null);
        p3Var.u1(0L);
        p3Var.H1(s53.a.b(p3Var, 2, 0L));
        if (((com.tencent.mm.storage.q3) nt0.n8.b().s()).I(p3Var) == -1) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FolderHelper", "insert fold item failed, ignore it", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.r4.M("message_fold_config2").x("fold_button_status_int_sync", 262144);
        ArrayList arrayList = new ArrayList();
        r3 r3Var = this.f195041d;
        if (r3Var != null && (mapO = r3Var.o()) != null) {
            Iterator it = mapO.entrySet().iterator();
            while (it.hasNext()) {
                com.tencent.mm.storage.p3 p3Var2 = (com.tencent.mm.storage.p3) ((Map.Entry) it.next()).getValue();
                if (p3Var2 != null) {
                    p3Var2.M1 = b(p3Var2, false, false);
                }
                int i16 = p3Var2.M1;
                if (i16 == 2 || i16 == 66) {
                    arrayList.add(p3Var2.l1());
                }
            }
        }
        zu4.h.f447592a.e(arrayList, "message_fold");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FolderHelper", "insert fold item suc", null);
    }

    public final boolean s() {
        return com.tencent.mm.sdk.platformtools.r4.M("message_fold_config2").n("fold_button_status_int_sync", 65536) == 131072;
    }

    public final boolean t() {
        int iN = com.tencent.mm.sdk.platformtools.r4.M("message_fold_config2").n("fold_button_status_int_sync", 65536);
        return iN == 262144 || iN == 65536;
    }

    public final void u() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FolderHelper", "onTabPause", null);
        if (this.D) {
            this.D = false;
            yp4.b bVar = this.f195044g;
            if (bVar != null) {
                bVar.k();
            }
            nt0.n8.b().q().e(this);
        }
    }

    public final void v(b4 b4Var) {
        long j16;
        boolean z16;
        int i16;
        float fD;
        int i17;
        i5 i5Var;
        int i18;
        String str;
        int i19;
        boolean z17;
        HashMap mapO;
        oh5.f0 f0Var;
        r3 r3Var = this.f195041d;
        int i26 = 132;
        boolean z18 = false;
        long j17 = 0;
        if (r3Var == null || (mapO = r3Var.o()) == null) {
            j16 = 0;
            z16 = false;
            i16 = 0;
        } else {
            Iterator it = mapO.entrySet().iterator();
            int i27 = 0;
            z16 = false;
            while (it.hasNext()) {
                com.tencent.mm.storage.p3 p3Var = (com.tencent.mm.storage.p3) ((Map.Entry) it.next()).getValue();
                int iB = b(p3Var, false, false);
                if (iB == 2 || iB == 66) {
                    if (n(p3Var.l1()) != null) {
                        z(p3Var, 132, null);
                        f0Var = oh5.f0.f319900a;
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        z(p3Var, 4, "message_fold");
                    }
                    i27++;
                }
                if (com.tencent.mm.storage.d3.Q3(p3Var.l1())) {
                    z(p3Var, 131072, null);
                    z16 = true;
                } else if (((com.tencent.mm.storage.q3) nt0.n8.b().s()).L(p3Var)) {
                    j17++;
                }
            }
            j16 = j17;
            i16 = i27;
        }
        String str2 = "MicroMsg.FolderHelper";
        if (!z16) {
            h(this, 8, false, 2, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FolderHelper", "performAllCollapse, fold item not exit!", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.r4.M("message_fold_config2").x("fold_button_status_int_sync", 131072);
        i(true, i16);
        this.f195056v = false;
        this.f195060z = false;
        this.A = true;
        ConversationListView conversationListView = this.f195043f;
        if (conversationListView != null) {
            int headerViewsCount = conversationListView != null ? conversationListView.getHeaderViewsCount() : 0;
            ConversationListView conversationListView2 = this.f195043f;
            int footerViewsCount = headerViewsCount + (conversationListView2 != null ? conversationListView2.getFooterViewsCount() : 0);
            r3 r3Var2 = this.f195041d;
            fD = conversationListView.d(footerViewsCount + (r3Var2 != null ? r3Var2.getCount() : 0), i16, true);
        } else {
            fD = 0.0f;
        }
        float f16 = fD;
        ConversationListView conversationListView3 = this.f195043f;
        int emptyFooterHeight = conversationListView3 != null ? conversationListView3.getEmptyFooterHeight() : 0;
        ConversationListView conversationListView4 = this.f195043f;
        int count = conversationListView4 != null ? conversationListView4.getCount() : 0;
        i5 i5Var2 = new i5(new kotlin.jvm.internal.f0(), count, this);
        boolean z19 = false;
        int i28 = 0;
        while (i28 < count) {
            ConversationListView conversationListView5 = this.f195043f;
            View childAt = conversationListView5 != null ? conversationListView5.getChildAt(i28) : null;
            View viewFindViewById = childAt != null ? childAt.findViewById(R.id.cj1) : null;
            if (viewFindViewById == null || !(viewFindViewById.getTag() instanceof b4)) {
                i17 = i28;
                i5Var = i5Var2;
                i18 = count;
                str = str2;
                i19 = i16;
                z17 = true;
                i5Var.a(null);
            } else {
                Object tag = viewFindViewById.getTag();
                kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.ui.conversation.ConversationWithCacheAdapter.ViewHolder");
                b4 b4Var2 = (b4) tag;
                r3 r3Var3 = this.f195041d;
                com.tencent.mm.storage.p3 p3Var2 = r3Var3 != null ? (com.tencent.mm.storage.p3) r3Var3.getItem(b4Var2.f194568p) : null;
                if ((p3Var2 == null || p3Var2.M1 != i26) ? z18 : true) {
                    ViewGroup.LayoutParams layoutParams = b4Var2.f194571s.getLayoutParams();
                    i19 = i16;
                    i17 = i28;
                    i5Var = i5Var2;
                    i18 = count;
                    str = str2;
                    z17 = true;
                    gw4.b.b(b4Var2.f194571s).f(250L).o(new j5(b4Var2)).j(new k5(b4Var2.f194571s.getMeasuredHeight(), layoutParams, b4Var2, emptyFooterHeight, f16, this)).n(new l5(b4Var2, layoutParams, i5Var)).k();
                } else {
                    i17 = i28;
                    i5Var = i5Var2;
                    i18 = count;
                    str = str2;
                    i19 = i16;
                    z17 = true;
                    i5Var.a(b4Var2);
                }
                z19 = z17;
            }
            i28 = i17 + 1;
            i5Var2 = i5Var;
            count = i18;
            i16 = i19;
            str2 = str;
            i26 = 132;
            z18 = false;
        }
        i5 i5Var3 = i5Var2;
        String str3 = str2;
        int i29 = i16;
        if (!z19) {
            i5Var3.f194864c.y(false);
        }
        TopSessionFoldStruct topSessionFoldStruct = new TopSessionFoldStruct();
        topSessionFoldStruct.f58392d = j16;
        topSessionFoldStruct.f58393e = 1L;
        topSessionFoldStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j(str3, "[perform collapse] topFoldCount: " + i29 + ", allTopCount: " + j16, null);
    }

    public final void w() {
        boolean z16;
        HashMap mapO;
        oh5.f0 f0Var;
        if (t()) {
            b4 b4VarN = n("message_fold");
            if (b4VarN != null) {
                v(b4VarN);
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                v(null);
                return;
            }
            return;
        }
        if (!s()) {
            h(this, 8, false, 2, null);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FolderHelper", "fold item no exist or no need collapse or expand !", null);
            return;
        }
        r3 r3Var = this.f195041d;
        long j16 = 0;
        if (r3Var == null || (mapO = r3Var.o()) == null) {
            z16 = false;
        } else {
            Iterator it = mapO.entrySet().iterator();
            z16 = false;
            while (it.hasNext()) {
                com.tencent.mm.storage.p3 p3Var = (com.tencent.mm.storage.p3) ((Map.Entry) it.next()).getValue();
                if (com.tencent.mm.storage.d3.Q3(p3Var.l1())) {
                    z(p3Var, 262144, null);
                    z16 = true;
                } else if (((com.tencent.mm.storage.q3) nt0.n8.b().s()).L(p3Var)) {
                    j16++;
                }
            }
        }
        if (!z16) {
            h(this, 8, false, 2, null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FolderHelper", "performAllExpand, fold item not exit!", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.r4.M("message_fold_config2").x("fold_button_status_int_sync", 262144);
        this.f195056v = true;
        y(true);
        int i16 = this.f195057w;
        long j17 = j16 + i16;
        i(false, i16);
        TopSessionFoldStruct topSessionFoldStruct = new TopSessionFoldStruct();
        topSessionFoldStruct.f58392d = j17;
        topSessionFoldStruct.f58393e = 2L;
        topSessionFoldStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FolderHelper", "[perform expand], allPlaceTopCount: " + j17 + ", foldedItemCounts:" + this.f195057w, null);
    }

    public final void x(boolean z16) {
        ConversationListView conversationListView = this.f195043f;
        if (conversationListView != null) {
            r3 r3Var = this.f195041d;
            SparseArray[] sparseArrayArrP = r3Var != null ? r3Var.p() : null;
            int i16 = -1;
            if (sparseArrayArrP != null) {
                for (SparseArray sparseArray : sparseArrayArrP) {
                    int size = sparseArray.size();
                    int i17 = 0;
                    while (true) {
                        if (i17 >= size) {
                            break;
                        }
                        if (kotlin.jvm.internal.o.b(sparseArray.get(i17), "message_fold")) {
                            i16 = i17;
                            break;
                        }
                        i17++;
                    }
                }
            }
            int iIntValue = Integer.valueOf(i16).intValue();
            if (iIntValue >= 0) {
                if (z16) {
                    conversationListView.smoothScrollToPositionFromTop(conversationListView.getHeaderViewsCount() + iIntValue, 0, (int) 100);
                } else {
                    conversationListView.smoothScrollToPositionFromTop(conversationListView.getHeaderViewsCount() + iIntValue, 0, 0);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0020 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0078 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void y(boolean r11) {
        /*
            r10 = this;
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            com.tencent.mm.ui.conversation.r3 r2 = r10.f195041d
            java.lang.String r3 = "message_fold"
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L84
            java.util.HashMap r2 = r2.o()
            if (r2 == 0) goto L84
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L20:
            boolean r6 = r2.hasNext()
            if (r6 == 0) goto L84
            java.lang.Object r6 = r2.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            java.lang.Object r6 = r6.getValue()
            com.tencent.mm.storage.p3 r6 = (com.tencent.mm.storage.p3) r6
            nt0.e r7 = nt0.n8.b()
            com.tencent.mm.storage.o7 r7 = r7.s()
            com.tencent.mm.storage.q3 r7 = (com.tencent.mm.storage.q3) r7
            boolean r7 = r7.L(r6)
            r8 = 0
            if (r7 == 0) goto L80
            if (r6 != 0) goto L46
            goto L4c
        L46:
            int r7 = r10.b(r6, r5, r5)
            r6.M1 = r7
        L4c:
            if (r6 == 0) goto L55
            int r7 = r6.M1
            r9 = 4
            if (r7 != r9) goto L55
            r7 = r4
            goto L56
        L55:
            r7 = r5
        L56:
            if (r7 != 0) goto L65
            if (r6 == 0) goto L62
            int r7 = r6.M1
            r9 = 132(0x84, float:1.85E-43)
            if (r7 != r9) goto L62
            r7 = r4
            goto L63
        L62:
            r7 = r5
        L63:
            if (r7 == 0) goto L6c
        L65:
            java.lang.String r7 = r6.l1()
            r0.add(r7)
        L6c:
            if (r6 == 0) goto L72
            java.lang.String r8 = r6.Z0()
        L72:
            boolean r7 = kotlin.jvm.internal.o.b(r8, r3)
            if (r7 == 0) goto L20
            java.lang.String r6 = r6.l1()
            r1.add(r6)
            goto L20
        L80:
            r10.z(r6, r5, r8)
            goto L20
        L84:
            zu4.g r1 = zu4.h.f447592a
            if (r11 != 0) goto La6
            m05.b r11 = r10.B
            if (r11 == 0) goto L8f
            r11.a()
        L8f:
            com.tencent.mm.ui.conversation.ConversationListView r11 = r10.f195043f
            if (r11 == 0) goto L96
            r11.g(r5)
        L96:
            int r11 = r0.size()
            r10.f195057w = r11
            r10.f195058x = r5
            r10.A = r5
            r10.f195060z = r4
            r1.e(r0, r3)
            goto Lc0
        La6:
            java.lang.System.currentTimeMillis()
            java.util.List r11 = r1.a()
            r0 = r11
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            r10.f195057w = r0
            r10.f195058x = r0
            java.lang.String r0 = ""
            r1.e(r11, r0)
            java.lang.System.currentTimeMillis()
        Lc0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.o5.y(boolean):void");
    }

    public final void z(com.tencent.mm.storage.p3 p3Var, int i16, String str) {
        if (p3Var != null) {
            p3Var.M1 = i16;
        }
        if (p3Var == null) {
            return;
        }
        p3Var.W1(str);
    }
}

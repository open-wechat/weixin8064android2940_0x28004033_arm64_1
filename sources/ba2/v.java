package ba2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.RoundCornerLinearLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import pp2.f5;
import qb2.h4;
import qb2.w6;
import tw4.u7;
import wq4.eg1;
import wq4.fv1;
import wq4.ns1;
import wq4.o76;
import wq4.oa4;
import zd2.d4;
import zd2.p2;

/* loaded from: classes3.dex */
public final class v extends com.tencent.mm.plugin.finder.live.widget.f implements View.OnClickListener {

    /* renamed from: h */
    public final tb2.e f13863h;

    /* renamed from: i */
    public final n92.c f13864i;

    /* renamed from: m */
    public final da2.b f13865m;

    /* renamed from: n */
    public v72.a0 f13866n;

    /* renamed from: o */
    public int f13867o;

    /* renamed from: p */
    public int f13868p;

    /* renamed from: q */
    public z52.h f13869q;

    /* renamed from: r */
    public final LinkedList f13870r;

    /* renamed from: s */
    public int f13871s;

    /* renamed from: t */
    public int f13872t;

    /* renamed from: u */
    public ns1 f13873u;

    /* renamed from: v */
    public final oh5.g f13874v;

    /* renamed from: w */
    public final oh5.g f13875w;

    /* renamed from: x */
    public final oh5.g f13876x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(tb2.e liveData, n92.c pluginAbility, Context context, da2.b callback) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(pluginAbility, "pluginAbility");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f13863h = liveData;
        this.f13864i = pluginAbility;
        this.f13865m = callback;
        this.f13867o = 1;
        this.f13870r = new LinkedList();
        this.f13874v = oh5.h.a(new t(context, this));
        this.f13875w = oh5.h.a(new r(context, this));
        this.f13876x = oh5.h.a(new p(context, this));
        this.f111735g.c(context.getResources().getDrawable(R.drawable.a0m));
    }

    public final void A() {
        this.f13868p = 1;
        v72.a0 a0Var = this.f13866n;
        if (a0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a0Var.f379611q.setVisibility(8);
        v72.a0 a0Var2 = this.f13866n;
        if (a0Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a0Var2.f379607m.setVisibility(0);
        v72.a0 a0Var3 = this.f13866n;
        if (a0Var3 != null) {
            a0Var3.f379610p.setVisibility(this.f13869q != null ? 0 : 8);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B() {
        /*
            Method dump skipped, instructions count: 302
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ba2.v.B():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void C() {
        /*
            r6 = this;
            tb2.e r0 = r6.f13863h
            java.lang.Class<zd2.p2> r1 = zd2.p2.class
            androidx.lifecycle.c1 r0 = r0.a(r1)
            zd2.p2 r0 = (zd2.p2) r0
            qb2.m r0 = r0.f443991u
            r1 = 0
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L48
            int r4 = r6.f13867o
            int r5 = r0.f334611a
            if (r5 != r4) goto L48
            int r4 = r6.f13868p
            int r5 = r0.f334612b
            if (r5 != r4) goto L48
            z52.h r4 = r6.f13869q
            if (r4 == 0) goto L24
            java.lang.String r4 = r4.field_rewardProductId
            goto L25
        L24:
            r4 = r3
        L25:
            if (r4 != 0) goto L29
            java.lang.String r4 = ""
        L29:
            java.lang.String r5 = r0.f334613c
            boolean r4 = kotlin.jvm.internal.o.b(r5, r4)
            if (r4 == 0) goto L48
            int r4 = r6.f13871s
            int r5 = r0.f334614d
            if (r5 != r4) goto L48
            int r4 = r6.E()
            int r5 = r0.f334615e
            if (r5 != r4) goto L48
            int r0 = r0.f334617g
            int r4 = r6.f13872t
            if (r0 == r4) goto L46
            goto L48
        L46:
            r0 = r1
            goto L49
        L48:
            r0 = r2
        L49:
            android.view.View r4 = r6.f111734f
            if (r0 != 0) goto L6c
            boolean r0 = r4 instanceof android.widget.TextView
            if (r0 == 0) goto L54
            r3 = r4
            android.widget.TextView r3 = (android.widget.TextView) r3
        L54:
            if (r3 == 0) goto L8a
            r3.setEnabled(r1)
            android.content.Context r0 = r3.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131099680(0x7f060020, float:1.781172E38)
            int r0 = r0.getColor(r1)
            r3.setTextColor(r0)
            goto L8a
        L6c:
            boolean r0 = r4 instanceof android.widget.TextView
            if (r0 == 0) goto L73
            r3 = r4
            android.widget.TextView r3 = (android.widget.TextView) r3
        L73:
            if (r3 == 0) goto L8a
            r3.setEnabled(r2)
            android.content.Context r0 = r3.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r1 = 2131102589(0x7f060b7d, float:1.781762E38)
            int r0 = r0.getColor(r1)
            r3.setTextColor(r0)
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ba2.v.C():void");
    }

    public final LinkedList D() {
        ArrayList arrayList;
        ArrayList arrayList2;
        Object next;
        LinkedList linkedList = new LinkedList();
        fv1 fv1Var = new fv1();
        LinkedList list = fv1Var.getList(0);
        o76 o76Var = new o76();
        xd2.p pVarM3 = ((d4) this.f13863h.a(d4.class)).M3();
        if (pVarM3 != null) {
            o76Var.set(1, pVarM3.f422719a);
            o76Var.set(0, pVarM3.f422721c);
            o76Var.set(2, 1);
        }
        list.add(o76Var);
        List list2 = ((d4) this.f13863h.a(d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list2, "<get-audienceLinkMicUserList>(...)");
        synchronized (list2) {
            arrayList = new ArrayList();
            for (Object obj : list2) {
                if (!kotlin.jvm.internal.o.b(((xd2.p) obj).f422738t, Boolean.TRUE)) {
                    arrayList.add(obj);
                }
            }
        }
        int i16 = 2;
        while (true) {
            Object obj2 = null;
            if (i16 >= 6) {
                break;
            }
            synchronized (arrayList) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next2 = it.next();
                    if (((xd2.p) next2).f422741w == i16) {
                        obj2 = next2;
                        break;
                    }
                }
            }
            xd2.p pVar = (xd2.p) obj2;
            if (pVar != null) {
                LinkedList list3 = fv1Var.getList(0);
                o76 o76Var2 = new o76();
                o76Var2.set(1, pVar.f422719a);
                o76Var2.set(0, pVar.f422721c);
                o76Var2.set(2, Integer.valueOf(pVar.f422741w));
                list3.add(o76Var2);
            } else {
                LinkedList list4 = fv1Var.getList(0);
                o76 o76Var3 = new o76();
                o76Var3.set(2, Integer.valueOf(i16));
                list4.add(o76Var3);
            }
            i16++;
        }
        linkedList.add(fv1Var);
        fv1 fv1Var2 = new fv1();
        LinkedList list5 = fv1Var2.getList(0);
        o76 o76Var4 = new o76();
        xd2.p pVarV3 = ((d4) this.f13863h.a(d4.class)).V3();
        if (pVarV3 != null) {
            o76Var4.set(1, pVarV3.f422719a);
            o76Var4.set(0, pVarV3.f422721c);
            o76Var4.set(2, 1);
        }
        list5.add(o76Var4);
        List list6 = ((d4) this.f13863h.a(d4.class)).f443714w;
        kotlin.jvm.internal.o.f(list6, "<get-audienceLinkMicUserList>(...)");
        synchronized (list6) {
            arrayList2 = new ArrayList();
            for (Object obj3 : list6) {
                if (kotlin.jvm.internal.o.b(((xd2.p) obj3).f422738t, Boolean.TRUE)) {
                    arrayList2.add(obj3);
                }
            }
        }
        int i17 = 2;
        while (i17 < 6) {
            synchronized (arrayList2) {
                Iterator it5 = arrayList2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it5.next();
                    if (((xd2.p) next).f422741w == i17) {
                        break;
                    }
                }
            }
            xd2.p pVar2 = (xd2.p) next;
            if (pVar2 != null) {
                LinkedList list7 = fv1Var2.getList(0);
                o76 o76Var5 = new o76();
                o76Var5.set(1, pVar2.f422719a);
                o76Var5.set(0, pVar2.f422721c);
                o76Var5.set(2, Integer.valueOf(pVar2.f422741w));
                list7.add(o76Var5);
            } else {
                LinkedList list8 = fv1Var2.getList(0);
                o76 o76Var6 = new o76();
                o76Var6.set(2, Integer.valueOf(i17));
                list8.add(o76Var6);
            }
            i17++;
        }
        linkedList.add(fv1Var2);
        return linkedList;
    }

    public final int E() {
        if (this.f13867o != 2) {
            return 0;
        }
        v72.a0 a0Var = this.f13866n;
        if (a0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        if (a0Var.f379606l.getVisibility() != 0) {
            return 0;
        }
        v72.a0 a0Var2 = this.f13866n;
        if (a0Var2 != null) {
            return a0Var2.f379596b.getVisibility() == 0 ? 3 : 0;
        }
        kotlin.jvm.internal.o.o("uiBinding");
        throw null;
    }

    public final void F(z52.h hVar) {
        this.f13869q = hVar;
        m2.j("FinderLiveAFinderLiveAnchorNewPkWayPanelWidgetnchorNewPkWa", "notifyGiftSelect giftId: " + hVar.field_rewardProductId + " selectGiftInfo: " + this.f13869q, null);
        z52.h hVar2 = this.f13869q;
        if (hVar2 != null) {
            gj0.c cVarA = new oe2.m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(hVar2.field_thumbnailFileUrl, f40.f119622f));
            v72.a0 a0Var = this.f13866n;
            if (a0Var == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            ImageView selectGiftIcon = a0Var.f379609o;
            kotlin.jvm.internal.o.f(selectGiftIcon, "selectGiftIcon");
            cVarA.c(selectGiftIcon);
        }
    }

    public final void G(ns1 ns1Var, boolean z16) {
        oh5.f0 f0Var;
        int integer;
        eg1 eg1Var;
        eg1 eg1Var2;
        LinkedList list;
        u();
        this.f13873u = ns1Var;
        oa4 oa4Var = ns1Var != null ? (oa4) ns1Var.getCustom(11) : null;
        v72.a0 a0Var = this.f13866n;
        if (a0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        String string = oa4Var != null ? oa4Var.getString(3) : null;
        boolean z17 = string == null || string.length() == 0;
        Context context = this.f111732d;
        a0Var.f379616v.setText(!z17 ? oa4Var != null ? oa4Var.getString(3) : null : context.getResources().getString(R.string.dw2));
        v72.a0 a0Var2 = this.f13866n;
        if (a0Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        String string2 = oa4Var != null ? oa4Var.getString(4) : null;
        a0Var2.f379618x.setText(!(string2 == null || string2.length() == 0) ? oa4Var != null ? oa4Var.getString(4) : null : context.getResources().getString(R.string.dw5));
        v72.a0 a0Var3 = this.f13866n;
        if (a0Var3 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        String string3 = oa4Var != null ? oa4Var.getString(9) : null;
        a0Var3.f379597c.setText(!(string3 == null || string3.length() == 0) ? oa4Var != null ? oa4Var.getString(9) : null : context.getResources().getString(R.string.m8s));
        v72.a0 a0Var4 = this.f13866n;
        if (a0Var4 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        String string4 = oa4Var != null ? oa4Var.getString(5) : null;
        a0Var4.f379601g.setText(!(string4 == null || string4.length() == 0) ? oa4Var != null ? oa4Var.getString(5) : null : context.getResources().getString(R.string.ljh));
        v72.a0 a0Var5 = this.f13866n;
        if (a0Var5 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        String string5 = oa4Var != null ? oa4Var.getString(6) : null;
        a0Var5.f379599e.setText(!(string5 == null || string5.length() == 0) ? oa4Var != null ? oa4Var.getString(6) : null : context.getResources().getString(R.string.ljf));
        if (ns1Var != null && (eg1Var2 = (eg1) ns1Var.getCustom(15)) != null && (list = eg1Var2.getList(0)) != null) {
            LinkedList linkedList = this.f13870r;
            linkedList.clear();
            linkedList.addAll(list);
        }
        tb2.e eVar = this.f13863h;
        if (z16) {
            h4 h4Var = ((d4) eVar.a(d4.class)).Y;
            if (h4Var != null) {
                this.f13872t = h4Var.f334448o;
                int i16 = h4Var.f334440g;
                if (i16 == 1) {
                    x();
                } else if (i16 == 2) {
                    if (h4Var.f334446m == 3) {
                        w();
                    } else {
                        y();
                    }
                }
                int i17 = h4Var.f334441h;
                if (i17 == 0) {
                    z();
                } else if (i17 == 1) {
                    z52.h hVarE = w6.f335063a.e(h4Var.f334442i);
                    if (hVarE != null) {
                        F(hVarE);
                    }
                    A();
                }
                this.f13871s = h4Var.f334447n;
                v72.a0 a0Var6 = this.f13866n;
                if (a0Var6 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                a0Var6.f379603i.setText(context.getResources().getString(R.string.lzf, Integer.valueOf(this.f13871s / 60)));
                f0Var = oh5.f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                this.f13872t = 0;
                x();
                z();
                Integer numValueOf = Integer.valueOf(((p2) eVar.a(p2.class)).f443990t);
                if (!(numValueOf.intValue() > 0)) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    integer = numValueOf.intValue();
                } else {
                    ns1 ns1Var2 = this.f13873u;
                    integer = (ns1Var2 == null || (eg1Var = (eg1) ns1Var2.getCustom(15)) == null) ? 0 : eg1Var.getInteger(1);
                }
                Integer numValueOf2 = Integer.valueOf(integer);
                if (!(numValueOf2.intValue() > 0)) {
                    numValueOf2 = null;
                }
                this.f13871s = numValueOf2 != null ? numValueOf2.intValue() : 300;
                v72.a0 a0Var7 = this.f13866n;
                if (a0Var7 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                a0Var7.f379603i.setText(context.getResources().getString(R.string.lzf, Integer.valueOf(this.f13871s / 60)));
            }
        }
        v72.a0 a0Var8 = this.f13866n;
        if (a0Var8 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a0Var8.f379603i.setText(context.getResources().getString(R.string.lzf, Integer.valueOf(this.f13871s / 60)));
        H();
        C();
        int iA4 = ((d4) eVar.a(d4.class)).a4();
        int iC4 = ((d4) eVar.a(d4.class)).c4();
        if (((zd2.v0) eVar.a(zd2.v0.class)).H) {
            if (iA4 <= 1 && iC4 == 0) {
                v72.a0 a0Var9 = this.f13866n;
                if (a0Var9 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                a0Var9.f379615u.setVisibility(0);
                v72.a0 a0Var10 = this.f13866n;
                if (a0Var10 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                a0Var10.f379596b.setVisibility(0);
                v72.a0 a0Var11 = this.f13866n;
                if (a0Var11 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                a0Var11.f379617w.setVisibility(8);
            } else if (iA4 > 1 || iC4 <= 0) {
                v72.a0 a0Var12 = this.f13866n;
                if (a0Var12 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                a0Var12.f379596b.setVisibility(8);
                v72.a0 a0Var13 = this.f13866n;
                if (a0Var13 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                a0Var13.f379615u.setVisibility(0);
                v72.a0 a0Var14 = this.f13866n;
                if (a0Var14 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                a0Var14.f379617w.setVisibility(0);
            } else {
                v72.a0 a0Var15 = this.f13866n;
                if (a0Var15 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                a0Var15.f379596b.setVisibility(0);
                v72.a0 a0Var16 = this.f13866n;
                if (a0Var16 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                a0Var16.f379615u.setVisibility(8);
                v72.a0 a0Var17 = this.f13866n;
                if (a0Var17 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                a0Var17.f379617w.setVisibility(8);
                w();
            }
        } else if (iA4 <= 1) {
            v72.a0 a0Var18 = this.f13866n;
            if (a0Var18 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            a0Var18.f379615u.setVisibility(0);
            v72.a0 a0Var19 = this.f13866n;
            if (a0Var19 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            a0Var19.f379596b.setVisibility(8);
            v72.a0 a0Var20 = this.f13866n;
            if (a0Var20 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            a0Var20.f379617w.setVisibility(8);
            x();
        } else {
            v72.a0 a0Var21 = this.f13866n;
            if (a0Var21 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            a0Var21.f379596b.setVisibility(8);
            v72.a0 a0Var22 = this.f13866n;
            if (a0Var22 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            a0Var22.f379615u.setVisibility(0);
            v72.a0 a0Var23 = this.f13866n;
            if (a0Var23 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            a0Var23.f379617w.setVisibility(0);
        }
        h4 h4Var2 = ((d4) eVar.a(d4.class)).Y;
        if (h4Var2 != null && h4Var2.f334446m == 3) {
            v72.a0 a0Var24 = this.f13866n;
            if (a0Var24 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            a0Var24.f379615u.setVisibility(8);
            v72.a0 a0Var25 = this.f13866n;
            if (a0Var25 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            a0Var25.f379617w.setVisibility(8);
            v72.a0 a0Var26 = this.f13866n;
            if (a0Var26 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            a0Var26.f379596b.setVisibility(0);
        }
        B();
    }

    public final void H() throws Resources.NotFoundException {
        int i16 = this.f13872t;
        Context context = this.f111732d;
        if (i16 == 1) {
            v72.a0 a0Var = this.f13866n;
            if (a0Var == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            a0Var.f379605k.setText(context.getResources().getString(R.string.exv));
            return;
        }
        v72.a0 a0Var2 = this.f13866n;
        if (a0Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a0Var2.f379605k.setText(context.getResources().getString(R.string.eru));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View b() {
        return f();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View c() {
        TextView textViewE = e();
        textViewE.setEnabled(true);
        textViewE.setTextColor(textViewE.getContext().getColor(R.color.aaz));
        textViewE.setText(textViewE.getContext().getResources().getString(R.string.d6t));
        return textViewE;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.do1;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public String l() throws Resources.NotFoundException {
        String string = this.f111732d.getResources().getString(R.string.dvn);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        int i16 = R.id.r5u;
        ConstraintLayout constraintLayout = (ConstraintLayout) q5.b.a(rootView, R.id.r5u);
        if (constraintLayout != null) {
            i16 = R.id.r5v;
            TextView textView = (TextView) q5.b.a(rootView, R.id.r5v);
            if (textView != null) {
                i16 = R.id.r5w;
                TextView textView2 = (TextView) q5.b.a(rootView, R.id.r5w);
                if (textView2 != null) {
                    i16 = R.id.lly;
                    WeImageView weImageView = (WeImageView) q5.b.a(rootView, R.id.lly);
                    if (weImageView != null) {
                        i16 = R.id.q6g;
                        ConstraintLayout constraintLayout2 = (ConstraintLayout) q5.b.a(rootView, R.id.q6g);
                        if (constraintLayout2 != null) {
                            i16 = R.id.q6h;
                            TextView textView3 = (TextView) q5.b.a(rootView, R.id.q6h);
                            if (textView3 != null) {
                                i16 = R.id.q6i;
                                TextView textView4 = (TextView) q5.b.a(rootView, R.id.q6i);
                                if (textView4 != null) {
                                    i16 = R.id.q72;
                                    WeImageView weImageView2 = (WeImageView) q5.b.a(rootView, R.id.q72);
                                    if (weImageView2 != null) {
                                        i16 = R.id.q7e;
                                        ConstraintLayout constraintLayout3 = (ConstraintLayout) q5.b.a(rootView, R.id.q7e);
                                        if (constraintLayout3 != null) {
                                            i16 = R.id.q7f;
                                            TextView textView5 = (TextView) q5.b.a(rootView, R.id.q7f);
                                            if (textView5 != null) {
                                                i16 = R.id.q7g;
                                                TextView textView6 = (TextView) q5.b.a(rootView, R.id.q7g);
                                                if (textView6 != null) {
                                                    i16 = R.id.rri;
                                                    WeImageView weImageView3 = (WeImageView) q5.b.a(rootView, R.id.rri);
                                                    if (weImageView3 != null) {
                                                        i16 = R.id.qv8;
                                                        ConstraintLayout constraintLayout4 = (ConstraintLayout) q5.b.a(rootView, R.id.qv8);
                                                        if (constraintLayout4 != null) {
                                                            i16 = R.id.qv9;
                                                            TextView textView7 = (TextView) q5.b.a(rootView, R.id.qv9);
                                                            if (textView7 != null) {
                                                                i16 = R.id.qv_;
                                                                TextView textView8 = (TextView) q5.b.a(rootView, R.id.qv_);
                                                                if (textView8 != null) {
                                                                    i16 = R.id.s8w;
                                                                    ConstraintLayout constraintLayout5 = (ConstraintLayout) q5.b.a(rootView, R.id.s8w);
                                                                    if (constraintLayout5 != null) {
                                                                        i16 = R.id.s_a;
                                                                        TextView textView9 = (TextView) q5.b.a(rootView, R.id.s_a);
                                                                        if (textView9 != null) {
                                                                            i16 = R.id.s_b;
                                                                            TextView textView10 = (TextView) q5.b.a(rootView, R.id.s_b);
                                                                            if (textView10 != null) {
                                                                                i16 = R.id.q9q;
                                                                                RoundCornerLinearLayout roundCornerLinearLayout = (RoundCornerLinearLayout) q5.b.a(rootView, R.id.q9q);
                                                                                if (roundCornerLinearLayout != null) {
                                                                                    i16 = R.id.q9r;
                                                                                    TextView textView11 = (TextView) q5.b.a(rootView, R.id.q9r);
                                                                                    if (textView11 != null) {
                                                                                        i16 = R.id.r8n;
                                                                                        WeImageView weImageView4 = (WeImageView) q5.b.a(rootView, R.id.r8n);
                                                                                        if (weImageView4 != null) {
                                                                                            i16 = R.id.q_r;
                                                                                            WeImageView weImageView5 = (WeImageView) q5.b.a(rootView, R.id.q_r);
                                                                                            if (weImageView5 != null) {
                                                                                                i16 = R.id.q_s;
                                                                                                View viewA = q5.b.a(rootView, R.id.q_s);
                                                                                                if (viewA != null) {
                                                                                                    i16 = R.id.q_t;
                                                                                                    ImageView imageView = (ImageView) q5.b.a(rootView, R.id.q_t);
                                                                                                    if (imageView != null) {
                                                                                                        i16 = R.id.q_u;
                                                                                                        ConstraintLayout constraintLayout6 = (ConstraintLayout) q5.b.a(rootView, R.id.q_u);
                                                                                                        if (constraintLayout6 != null) {
                                                                                                            i16 = R.id.q_v;
                                                                                                            TextView textView12 = (TextView) q5.b.a(rootView, R.id.q_v);
                                                                                                            if (textView12 != null) {
                                                                                                                i16 = R.id.q_w;
                                                                                                                WeImageView weImageView6 = (WeImageView) q5.b.a(rootView, R.id.q_w);
                                                                                                                if (weImageView6 != null) {
                                                                                                                    i16 = R.id.sag;
                                                                                                                    View viewA2 = q5.b.a(rootView, R.id.sag);
                                                                                                                    if (viewA2 != null) {
                                                                                                                        i16 = R.id.q_y;
                                                                                                                        WeImageView weImageView7 = (WeImageView) q5.b.a(rootView, R.id.q_y);
                                                                                                                        if (weImageView7 != null) {
                                                                                                                            i16 = R.id.q_z;
                                                                                                                            WeImageView weImageView8 = (WeImageView) q5.b.a(rootView, R.id.q_z);
                                                                                                                            if (weImageView8 != null) {
                                                                                                                                i16 = R.id.mz6;
                                                                                                                                ConstraintLayout constraintLayout7 = (ConstraintLayout) q5.b.a(rootView, R.id.mz6);
                                                                                                                                if (constraintLayout7 != null) {
                                                                                                                                    i16 = R.id.mz7;
                                                                                                                                    TextView textView13 = (TextView) q5.b.a(rootView, R.id.mz7);
                                                                                                                                    if (textView13 != null) {
                                                                                                                                        i16 = R.id.mz8;
                                                                                                                                        TextView textView14 = (TextView) q5.b.a(rootView, R.id.mz8);
                                                                                                                                        if (textView14 != null) {
                                                                                                                                            i16 = R.id.nz5;
                                                                                                                                            ConstraintLayout constraintLayout8 = (ConstraintLayout) q5.b.a(rootView, R.id.nz5);
                                                                                                                                            if (constraintLayout8 != null) {
                                                                                                                                                i16 = R.id.nz6;
                                                                                                                                                TextView textView15 = (TextView) q5.b.a(rootView, R.id.nz6);
                                                                                                                                                if (textView15 != null) {
                                                                                                                                                    i16 = R.id.nz7;
                                                                                                                                                    TextView textView16 = (TextView) q5.b.a(rootView, R.id.nz7);
                                                                                                                                                    if (textView16 != null) {
                                                                                                                                                        i16 = R.id.qcb;
                                                                                                                                                        RoundCornerLinearLayout roundCornerLinearLayout2 = (RoundCornerLinearLayout) q5.b.a(rootView, R.id.qcb);
                                                                                                                                                        if (roundCornerLinearLayout2 != null) {
                                                                                                                                                            i16 = R.id.qcc;
                                                                                                                                                            TextView textView17 = (TextView) q5.b.a(rootView, R.id.qcc);
                                                                                                                                                            if (textView17 != null) {
                                                                                                                                                                this.f13866n = new v72.a0((NestedScrollView) rootView, constraintLayout, textView, textView2, weImageView, constraintLayout2, textView3, textView4, weImageView2, constraintLayout3, textView5, textView6, weImageView3, constraintLayout4, textView7, textView8, constraintLayout5, textView9, textView10, roundCornerLinearLayout, textView11, weImageView4, weImageView5, viewA, imageView, constraintLayout6, textView12, weImageView6, viewA2, weImageView7, weImageView8, constraintLayout7, textView13, textView14, constraintLayout8, textView15, textView16, roundCornerLinearLayout2, textView17);
                                                                                                                                                                constraintLayout7.setOnClickListener(this);
                                                                                                                                                                v72.a0 a0Var = this.f13866n;
                                                                                                                                                                if (a0Var == null) {
                                                                                                                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                a0Var.f379617w.setOnClickListener(this);
                                                                                                                                                                v72.a0 a0Var2 = this.f13866n;
                                                                                                                                                                if (a0Var2 == null) {
                                                                                                                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                a0Var2.f379596b.setOnClickListener(this);
                                                                                                                                                                v72.a0 a0Var3 = this.f13866n;
                                                                                                                                                                if (a0Var3 == null) {
                                                                                                                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                a0Var3.f379598d.setOnClickListener(this);
                                                                                                                                                                v72.a0 a0Var4 = this.f13866n;
                                                                                                                                                                if (a0Var4 == null) {
                                                                                                                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                a0Var4.f379600f.setOnClickListener(this);
                                                                                                                                                                v72.a0 a0Var5 = this.f13866n;
                                                                                                                                                                if (a0Var5 == null) {
                                                                                                                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                a0Var5.f379610p.setOnClickListener(this);
                                                                                                                                                                v72.a0 a0Var6 = this.f13866n;
                                                                                                                                                                if (a0Var6 == null) {
                                                                                                                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                a0Var6.f379602h.setOnClickListener(this);
                                                                                                                                                                v72.a0 a0Var7 = this.f13866n;
                                                                                                                                                                if (a0Var7 == null) {
                                                                                                                                                                    kotlin.jvm.internal.o.o("uiBinding");
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                a0Var7.f379604j.setOnClickListener(this);
                                                                                                                                                                x();
                                                                                                                                                                z();
                                                                                                                                                                return;
                                                                                                                                                            }
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(rootView.getResources().getResourceName(i16)));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveAnchorPkSettingPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        v72.a0 a0Var = this.f13866n;
        if (a0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        int id6 = a0Var.f379615u.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            x();
            B();
        } else {
            v72.a0 a0Var2 = this.f13866n;
            if (a0Var2 == null) {
                kotlin.jvm.internal.o.o("uiBinding");
                throw null;
            }
            int id7 = a0Var2.f379617w.getId();
            boolean z16 = false;
            if (numValueOf != null && numValueOf.intValue() == id7) {
                if (((d4) this.f13865m.a().P0(d4.class)).f443706s.size() <= 1) {
                    Context context = this.f111732d;
                    u7.makeText(context, context.getResources().getString(R.string.ljb), 0).show();
                } else {
                    z16 = true;
                }
                if (z16) {
                    y();
                } else {
                    x();
                }
            } else {
                v72.a0 a0Var3 = this.f13866n;
                if (a0Var3 == null) {
                    kotlin.jvm.internal.o.o("uiBinding");
                    throw null;
                }
                int id8 = a0Var3.f379596b.getId();
                if (numValueOf != null && numValueOf.intValue() == id8) {
                    w();
                    B();
                } else {
                    v72.a0 a0Var4 = this.f13866n;
                    if (a0Var4 == null) {
                        kotlin.jvm.internal.o.o("uiBinding");
                        throw null;
                    }
                    int id9 = a0Var4.f379600f.getId();
                    if (numValueOf != null && numValueOf.intValue() == id9) {
                        z();
                    } else {
                        v72.a0 a0Var5 = this.f13866n;
                        if (a0Var5 == null) {
                            kotlin.jvm.internal.o.o("uiBinding");
                            throw null;
                        }
                        int id10 = a0Var5.f379598d.getId();
                        oh5.g gVar = this.f13875w;
                        if (numValueOf == null || numValueOf.intValue() != id10) {
                            v72.a0 a0Var6 = this.f13866n;
                            if (a0Var6 == null) {
                                kotlin.jvm.internal.o.o("uiBinding");
                                throw null;
                            }
                            int id11 = a0Var6.f379610p.getId();
                            if (numValueOf != null && numValueOf.intValue() == id11) {
                                a();
                                w0 w0Var = (w0) ((oh5.n) gVar).getValue();
                                ld2.u.n(w0Var.f13881h.a(), kotlinx.coroutines.p1.f293216c, null, new v0(w0Var, 0, null), 2, null);
                                w0Var.u();
                            } else {
                                v72.a0 a0Var7 = this.f13866n;
                                if (a0Var7 == null) {
                                    kotlin.jvm.internal.o.o("uiBinding");
                                    throw null;
                                }
                                int id12 = a0Var7.f379602h.getId();
                                if (numValueOf != null && numValueOf.intValue() == id12) {
                                    ((m0) ((oh5.n) this.f13876x).getValue()).w(this.f13870r, this.f13871s);
                                    a();
                                } else {
                                    v72.a0 a0Var8 = this.f13866n;
                                    if (a0Var8 == null) {
                                        kotlin.jvm.internal.o.o("uiBinding");
                                        throw null;
                                    }
                                    int id13 = a0Var8.f379604j.getId();
                                    if (numValueOf != null && numValueOf.intValue() == id13) {
                                        a();
                                        ((y92.x) ((oh5.n) this.f13874v).getValue()).S(this.f13872t);
                                    }
                                }
                            }
                        } else if (this.f13869q == null) {
                            a();
                            w0 w0Var2 = (w0) ((oh5.n) gVar).getValue();
                            ld2.u.n(w0Var2.f13881h.a(), kotlinx.coroutines.p1.f293216c, null, new v0(w0Var2, 0, null), 2, null);
                            w0Var2.u();
                        } else {
                            A();
                        }
                    }
                }
            }
        }
        C();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/FinderLiveAnchorPkSettingPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void s() {
        a();
        this.f13865m.onCancel();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void t() {
        LinkedList linkedList;
        h4 h4Var = ((d4) this.f13863h.a(d4.class)).Y;
        if (h4Var != null && h4Var.h()) {
            Context context = this.f111732d;
            u7.makeText(context, context.getResources().getString(R.string.m8t), 0).show();
            a();
            return;
        }
        if (((d4) this.f13863h.a(d4.class)).V3() == null) {
            Context context2 = this.f111732d;
            u7.makeText(context2, context2.getResources().getString(R.string.m8u), 0).show();
            a();
            return;
        }
        int i16 = this.f13867o;
        if (i16 != 1) {
            linkedList = (i16 == 2 && E() == 3) ? D() : new LinkedList();
        } else {
            linkedList = new LinkedList();
            fv1 fv1Var = new fv1();
            LinkedList list = fv1Var.getList(0);
            o76 o76Var = new o76();
            xd2.p pVarM3 = ((d4) this.f13863h.a(d4.class)).M3();
            if (pVarM3 != null) {
                o76Var.set(1, pVarM3.f422719a);
                o76Var.set(0, pVarM3.f422721c);
                o76Var.set(2, Integer.valueOf(pVarM3.f422741w));
            }
            list.add(o76Var);
            linkedList.add(fv1Var);
            List<xd2.p> list2 = ((d4) this.f13863h.a(d4.class)).f443706s;
            kotlin.jvm.internal.o.f(list2, "<get-anchorPkMicUserList>(...)");
            synchronized (list2) {
                for (xd2.p pVar : list2) {
                    fv1 fv1Var2 = new fv1();
                    LinkedList list3 = fv1Var2.getList(0);
                    o76 o76Var2 = new o76();
                    o76Var2.set(1, pVar.f422719a);
                    o76Var2.set(0, pVar.f422721c);
                    o76Var2.set(2, Integer.valueOf(pVar.f422741w));
                    list3.add(o76Var2);
                    linkedList.add(fv1Var2);
                }
            }
        }
        LinkedList linkedList2 = linkedList;
        if (E() != 0 && this.f13867o != 1) {
            this.f13872t = 0;
        }
        da2.b bVar = this.f13865m;
        int i17 = this.f13867o;
        int i18 = this.f13868p;
        int iE = E();
        int i19 = this.f13871s;
        z52.h hVar = this.f13869q;
        String str = hVar != null ? hVar.field_rewardProductId : null;
        if (str == null) {
            str = "";
        }
        bVar.c(new qb2.m(i17, i18, str, i19, iE, linkedList2, this.f13872t), new u(this));
    }

    public final void w() {
        this.f13867o = 2;
        v72.a0 a0Var = this.f13866n;
        if (a0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a0Var.f379606l.setVisibility(0);
        v72.a0 a0Var2 = this.f13866n;
        if (a0Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a0Var2.f379614t.setVisibility(8);
        v72.a0 a0Var3 = this.f13866n;
        if (a0Var3 != null) {
            a0Var3.f379613s.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    public final void x() {
        this.f13867o = 1;
        v72.a0 a0Var = this.f13866n;
        if (a0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a0Var.f379613s.setVisibility(0);
        v72.a0 a0Var2 = this.f13866n;
        if (a0Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a0Var2.f379614t.setVisibility(8);
        v72.a0 a0Var3 = this.f13866n;
        if (a0Var3 != null) {
            a0Var3.f379606l.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    public final void y() {
        this.f13867o = 2;
        v72.a0 a0Var = this.f13866n;
        if (a0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a0Var.f379613s.setVisibility(8);
        v72.a0 a0Var2 = this.f13866n;
        if (a0Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a0Var2.f379606l.setVisibility(8);
        v72.a0 a0Var3 = this.f13866n;
        if (a0Var3 != null) {
            a0Var3.f379614t.setVisibility(0);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }

    public final void z() {
        this.f13868p = 0;
        v72.a0 a0Var = this.f13866n;
        if (a0Var == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a0Var.f379611q.setVisibility(0);
        v72.a0 a0Var2 = this.f13866n;
        if (a0Var2 == null) {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
        a0Var2.f379607m.setVisibility(8);
        v72.a0 a0Var3 = this.f13866n;
        if (a0Var3 != null) {
            a0Var3.f379610p.setVisibility(8);
        } else {
            kotlin.jvm.internal.o.o("uiBinding");
            throw null;
        }
    }
}

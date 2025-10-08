package ne2;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.y;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.mk0;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import md2.k4;
import qb2.nc;
import wk5.n0;
import wq4.gz3;
import wq4.jo1;
import zd2.v0;

/* loaded from: classes.dex */
public final class p extends a {

    /* renamed from: n */
    public final le2.b f310774n;

    /* renamed from: o */
    public final le2.c f310775o;

    /* renamed from: p */
    public final k0 f310776p;

    /* renamed from: q */
    public final oh5.g f310777q;

    /* renamed from: r */
    public final LinkedHashMap f310778r;

    /* renamed from: s */
    public final LinkedHashMap f310779s;

    /* renamed from: t */
    public final di5.l f310780t;

    /* renamed from: u */
    public ConstraintLayout f310781u;

    /* renamed from: v */
    public TextView f310782v;

    /* renamed from: w */
    public TextView f310783w;

    /* renamed from: x */
    public MMSwitchBtn f310784x;

    /* JADX WARN: Illegal instructions before constructor call */
    public p(Context context, y owner, le2.b serviceLive, le2.c viewEvent, k0 basePluginLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(owner, "owner");
        kotlin.jvm.internal.o.g(serviceLive, "serviceLive");
        kotlin.jvm.internal.o.g(viewEvent, "viewEvent");
        kotlin.jvm.internal.o.g(basePluginLayout, "basePluginLayout");
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        super(context, owner, eVar != null ? ((v0) eVar.a(v0.class)).E4() : false);
        this.f310774n = serviceLive;
        this.f310775o = viewEvent;
        this.f310776p = basePluginLayout;
        this.f310777q = oh5.h.a(new n(context, owner, this));
        this.f310778r = new LinkedHashMap();
        this.f310779s = new LinkedHashMap();
        this.f310780t = new j(this);
        y(null);
        ConstraintLayout constraintLayout = this.f310781u;
        if (constraintLayout != null) {
            x(constraintLayout);
        } else {
            kotlin.jvm.internal.o.o("giftPanelLayout");
            throw null;
        }
    }

    public final long A() {
        Iterator it = this.f310778r.entrySet().iterator();
        long j16 = 0;
        while (it.hasNext()) {
            me2.a aVar = (me2.a) ((Map.Entry) it.next()).getValue();
            if (aVar != null) {
                j16 += ((int) aVar.f304441a.getFloat(9)) * aVar.f304442b;
            }
        }
        return j16;
    }

    public final void B() {
        ConstraintLayout constraintLayout = this.f310781u;
        if (constraintLayout == null) {
            kotlin.jvm.internal.o.o("giftPanelLayout");
            throw null;
        }
        constraintLayout.removeAllViews();
        this.f310778r.clear();
        this.f310779s.clear();
        y(null);
        TextView textView = this.f310782v;
        if (textView == null) {
            kotlin.jvm.internal.o.o("sumValueText");
            throw null;
        }
        textView.setText(String.valueOf(A()));
        D();
    }

    public final void C(LinkedList linkedList) {
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                gz3 gz3Var = (gz3) it.next();
                jo1 jo1Var = (jo1) gz3Var.getCustom(0);
                if (jo1Var != null) {
                    y(new me2.a(jo1Var, gz3Var.getLong(1), gz3Var.getLong(2)));
                    D();
                }
            }
        }
        z();
    }

    public final void D() {
        i iVar = (i) this.f310779s.get("NULL_ITEM");
        if (iVar != null) {
            ConstraintLayout constraintLayout = this.f310781u;
            if (constraintLayout == null) {
                kotlin.jvm.internal.o.o("giftPanelLayout");
                throw null;
            }
            View rootView = iVar.f310754e;
            kotlin.jvm.internal.o.f(rootView, "rootView");
            constraintLayout.removeView(rootView);
            ConstraintLayout constraintLayout2 = this.f310781u;
            if (constraintLayout2 == null) {
                kotlin.jvm.internal.o.o("giftPanelLayout");
                throw null;
            }
            kotlin.jvm.internal.o.f(rootView, "rootView");
            constraintLayout2.addView(rootView);
        }
        ConstraintLayout constraintLayout3 = this.f310781u;
        if (constraintLayout3 != null) {
            x(constraintLayout3);
        } else {
            kotlin.jvm.internal.o.o("giftPanelLayout");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View b() {
        return f();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public View c() {
        return e();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.anl;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public String l() {
        String string = this.f111732d.getString(R.string.ekt);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        boolean z16;
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.frh);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f310781u = (ConstraintLayout) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.pk1);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f310782v = (TextView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.ub);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f310783w = (TextView) viewFindViewById3;
        View viewFindViewById4 = rootView.findViewById(R.id.ud);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        MMSwitchBtn mMSwitchBtn = (MMSwitchBtn) viewFindViewById4;
        this.f310784x = mMSwitchBtn;
        nc ncVar = nc.f334681a;
        tb2.e eVar = nc.E;
        if (eVar != null) {
            k4 k4Var = k4.f304092a;
            z16 = !ah0.v.y(((v0) eVar.a(v0.class)).f444195p, 4194304);
        } else {
            z16 = false;
        }
        mMSwitchBtn.setCheck(z16);
        MMSwitchBtn mMSwitchBtn2 = this.f310784x;
        if (mMSwitchBtn2 == null) {
            kotlin.jvm.internal.o.o("giftWallSwitchBtn");
            throw null;
        }
        mMSwitchBtn2.setSwitchListener(new k(this));
        Context context = this.f111732d;
        String string = context.getString(R.string.djp);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = context.getString(R.string.miw, string);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        SpannableString spannableString = new SpannableString(string2);
        int I = n0.I(string2, string, 0, false, 6, null);
        if (I >= 0 && string.length() + I <= string2.length()) {
            spannableString.setSpan(new l(this), I, string.length() + I, 33);
        }
        TextView textView = this.f310783w;
        if (textView == null) {
            kotlin.jvm.internal.o.o("ruleTextView");
            throw null;
        }
        textView.setText(spannableString);
        TextView textView2 = this.f310783w;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("ruleTextView");
            throw null;
        }
        textView2.setHighlightColor(textView2.getContext().getResources().getColor(android.R.color.transparent));
        TextView textView3 = this.f310783w;
        if (textView3 == null) {
            kotlin.jvm.internal.o.o("ruleTextView");
            throw null;
        }
        textView3.setMovementMethod(LinkMovementMethod.getInstance());
        TextView textView4 = this.f310782v;
        if (textView4 != null) {
            j42.n.b(textView4, false);
        } else {
            kotlin.jvm.internal.o.o("sumValueText");
            throw null;
        }
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        me2.a aVar = (me2.a) obj;
        m2.j("WishEditPanelWidget", "onChanged: " + aVar, null);
        y(aVar);
        D();
        z();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003b  */
    @Override // com.tencent.mm.plugin.finder.live.widget.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void t() {
        /*
            r12 = this;
            le2.c r0 = r12.f310775o
            com.tencent.mm.plugin.finder.live.plugin.mk0 r0 = (com.tencent.mm.plugin.finder.live.plugin.mk0) r0
            boolean r0 = r0.w1()
            java.util.LinkedHashMap r1 = r12.f310778r
            r2 = 0
            r3 = 1
            java.lang.String r4 = "<get-values>(...)"
            le2.b r5 = r12.f310774n
            if (r0 == 0) goto L3b
            java.util.Collection r0 = r1.values()
            kotlin.jvm.internal.o.f(r0, r4)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.List r0 = ph5.n0.T(r0)
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L3b
            r6 = r5
            com.tencent.mm.plugin.finder.live.plugin.mk0 r6 = (com.tencent.mm.plugin.finder.live.plugin.mk0) r6
            r6.getClass()
            kotlinx.coroutines.o0 r7 = kotlinx.coroutines.p1.f293216c
            r8 = 0
            com.tencent.mm.plugin.finder.live.plugin.wj0 r9 = new com.tencent.mm.plugin.finder.live.plugin.wj0
            r9.<init>(r6, r3, r2)
            r10 = 2
            r11 = 0
            ld2.u.n(r6, r7, r8, r9, r10, r11)
            goto La8
        L3b:
            java.util.LinkedList r0 = new java.util.LinkedList
            java.util.Collection r1 = r1.values()
            kotlin.jvm.internal.o.f(r1, r4)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.List r1 = ph5.n0.T(r1)
            r0.<init>(r1)
            r6 = r5
            com.tencent.mm.plugin.finder.live.plugin.mk0 r6 = (com.tencent.mm.plugin.finder.live.plugin.mk0) r6
            r6.getClass()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r4 = "createRewardWishList: "
            r1.<init>(r4)
            boolean r4 = r6.w1()
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            java.lang.String r4 = "FinderLiveWishPanelPlug"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r1, r2)
            java.lang.Class<zd2.v6> r1 = zd2.v6.class
            androidx.lifecycle.c1 r1 = r6.P0(r1)
            zd2.v6 r1 = (zd2.v6) r1
            o82.d r1 = r1.f444273f
            java.lang.Object r1 = r1.getValue()
            wq4.t02 r1 = (wq4.t02) r1
            if (r1 == 0) goto L8b
            r4 = 2
            long r4 = r1.getLong(r4)
            long r7 = r1.getLong(r3)
            int r1 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r1 < 0) goto L8a
            goto L8b
        L8a:
            r3 = 0
        L8b:
            if (r3 != 0) goto L9b
            kotlinx.coroutines.o0 r7 = kotlinx.coroutines.p1.f293216c
            r8 = 0
            com.tencent.mm.plugin.finder.live.plugin.lk0 r9 = new com.tencent.mm.plugin.finder.live.plugin.lk0
            r9.<init>(r6, r0, r2)
            r10 = 2
            r11 = 0
            ld2.u.n(r6, r7, r8, r9, r10, r11)
            goto La8
        L9b:
            kotlinx.coroutines.o0 r7 = kotlinx.coroutines.p1.f293216c
            r8 = 0
            com.tencent.mm.plugin.finder.live.plugin.tj0 r9 = new com.tencent.mm.plugin.finder.live.plugin.tj0
            r9.<init>(r6, r0, r2)
            r10 = 2
            r11 = 0
            ld2.u.n(r6, r7, r8, r9, r10, r11)
        La8:
            r12.a()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ne2.p.t():void");
    }

    public final void y(me2.a aVar) {
        View childAt;
        String string;
        jo1 jo1Var;
        String string2;
        jo1 jo1Var2;
        String string3;
        jo1 jo1Var3;
        String string4;
        jo1 jo1Var4;
        String string5;
        jo1 jo1Var5;
        ConstraintLayout constraintLayout = this.f310781u;
        if (constraintLayout == null) {
            kotlin.jvm.internal.o.o("giftPanelLayout");
            throw null;
        }
        int childCount = constraintLayout.getChildCount();
        String str = "NULL_ITEM";
        if (childCount >= 0) {
            int i16 = 0;
            while (true) {
                ConstraintLayout constraintLayout2 = this.f310781u;
                if (constraintLayout2 == null) {
                    kotlin.jvm.internal.o.o("giftPanelLayout");
                    throw null;
                }
                View childAt2 = constraintLayout2.getChildAt(i16);
                Object tag = childAt2 != null ? childAt2.getTag() : null;
                if (aVar == null || (jo1Var5 = aVar.f304441a) == null || (string5 = jo1Var5.getString(0)) == null) {
                    string5 = "NULL_ITEM";
                }
                if (!kotlin.jvm.internal.o.b(tag, string5)) {
                    if (i16 == childCount) {
                        break;
                    } else {
                        i16++;
                    }
                } else {
                    ConstraintLayout constraintLayout3 = this.f310781u;
                    if (constraintLayout3 == null) {
                        kotlin.jvm.internal.o.o("giftPanelLayout");
                        throw null;
                    }
                    childAt = constraintLayout3.getChildAt(i16);
                }
            }
            childAt = null;
        } else {
            childAt = null;
        }
        if (childAt != null) {
            m2.j("WishEditPanelWidget", "add same view return data: " + aVar, null);
            return;
        }
        ConstraintLayout constraintLayout4 = this.f310781u;
        if (constraintLayout4 == null) {
            kotlin.jvm.internal.o.o("giftPanelLayout");
            throw null;
        }
        int childCount2 = constraintLayout4.getChildCount();
        LinkedHashMap linkedHashMap = this.f310779s;
        LinkedHashMap linkedHashMap2 = this.f310778r;
        if (childCount2 != 3) {
            m2.j("WishEditPanelWidget", "addView contesxt: " + this.f111732d, null);
            i iVar = new i(this, aVar);
            ConstraintLayout constraintLayout5 = this.f310781u;
            if (constraintLayout5 == null) {
                kotlin.jvm.internal.o.o("giftPanelLayout");
                throw null;
            }
            View rootView = iVar.f310754e;
            kotlin.jvm.internal.o.f(rootView, "rootView");
            constraintLayout5.addView(rootView);
            if (aVar == null || (jo1Var2 = aVar.f304441a) == null || (string = jo1Var2.getString(0)) == null) {
                string = "NULL_ITEM";
            }
            linkedHashMap2.put(string, aVar);
            if (aVar != null && (jo1Var = aVar.f304441a) != null && (string2 = jo1Var.getString(0)) != null) {
                str = string2;
            }
            linkedHashMap.put(str, iVar);
            return;
        }
        StringBuilder sb6 = new StringBuilder("add view size = MAX: ");
        ConstraintLayout constraintLayout6 = this.f310781u;
        if (constraintLayout6 == null) {
            kotlin.jvm.internal.o.o("giftPanelLayout");
            throw null;
        }
        sb6.append(constraintLayout6.getChildCount());
        m2.j("WishEditPanelWidget", sb6.toString(), null);
        linkedHashMap2.remove("NULL_ITEM");
        i iVar2 = (i) linkedHashMap.remove("NULL_ITEM");
        if (iVar2 != null) {
            if (aVar == null || (jo1Var4 = aVar.f304441a) == null || (string3 = jo1Var4.getString(0)) == null) {
                string3 = "NULL_ITEM";
            }
            linkedHashMap2.put(string3, aVar);
            iVar2.a(aVar);
            if (aVar != null && (jo1Var3 = aVar.f304441a) != null && (string4 = jo1Var3.getString(0)) != null) {
                str = string4;
            }
            linkedHashMap.put(str, iVar2);
        }
    }

    public final void z() {
        TextView textView = this.f310782v;
        if (textView == null) {
            kotlin.jvm.internal.o.o("sumValueText");
            throw null;
        }
        textView.setText(String.valueOf(A()));
        Collection collectionValues = this.f310778r.values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        boolean z16 = !ph5.n0.T(collectionValues).isEmpty();
        View view = this.f111734f;
        if (z16 || ((mk0) this.f310775o).w1()) {
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView2 = (TextView) view;
            textView2.setTextColor(textView2.getContext().getResources().getColor(R.color.aaz));
            textView2.setEnabled(true);
            return;
        }
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.TextView");
        TextView textView3 = (TextView) view;
        textView3.setTextColor(textView3.getContext().getResources().getColor(R.color.BW_0_Alpha_0_2));
        textView3.setEnabled(false);
    }
}

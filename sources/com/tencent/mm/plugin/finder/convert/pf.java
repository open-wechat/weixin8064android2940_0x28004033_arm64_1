package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.yx;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderHomeTabFeedBackBubbleView;
import com.tencent.mm.plugin.finder.view.FinderHomeTabMoreInterestDividerBubbleView;
import com.tencent.mm.plugin.finder.view.FinderHomeTabRedDotTipsBubbleView;
import com.tencent.mm.plugin.finder.view.FinderPopupBubbleView;
import com.tencent.mm.plugin.finder.view.FinderPostRemindLayout;
import com.tencent.mm.protocal.protobuf.FinderTipsShowEntranceExtInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.kr2;
import wq4.nk2;

/* loaded from: classes2.dex */
public final class pf extends c75.r {

    /* renamed from: e */
    public final yx f98556e;

    /* renamed from: f */
    public final ug f98557f;

    /* renamed from: g */
    public final jq f98558g;

    /* renamed from: h */
    public final i4 f98559h;

    /* renamed from: i */
    public c75.s0 f98560i;

    /* renamed from: m */
    public c75.s0 f98561m;

    /* renamed from: n */
    public Runnable f98562n;

    /* renamed from: o */
    public final com.tencent.mm.sdk.platformtools.q3 f98563o;

    /* renamed from: p */
    public FinderHomeTabMoreInterestDividerBubbleView f98564p;

    /* renamed from: q */
    public FinderHomeTabFeedBackBubbleView f98565q;

    /* renamed from: r */
    public FinderHomeTabRedDotTipsBubbleView f98566r;

    /* renamed from: s */
    public com.tencent.mm.plugin.finder.view.na f98567s;

    /* renamed from: t */
    public FinderPopupBubbleView f98568t;

    /* renamed from: u */
    public FinderPostRemindLayout f98569u;

    /* renamed from: v */
    public final oh5.g f98570v;

    public pf(yx presenter) {
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f98556e = presenter;
        this.f98557f = new ug();
        this.f98558g = new jq();
        this.f98559h = new i4();
        this.f98563o = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f98570v = oh5.h.a(of.f98504d);
    }

    public static final JSONObject n(pf pfVar, String str) throws JSONException {
        String str2;
        Object objI0;
        nk2 nk2Var;
        pfVar.getClass();
        JSONObject jSONObject = new JSONObject();
        com.tencent.mm.plugin.finder.extension.reddot.ra raVarI0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().I0(str);
        kr2 kr2VarP0 = raVarI0 != null ? raVarI0.P0(str) : null;
        if (kr2VarP0 == null || (str2 = kr2VarP0.f403374f) == null) {
            str2 = "";
        }
        jSONObject.put("wording", str2);
        String str3 = raVarI0 != null ? raVarI0.field_tipsId : null;
        jSONObject.put("tipsid", str3 != null ? str3 : "");
        if (raVarI0 != null && (nk2Var = raVarI0.N) != null) {
            jSONObject.put("feedid", ah0.v.t(nk2Var.getLong(3)));
        }
        if ((kr2VarP0 != null ? kr2VarP0.f403380o : null) != null && kr2VarP0.f403379n == 1) {
            FinderTipsShowEntranceExtInfo finderTipsShowEntranceExtInfo = new FinderTipsShowEntranceExtInfo();
            com.tencent.mm.protobuf.g gVar = kr2VarP0.f403380o;
            finderTipsShowEntranceExtInfo.parseFrom(gVar != null ? gVar.g() : null);
            String string = finderTipsShowEntranceExtInfo.getString(3);
            if (string == null || string.length() == 0) {
                LinkedList list = finderTipsShowEntranceExtInfo.getList(4);
                kotlin.jvm.internal.o.f(list, "getMulti_username(...)");
                ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((String) it.next()) + '|');
                }
                if (arrayList.isEmpty()) {
                    objI0 = ph5.p0.f327427d;
                    jSONObject.put("friendusername", objI0);
                } else {
                    ListIterator listIterator = arrayList.listIterator(arrayList.size());
                    while (listIterator.hasPrevious()) {
                        if (!kotlin.jvm.internal.o.b((String) listIterator.previous(), "|")) {
                            objI0 = ph5.n0.I0(arrayList, listIterator.nextIndex() + 1);
                            break;
                        }
                    }
                    objI0 = ph5.p0.f327427d;
                    jSONObject.put("friendusername", objI0);
                }
            } else {
                jSONObject.put("friendusername", String.valueOf(finderTipsShowEntranceExtInfo.getString(3)));
            }
        }
        return jSONObject;
    }

    public static final void o(pf pfVar, sf2.y1 y1Var, FinderHomeTabRedDotTipsBubbleView finderHomeTabRedDotTipsBubbleView) {
        ah0.v.a(finderHomeTabRedDotTipsBubbleView, new lf(pfVar, finderHomeTabRedDotTipsBubbleView, y1Var));
        a20 a20Var = a20.f118939a;
        if (((Boolean) ((o32.g) ((oh5.n) a20.f119021f6).getValue()).p()).booleanValue()) {
            new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).postAtFrontOfQueue(new mf(finderHomeTabRedDotTipsBubbleView));
        }
    }

    @Override // c75.r
    public int e() {
        return R.layout.h;
    }

    @Override // c75.r
    public void g(RecyclerView recyclerView, WxRecyclerAdapter adapter) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        super.g(recyclerView, adapter);
        this.f98558g.g(recyclerView, adapter);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iA = s65.x.a(recyclerView.getContext(), 6.0f);
        Context context = holder.f20431e;
        LayoutInflater layoutInflaterB = com.tencent.mm.ui.ad.b(context);
        ug ugVar = this.f98557f;
        ugVar.getClass();
        View view = holder.itemView;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewInflate = layoutInflaterB.inflate(R.layout.j, (ViewGroup) view, false);
        LayoutInflater layoutInflaterB2 = com.tencent.mm.ui.ad.b(context);
        jq jqVar = this.f98558g;
        jqVar.getClass();
        View view2 = holder.itemView;
        kotlin.jvm.internal.o.e(view2, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewInflate2 = layoutInflaterB2.inflate(R.layout.k, (ViewGroup) view2, false);
        View viewFindViewById = viewInflate.findViewById(R.id.jto);
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = iA;
            layoutParams2.bottomMargin = iA;
            viewFindViewById.setBackgroundResource(R.drawable.ue);
        }
        View viewFindViewById2 = viewInflate2.findViewById(R.id.jto);
        if (viewFindViewById2 != null) {
            ViewGroup.LayoutParams layoutParams3 = viewFindViewById2.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams4 = (FrameLayout.LayoutParams) layoutParams3;
            layoutParams4.topMargin = iA;
            layoutParams4.bottomMargin = iA;
            viewFindViewById2.setBackgroundResource(R.drawable.ue);
        }
        View view3 = holder.itemView;
        kotlin.jvm.internal.o.e(view3, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) view3).addView(viewInflate);
        View view4 = holder.itemView;
        kotlin.jvm.internal.o.e(view4, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) view4).addView(viewInflate2);
        if (this.f98556e.f105321p == 4) {
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            MMActivity mMActivity = (MMActivity) context;
            if (this.f98566r == null) {
                ViewParent parent = mMActivity.findViewById(R.id.p16).getParent();
                FrameLayout frameLayout = parent instanceof FrameLayout ? (FrameLayout) parent : null;
                if (frameLayout != null) {
                    ah0.v.x(com.tencent.mm.plugin.finder.extension.reddot.k9.f99886u, mMActivity, new ye(new kotlin.jvm.internal.c0(), mMActivity, new kotlin.jvm.internal.h0(), this));
                    ah0.v.x(com.tencent.mm.plugin.finder.extension.reddot.k9.f99884t, mMActivity, new ze(new kotlin.jvm.internal.c0(), mMActivity, new kotlin.jvm.internal.h0(), this));
                    FinderHomeTabRedDotTipsBubbleView finderHomeTabRedDotTipsBubbleView = new FinderHomeTabRedDotTipsBubbleView(mMActivity);
                    FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams5.gravity = 49;
                    finderHomeTabRedDotTipsBubbleView.setLayoutParams(layoutParams5);
                    frameLayout.addView(finderHomeTabRedDotTipsBubbleView);
                    finderHomeTabRedDotTipsBubbleView.setVisibilityListener(new bf(finderHomeTabRedDotTipsBubbleView, this, holder));
                    finderHomeTabRedDotTipsBubbleView.a(false);
                    r(holder, false, false);
                    this.f98566r = finderHomeTabRedDotTipsBubbleView;
                }
            }
            recyclerView.f(new nf(recyclerView, holder, this));
        }
        c75.s0 s0Var = new c75.s0(viewInflate);
        s0Var.f20436m = recyclerView;
        this.f98560i = s0Var;
        c75.s0 s0Var2 = new c75.s0(viewInflate2);
        s0Var2.f20436m = recyclerView;
        this.f98561m = s0Var2;
        c75.s0 s0Var3 = this.f98560i;
        if (s0Var3 == null) {
            kotlin.jvm.internal.o.o("feedMsgNotifyHolder");
            throw null;
        }
        ugVar.i(recyclerView, s0Var3, -5);
        c75.s0 s0Var4 = this.f98561m;
        if (s0Var4 != null) {
            jqVar.i(recyclerView, s0Var4, -6);
        } else {
            kotlin.jvm.internal.o.o("privateMsgNotifyHolder");
            throw null;
        }
    }

    @Override // c75.r
    public void j(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.j(recyclerView);
        this.f98563o.removeCallbacksAndMessages(null);
        this.f98558g.j(recyclerView);
    }

    public final boolean p() {
        FinderHomeTabRedDotTipsBubbleView finderHomeTabRedDotTipsBubbleView = this.f98566r;
        if (finderHomeTabRedDotTipsBubbleView != null && finderHomeTabRedDotTipsBubbleView.getVisibility() == 0) {
            return true;
        }
        FinderPopupBubbleView finderPopupBubbleView = this.f98568t;
        if (finderPopupBubbleView != null && finderPopupBubbleView.getVisibility() == 0) {
            return true;
        }
        FinderHomeTabMoreInterestDividerBubbleView finderHomeTabMoreInterestDividerBubbleView = this.f98564p;
        if (finderHomeTabMoreInterestDividerBubbleView != null && finderHomeTabMoreInterestDividerBubbleView.getVisibility() == 0) {
            return true;
        }
        FinderHomeTabFeedBackBubbleView finderHomeTabFeedBackBubbleView = this.f98565q;
        return finderHomeTabFeedBackBubbleView != null && finderHomeTabFeedBackBubbleView.getVisibility() == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:418:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:583:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:653:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v22 */
    /* JADX WARN: Type inference failed for: r3v23 */
    /* JADX WARN: Type inference failed for: r3v24, types: [java.lang.Object] */
    @Override // c75.r
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r31, sf2.y1 r32, int r33, int r34, boolean r35, java.util.List r36) {
        /*
            Method dump skipped, instructions count: 1427
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.pf.h(c75.s0, sf2.y1, int, int, boolean, java.util.List):void");
    }

    public final void r(c75.s0 s0Var, boolean z16, boolean z17) {
        View view = s0Var.itemView;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            viewGroup.getChildAt(i16).animate().cancel();
            if (z17) {
                if (!z16) {
                    viewGroup.animate().alpha(0.0f).setDuration(260L).start();
                } else if (viewGroup.getAlpha() < 1.0f) {
                    viewGroup.animate().alpha(1.0f).setDuration(260L).start();
                }
            } else if (z16) {
                viewGroup.setAlpha(1.0f);
            } else {
                viewGroup.setAlpha(0.0f);
            }
        }
    }
}

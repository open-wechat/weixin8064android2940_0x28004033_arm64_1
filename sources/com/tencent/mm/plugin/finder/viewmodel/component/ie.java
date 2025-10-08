package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.w26;

/* loaded from: classes2.dex */
public final class ie extends ha0 implements pp2.h6 {

    /* renamed from: e, reason: collision with root package name */
    public final sf2.c f126654e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f126655f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f126656g;

    /* renamed from: h, reason: collision with root package name */
    public String f126657h;

    /* renamed from: i, reason: collision with root package name */
    public y42.l0 f126658i;

    /* renamed from: m, reason: collision with root package name */
    public WeakReference f126659m;

    /* renamed from: n, reason: collision with root package name */
    public qp2.f f126660n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f126661o;

    /* renamed from: p, reason: collision with root package name */
    public final yd f126662p;

    /* renamed from: q, reason: collision with root package name */
    public tw4.d5 f126663q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f126664r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ie(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126654e = sf2.c.f355279h;
        this.f126661o = oh5.h.a(wd.f128184d);
        this.f126662p = new yd(this);
        this.f126664r = oh5.h.a(new he(this));
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public View B3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewN = holder.n(R.id.f41400qk1);
        if (viewN != null) {
            return viewN;
        }
        ViewStub viewStub = (ViewStub) holder.n(R.id.f41401qk2);
        View viewInflate = viewStub != null ? viewStub.inflate() : null;
        if (viewInflate != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewInflate, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedMusicLikeUIC", "getContentView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewInflate.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewInflate, "com/tencent/mm/plugin/finder/viewmodel/component/FinderFeedMusicLikeUIC", "getContentView", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return viewInflate;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public sf2.c C3() {
        return this.f126654e;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void D3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        F3(holder);
        tw4.d5 d5Var = this.f126663q;
        if (d5Var != null) {
            ah0.v.B(Q3());
            d5Var.dismiss();
        }
        this.f126663q = null;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public boolean I3(c75.s0 holder, boolean z16) {
        List list;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed == null || (list = (List) P3().G3(baseFinderFeed.getItemId()).getValue()) == null) {
            return false;
        }
        FinderJumpInfo finderJumpInfoO3 = O3(baseFinderFeed, list);
        boolean z17 = finderJumpInfoO3 != null;
        StringBuilder sb6 = new StringBuilder("isNeedShow: canShowCarousel=");
        sb6.append(z17);
        sb6.append(", businessType=");
        sb6.append(finderJumpInfoO3 != null ? Integer.valueOf(finderJumpInfoO3.getBusiness_type()) : null);
        sb6.append(", feedId=");
        sb6.append(ah0.v.t(baseFinderFeed.getItemId()));
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedMusicLikeUIC", sb6.toString(), null);
        return z17;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void L3(c75.s0 holder) {
        List list;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = holder.f20435i;
        Object obj2 = null;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed == null || (list = (List) P3().G3(baseFinderFeed.getItemId()).getValue()) == null) {
            return;
        }
        E3(holder);
        M3(true, holder);
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            LinkedList<w26> style = ((FinderJumpInfo) next).getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            boolean z16 = false;
            if (!style.isEmpty()) {
                Iterator<T> it5 = style.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    w26 w26Var = (w26) it5.next();
                    kotlin.jvm.internal.o.d(w26Var);
                    if (R3(w26Var)) {
                        z16 = true;
                        break;
                    }
                }
            }
            if (z16) {
                obj2 = next;
                break;
            }
        }
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) obj2;
        if (finderJumpInfo == null) {
            return;
        }
        com.tencent.mm.plugin.finder.assist.s1.f97055a.d(finderJumpInfo.getBusiness_type(), baseFinderFeed.getItemId());
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void N3(c75.s0 holder) throws Resources.NotFoundException {
        List list;
        FinderJumpInfo finderJumpInfoO3;
        Object next;
        wq4.y20 y20Var;
        String necessary_params;
        JSONObject jSONObject;
        kotlin.jvm.internal.o.g(holder, "holder");
        View viewB3 = B3(holder);
        boolean z16 = viewB3 != null && viewB3.getVisibility() == 8;
        super.N3(holder);
        View viewB32 = B3(holder);
        if (viewB32 == null) {
            return;
        }
        Object obj = holder.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed == null || (list = (List) P3().G3(baseFinderFeed.getItemId()).getValue()) == null || (finderJumpInfoO3 = O3(baseFinderFeed, list)) == null) {
            return;
        }
        LinkedList<w26> style = finderJumpInfoO3.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            w26 w26Var = (w26) next;
            kotlin.jvm.internal.o.d(w26Var);
            if (R3(w26Var)) {
                break;
            }
        }
        w26 w26Var2 = (w26) next;
        if (w26Var2 == null || (y20Var = (wq4.y20) w26Var2.getCustom(31)) == null) {
            return;
        }
        TextView textView = (TextView) holder.n(R.id.b1l);
        if (textView != null) {
            com.tencent.mm.ui.sj.a(textView);
            textView.setTextSize(0, getContext().getResources().getDimension(R.dimen.f36443b3));
        }
        NativeInfo native_info = finderJumpInfoO3.getNative_info();
        if (native_info == null || (necessary_params = native_info.getNecessary_params()) == null) {
            necessary_params = "";
        }
        try {
            jSONObject = new JSONObject(necessary_params);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderFeedMusicLikeUIC", e16.getMessage(), null);
            jSONObject = new JSONObject();
        }
        try {
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.m("safeGetInt", "", e17);
        }
        int i16 = jSONObject.has("like_flag") ? jSONObject.getInt("like_flag") : 0;
        this.f126655f = i16 == 1;
        this.f126656g = y20Var.getInteger(5) == 6;
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedMusicLikeUIC", "[updateMusicLikeUI] isLikeSong:" + this.f126655f + " isFavAndGuidePost:" + this.f126656g + " jumpInfo:" + finderJumpInfoO3, null);
        oe2.p1 p1Var = oe2.p1.f319052a;
        gj0.c cVarB = p1Var.e().b(new oe2.z3(y20Var.getString(0), com.tencent.mm.plugin.finder.storage.f40.f119622f), p1Var.h(oe2.o1.f319036r));
        View viewFindViewById = viewB32.findViewById(R.id.f42399jz2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        cVarB.c((ImageView) viewFindViewById);
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderFeedMusicLikeUIC", "notify: canShowCarousel=true, businessType=" + finderJumpInfoO3.getBusiness_type() + ", feedId=" + ah0.v.t(baseFinderFeed.getItemId()) + ", biz_type=" + finderJumpInfoO3.getBusiness_type() + ", wording=" + y20Var.getString(1) + ", desc=" + y20Var.getString(2), null);
        }
        TextView textView2 = (TextView) viewB32.findViewById(R.id.k0v);
        if (textView2 != null) {
            com.tencent.mm.ui.sj.a(textView2);
            textView2.setText(y20Var.getString(1));
        }
        TextView textView3 = (TextView) viewB32.findViewById(R.id.jzt);
        if (textView3 != null) {
            textView3.setText(y20Var.getString(2));
        }
        U3(holder);
    }

    public final FinderJumpInfo O3(BaseFinderFeed baseFinderFeed, List list) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            z16 = true;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            LinkedList<w26> style = ((FinderJumpInfo) next).getStyle();
            kotlin.jvm.internal.o.f(style, "getStyle(...)");
            if (style.isEmpty()) {
                z16 = false;
            } else {
                for (w26 w26Var : style) {
                    kotlin.jvm.internal.o.d(w26Var);
                    if (R3(w26Var)) {
                        break;
                    }
                }
                z16 = false;
            }
            if (z16) {
                arrayList.add(next);
            }
        }
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) ph5.n0.X(arrayList);
        if (finderJumpInfo == null) {
            return null;
        }
        if (baseFinderFeed.getCurrentCarouselItemType() != sf2.c.f355279h && !com.tencent.mm.plugin.finder.assist.s1.f97055a.a(finderJumpInfo.getBusiness_type(), Long.valueOf(baseFinderFeed.getItemId()))) {
            z16 = false;
        }
        if (z16) {
            return finderJumpInfo;
        }
        return null;
    }

    public final y42.i0 P3() {
        return (y42.i0) ((oh5.n) this.f126661o).getValue();
    }

    public final Runnable Q3() {
        return (Runnable) ((oh5.n) this.f126664r).getValue();
    }

    public final boolean R3(w26 w26Var) {
        wq4.y20 y20Var = (wq4.y20) w26Var.getCustom(31);
        Integer numValueOf = y20Var != null ? Integer.valueOf(y20Var.getInteger(5)) : null;
        return w26Var.getInteger(2) == 23 && w26Var.getInteger(1) == 16 && ((numValueOf != null && numValueOf.intValue() == 2) || ((numValueOf != null && numValueOf.intValue() == 5) || (numValueOf != null && numValueOf.intValue() == 6)));
    }

    public final void S3(BaseFinderFeed baseFinderFeed, y42.l0 l0Var, String str, String str2, String str3, String str4, di5.a aVar) throws Resources.NotFoundException {
        Object obj;
        wq4.y20 y20Var;
        View viewInflate = View.inflate(getContext(), R.layout.f45109dh5, null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.fth);
        int integer = 0;
        if (str3 == null || str3.length() == 0) {
            if (textView != null) {
                textView.setText(R.string.lou);
            }
        } else if (textView != null) {
            textView.setText(str3);
        }
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.qcq);
        if (str4 == null || str4.length() == 0) {
            if (textView2 != null) {
                textView2.setText(R.string.lov);
            }
        } else if (textView2 != null) {
            textView2.setText(str4);
        }
        tw4.d5 d5Var = this.f126663q;
        if (d5Var != null) {
            d5Var.dismiss();
        }
        tw4.d5 d5Var2 = new tw4.d5(viewInflate);
        d5Var2.setAnimationStyle(R.style.f50339x2);
        this.f126663q = d5Var2;
        viewInflate.setOnClickListener(new ee(aVar, this, baseFinderFeed));
        tw4.d5 d5Var3 = this.f126663q;
        if (d5Var3 != null) {
            d5Var3.setWidth(-1);
        }
        tw4.d5 d5Var4 = this.f126663q;
        if (d5Var4 != null) {
            d5Var4.setHeight(-2);
        }
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.f36466bo);
        tw4.d5 d5Var5 = this.f126663q;
        if (d5Var5 != null) {
            d5Var5.showAtLocation(getContext().getWindow().getDecorView(), 80, 0, dimensionPixelSize);
        }
        Context context = viewInflate.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        String strMd = ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(baseFinderFeed.getItemId(), ((jz) ((pp2.k9) zVar.a((AppCompatActivity) context).c(pp2.k9.class))).J3().getInteger(5));
        oh5.l[] lVarArr = new oh5.l[6];
        lVarArr[0] = new oh5.l("feed_id", ah0.v.t(baseFinderFeed.getItemId()));
        lVarArr[1] = new oh5.l("songid", str);
        lVarArr[2] = new oh5.l("audioid", str2);
        lVarArr[3] = new oh5.l("business_type", Integer.valueOf(l0Var.f429607a.getBusiness_type()));
        LinkedList<w26> style = l0Var.f429607a.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            Object next = it.next();
            w26 w26Var = (w26) next;
            kotlin.jvm.internal.o.d(w26Var);
            if (R3(w26Var)) {
                obj = next;
                break;
            }
        }
        w26 w26Var2 = (w26) obj;
        if (w26Var2 != null && (y20Var = (wq4.y20) w26Var2.getCustom(31)) != null) {
            integer = y20Var.getInteger(5);
        }
        lVarArr[4] = new oh5.l("btntype", Integer.valueOf(integer));
        lVarArr[5] = new oh5.l("session_buffer", strMd);
        j42.o0.e(viewInflate, "like_and_song_sheet", 0, 0, false, true, ph5.c1.j(lVarArr), null, 78, null);
        ah0.v.B(Q3());
        ah0.v.U(5000L, Q3());
    }

    public final void U3(c75.s0 s0Var) throws Resources.NotFoundException {
        List list;
        FinderJumpInfo finderJumpInfoO3;
        Object next;
        wq4.y20 y20Var;
        Object obj = s0Var.f20435i;
        BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
        if (baseFinderFeed == null || (list = (List) P3().G3(baseFinderFeed.getItemId()).getValue()) == null || (finderJumpInfoO3 = O3(baseFinderFeed, list)) == null) {
            return;
        }
        LinkedList<w26> style = finderJumpInfoO3.getStyle();
        kotlin.jvm.internal.o.f(style, "getStyle(...)");
        Iterator<T> it = style.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            w26 w26Var = (w26) next;
            kotlin.jvm.internal.o.d(w26Var);
            if (R3(w26Var)) {
                break;
            }
        }
        w26 w26Var2 = (w26) next;
        if (w26Var2 == null || (y20Var = (wq4.y20) w26Var2.getCustom(31)) == null) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) s0Var.n(R.id.b09);
        WeImageView weImageView = (WeImageView) s0Var.n(R.id.b0o);
        TextView textView = (TextView) s0Var.n(R.id.b1l);
        com.tencent.mm.sdk.platformtools.m2.j("FinderFeedMusicLikeUIC", "[updateBtnStatus] isLikeSong:" + this.f126655f + " isFavAndGuidePost:" + this.f126656g, null);
        if (this.f126655f) {
            if (weImageView != null) {
                weImageView.setVisibility(0);
            }
            if (weImageView != null) {
                weImageView.setImageResource(R.raw.icons_outlined_done);
            }
            if (weImageView != null) {
                weImageView.setIconColor(getActivity().getResources().getColor(R.color.abx));
            }
            if (textView != null) {
                textView.setText(this.f126656g ? getContext().getResources().getString(R.string.f47322li4) : getContext().getResources().getString(R.string.d0m));
            }
            if (textView != null) {
                textView.setTextColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_3));
            }
        } else {
            if (weImageView != null) {
                weImageView.setVisibility(8);
            }
            if (textView != null) {
                String string = y20Var.getString(4);
                if (string == null || string.length() == 0) {
                    string = getContext().getResources().getString(R.string.erk);
                }
                textView.setText(string);
            }
            if (textView != null) {
                textView.setTextColor(getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_9));
            }
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        float fB = is4.a.b(getContext(), 4);
        gradientDrawable.setCornerRadii(new float[]{fB, fB, fB, fB, fB, fB, fB, fB});
        gradientDrawable.setColor(!this.f126655f ? getContext().getResources().getColor(R.color.adh) : getContext().getResources().getColor(R.color.BW_100_Alpha_0_1));
        if (viewGroup == null) {
            return;
        }
        viewGroup.setBackground(gradientDrawable);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        Q3();
        ah0.v.B(Q3());
        tw4.d5 d5Var = this.f126663q;
        if (d5Var != null) {
            d5Var.dismiss();
        }
        this.f126663q = null;
    }
}

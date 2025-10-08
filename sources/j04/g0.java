package j04;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.w6;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.MMNumberCheckbox;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import wq4.q84;

/* loaded from: classes4.dex */
public final class g0 extends j0 {

    /* renamed from: e, reason: collision with root package name */
    public final Context f275412e;

    /* renamed from: f, reason: collision with root package name */
    public final int f275413f;

    /* renamed from: g, reason: collision with root package name */
    public final int f275414g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f275415h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f275416i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f275417m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f275418n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f275419o;

    /* renamed from: p, reason: collision with root package name */
    public k f275420p;

    /* renamed from: q, reason: collision with root package name */
    public j f275421q;

    /* renamed from: r, reason: collision with root package name */
    public i f275422r;

    /* renamed from: s, reason: collision with root package name */
    public di5.a f275423s;

    /* renamed from: t, reason: collision with root package name */
    public di5.a f275424t;

    /* renamed from: u, reason: collision with root package name */
    public di5.a f275425u;

    /* renamed from: v, reason: collision with root package name */
    public int f275426v;

    /* renamed from: w, reason: collision with root package name */
    public int f275427w;

    public g0(Context context, int i16, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f275412e = context;
        this.f275413f = i16;
        this.f275414g = i17;
        this.f275415h = oh5.h.a(new a0(this));
        this.f275416i = oh5.h.a(f0.f275399d);
        this.f275417m = oh5.h.a(d0.f275391d);
        this.f275418n = oh5.h.a(b0.f275380d);
        this.f275419o = oh5.h.a(c0.f275384d);
    }

    public static final /* synthetic */ List H(g0 g0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getDataListRef", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        List listJ = g0Var.J();
        SnsMethodCalculate.markEndTimeMs("access$getDataListRef", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        return listJ;
    }

    public final Context I() {
        SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        return this.f275412e;
    }

    public final List J() {
        SnsMethodCalculate.markStartTimeMs("getDataListRef", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        SnsMethodCalculate.markStartTimeMs("getMVisibleSnsMediaInfoList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        List list = (List) ((oh5.n) this.f275417m).getValue();
        SnsMethodCalculate.markEndTimeMs("getMVisibleSnsMediaInfoList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        SnsMethodCalculate.markEndTimeMs("getDataListRef", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        return list;
    }

    public final int K(f2 f2Var) {
        SnsMethodCalculate.markStartTimeMs("getItemPos", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        int iIndexOf = J().indexOf(f2Var);
        SnsMethodCalculate.markEndTimeMs("getItemPos", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        return iIndexOf;
    }

    public final l0 L() {
        SnsMethodCalculate.markStartTimeMs("getMHelper", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        l0 l0Var = (l0) ((oh5.n) this.f275415h).getValue();
        SnsMethodCalculate.markEndTimeMs("getMHelper", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        return l0Var;
    }

    public final List M() {
        SnsMethodCalculate.markStartTimeMs("getSelectedSnsInfoList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        List list = (List) ((oh5.n) this.f275416i).getValue();
        SnsMethodCalculate.markEndTimeMs("getSelectedSnsInfoList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        return list;
    }

    public final void N() {
        SnsMethodCalculate.markStartTimeMs("hideLoadingView", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        if ((!J().isEmpty()) && L().d((f2) ph5.n0.g0(J()))) {
            notifyItemRemoved(J().size() - 1);
            J().remove(J().size() - 1);
        }
        SnsMethodCalculate.markEndTimeMs("hideLoadingView", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
    }

    public final void O() {
        SnsMethodCalculate.markStartTimeMs("pullDataFromSnsStorage", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        l0 l0VarL = L();
        h0 h0VarW = w();
        h0VarW.getClass();
        SnsMethodCalculate.markStartTimeMs("getMLimitSeq", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        String limitSeq = h0VarW.f275432a;
        SnsMethodCalculate.markEndTimeMs("getMLimitSeq", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        w().getClass();
        SnsMethodCalculate.markStartTimeMs("getMIsPrivacy", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        SnsMethodCalculate.markEndTimeMs("getMIsPrivacy", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        l0VarL.getClass();
        SnsMethodCalculate.markStartTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterHelper");
        kotlin.jvm.internal.o.g(limitSeq, "limitSeq");
        m2.j("MicroMsg.SnsAlbumPickerListAdapterHelper", "resetCursor limitSeq = " + limitSeq + " , isPrivate = false ,isWork = true ", null);
        l0VarL.f275450i = limitSeq;
        l0VarL.a(true);
        SnsMethodCalculate.markEndTimeMs("resetCursor", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterHelper");
        SnsMethodCalculate.markEndTimeMs("pullDataFromSnsStorage", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
    }

    public void P(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setDataLoadAll", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        SnsMethodCalculate.markStartTimeMs("setDataLoadAll", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
        h0 h0VarW = w();
        h0VarW.getClass();
        SnsMethodCalculate.markStartTimeMs("setMAllPageDataLoadFinish", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        h0VarW.f275436e = z16;
        SnsMethodCalculate.markEndTimeMs("setMAllPageDataLoadFinish", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
        SnsMethodCalculate.markEndTimeMs("setDataLoadAll", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase");
        if (z16) {
            N();
        }
        SnsMethodCalculate.markEndTimeMs("setDataLoadAll", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        SnsMethodCalculate.markStartTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        int size = J().size();
        SnsMethodCalculate.markEndTimeMs("getItemCount", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        return size;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        int i17;
        SnsMethodCalculate.markStartTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        if (i16 >= J().size()) {
            SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            return -1;
        }
        f2 f2Var = (f2) J().get(i16);
        if (L().e(f2Var)) {
            SnsMethodCalculate.markStartTimeMs("getMTimeHeaderPosSet", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            Set set = (Set) ((oh5.n) this.f275419o).getValue();
            SnsMethodCalculate.markEndTimeMs("getMTimeHeaderPosSet", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            set.add(Integer.valueOf(i16));
            i17 = 2;
        } else {
            i17 = L().d(f2Var) ? 4 : 1;
        }
        SnsMethodCalculate.markEndTimeMs("getItemViewType", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        return i17;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        SnsMethodCalculate.markStartTimeMs("onAttachedToRecyclerView", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        recyclerView.f(new e0(this));
        super.onAttachedToRecyclerView(recyclerView);
        SnsMethodCalculate.markEndTimeMs("onAttachedToRecyclerView", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) throws Resources.NotFoundException {
        String str;
        String str2;
        String str3;
        SnsMethodCalculate.markStartTimeMs("onBindViewHolder", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        kotlin.jvm.internal.o.g(holder, "holder");
        SnsMethodCalculate.markStartTimeMs("checkPreload", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        di5.a aVar = this.f275423s;
        if (aVar != null && i16 == Math.max((getItemCount() - 1) - this.f275426v, 0) && this.f275427w != 0) {
            aVar.invoke();
        }
        SnsMethodCalculate.markEndTimeMs("checkPreload", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        if (holder instanceof x) {
            x xVar = (x) holder;
            SnsMethodCalculate.markStartTimeMs("onBind", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
            g0 g0Var = xVar.f275495n;
            if (H(g0Var).size() <= i16) {
                SnsMethodCalculate.markEndTimeMs("onBind", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
                str2 = "onBindViewHolder";
                SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            }
            f2 f2Var = (f2) H(g0Var).get(i16);
            q84 q84VarB = f2Var.b();
            xVar.itemView.setTag(R.id.n6f, Integer.valueOf(i16));
            xVar.itemView.setTag(R.id.n6g, 1);
            xVar.itemView.setOnClickListener(new s(g0Var, f2Var, xVar));
            xVar.k().setScaleType(ImageView.ScaleType.CENTER_CROP);
            xVar.k().setBackgroundColor(g0Var.I().getResources().getColor(R.color.a5j));
            com.tencent.mm.plugin.sns.model.i1 i1VarNa = l4.Na();
            ImageView imageViewK = xVar.k();
            int iHashCode = xVar.k().getContext().hashCode();
            com.tencent.mm.plugin.sns.model.z1 z1Var = com.tencent.mm.plugin.sns.model.z1.IMG_SCENE_SNSUSER;
            w6 w6VarA = w6.a();
            i1VarNa.getClass();
            SnsMethodCalculate.markStartTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            i1VarNa.c0(q84VarB, imageViewK, R.drawable.auf, iHashCode, z1Var, w6VarA);
            SnsMethodCalculate.markEndTimeMs("setSnsGrid", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            int i17 = q84VarB.f408100e;
            oh5.g gVar = xVar.f275494m;
            if (i17 == 6) {
                SnsMethodCalculate.markStartTimeMs("getVMaskBottom", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
                Object value = ((oh5.n) gVar).getValue();
                kotlin.jvm.internal.o.f(value, "getValue(...)");
                View view = (View) value;
                SnsMethodCalculate.markEndTimeMs("getVMaskBottom", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerListAdapter$SnsInfoViewHolder", "onBind", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerListAdapter$SnsInfoViewHolder", "onBind", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                xVar.i().setVisibility(0);
                xVar.i().setImageResource(R.raw.video_icon_in_gird);
                xVar.l().setVisibility(0);
                TextView textViewL = xVar.l();
                SnsMethodCalculate.markStartTimeMs("access$getMHelper", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
                l0 l0VarL = g0Var.L();
                SnsMethodCalculate.markEndTimeMs("access$getMHelper", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
                float f16 = q84VarB.R;
                l0VarL.getClass();
                SnsMethodCalculate.markStartTimeMs("secondFloatTime2String", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterHelper");
                if (f16 <= 0.0f) {
                    SnsMethodCalculate.markEndTimeMs("secondFloatTime2String", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterHelper");
                    str3 = "--:--";
                    str = "onBindViewHolder";
                } else {
                    int iB = fi5.d.b(f16);
                    String strValueOf = String.valueOf(iB % 60);
                    str = "onBindViewHolder";
                    if (strValueOf.length() < 2) {
                        strValueOf = "0".concat(strValueOf);
                    }
                    str3 = (iB / 60) + ':' + strValueOf;
                    SnsMethodCalculate.markEndTimeMs("secondFloatTime2String", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterHelper");
                }
                textViewL.setText(str3);
            } else {
                str = "onBindViewHolder";
                SnsMethodCalculate.markStartTimeMs("getVMaskBottom", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
                Object value2 = ((oh5.n) gVar).getValue();
                kotlin.jvm.internal.o.f(value2, "getValue(...)");
                View view2 = (View) value2;
                SnsMethodCalculate.markEndTimeMs("getVMaskBottom", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(4);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerListAdapter$SnsInfoViewHolder", "onBind", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/picker/SnsAlbumPickerListAdapter$SnsInfoViewHolder", "onBind", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                xVar.i().setVisibility(4);
                xVar.l().setVisibility(4);
            }
            SnsMethodCalculate.markStartTimeMs("access$getMHelper", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            l0 l0VarL2 = g0Var.L();
            SnsMethodCalculate.markEndTimeMs("access$getMHelper", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            SnsInfo snsInfo = f2Var.a();
            g0Var.w().getClass();
            SnsMethodCalculate.markStartTimeMs("getMIsSelf", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
            SnsMethodCalculate.markEndTimeMs("getMIsSelf", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterBase$SnsInfoArguments");
            l0VarL2.getClass();
            SnsMethodCalculate.markStartTimeMs("checkSnsInfoPrivate", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterHelper");
            kotlin.jvm.internal.o.g(snsInfo, "snsInfo");
            boolean zI = s5.i(snsInfo.getLocalPrivate(), true);
            SnsMethodCalculate.markEndTimeMs("checkSnsInfoPrivate", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapterHelper");
            if (zI) {
                xVar.j().setVisibility(0);
                xVar.j().setImageDrawable(gk.e(g0Var.I(), R.raw.icons_filled_lock, g0Var.I().getResources().getColor(R.color.f35393an)));
            } else {
                xVar.j().setVisibility(4);
            }
            xVar.h().setTag(R.id.n6f, Integer.valueOf(i16));
            xVar.h().setVisibility(0);
            xVar.h().setOnClickListener(new t(g0Var));
            int iB2 = is4.a.b(g0Var.I(), 20);
            Object parent = xVar.h().getParent();
            View view3 = parent instanceof View ? (View) parent : null;
            if (view3 != null) {
                view3.post(new u(xVar, iB2));
            }
            SnsMethodCalculate.markStartTimeMs("access$getSelectedSnsInfoList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            List listM = g0Var.M();
            SnsMethodCalculate.markEndTimeMs("access$getSelectedSnsInfoList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
            boolean zContains = listM.contains(f2Var);
            oh5.g gVar2 = xVar.f275493i;
            if (zContains) {
                MMNumberCheckbox mMNumberCheckboxH = xVar.h();
                SnsMethodCalculate.markStartTimeMs("access$getSelectedSnsInfoList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
                List listM2 = g0Var.M();
                SnsMethodCalculate.markEndTimeMs("access$getSelectedSnsInfoList", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
                mMNumberCheckboxH.setCheckedNumber(listM2.indexOf(f2Var) + 1);
                SnsMethodCalculate.markStartTimeMs("getIvMediaMask", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
                Object value3 = ((oh5.n) gVar2).getValue();
                kotlin.jvm.internal.o.f(value3, "getValue(...)");
                ImageView imageView = (ImageView) value3;
                SnsMethodCalculate.markEndTimeMs("getIvMediaMask", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
                imageView.setVisibility(0);
                imageView.setBackgroundResource(R.color.UN_BW_0_Alpha_0_5);
            } else {
                xVar.h().setChecked(false);
                SnsMethodCalculate.markStartTimeMs("getIvMediaMask", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
                Object value4 = ((oh5.n) gVar2).getValue();
                kotlin.jvm.internal.o.f(value4, "getValue(...)");
                ImageView imageView2 = (ImageView) value4;
                SnsMethodCalculate.markEndTimeMs("getIvMediaMask", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
                imageView2.setBackground(null);
                imageView2.setVisibility(4);
            }
            SnsMethodCalculate.markEndTimeMs("onBind", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$SnsInfoViewHolder");
        } else {
            str = "onBindViewHolder";
            if (holder instanceof y) {
                y yVar = (y) holder;
                SnsMethodCalculate.markStartTimeMs("onBind", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$TimeHeaderViewHolder");
                yVar.itemView.setTag(R.id.n6f, Integer.valueOf(i16));
                yVar.itemView.setTag(R.id.n6g, 2);
                ((TextView) yVar.itemView.findViewById(R.id.kvs)).setText(((f2) H(yVar.f275498d).get(i16)).b().f408108o);
                SnsMethodCalculate.markEndTimeMs("onBind", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$TimeHeaderViewHolder");
            } else if (holder instanceof m) {
                m mVar = (m) holder;
                SnsMethodCalculate.markStartTimeMs("onBind", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$LoadingViewHolder");
                SnsMethodCalculate.markStartTimeMs("checkLoadingMoreView", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$LoadingViewHolder");
                SnsMethodCalculate.markStartTimeMs("getLoadingTv", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$LoadingViewHolder");
                Object value5 = ((oh5.n) mVar.f275452d).getValue();
                kotlin.jvm.internal.o.f(value5, "getValue(...)");
                SnsMethodCalculate.markEndTimeMs("getLoadingTv", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$LoadingViewHolder");
                ((TextView) value5).setVisibility(0);
                SnsMethodCalculate.markStartTimeMs("getLoadingTv", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$LoadingViewHolder");
                Object value6 = ((oh5.n) mVar.f275452d).getValue();
                kotlin.jvm.internal.o.f(value6, "getValue(...)");
                SnsMethodCalculate.markEndTimeMs("getLoadingTv", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$LoadingViewHolder");
                ((TextView) value6).setText(mVar.f275453e.I().getResources().getString(R.string.f46439vx));
                SnsMethodCalculate.markEndTimeMs("checkLoadingMoreView", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$LoadingViewHolder");
                SnsMethodCalculate.markEndTimeMs("onBind", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter$LoadingViewHolder");
            }
        }
        str2 = str;
        SnsMethodCalculate.markEndTimeMs(str2, "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        h3 xVar;
        h3 h3VarCreateViewHolder;
        SnsMethodCalculate.markStartTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        kotlin.jvm.internal.o.g(parent, "parent");
        Context context = this.f275412e;
        if (i16 == 1) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.c9v, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            xVar = new x(this, viewInflate);
        } else if (i16 == 2) {
            View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.c9u, parent, false);
            kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
            xVar = new y(this, viewInflate2);
        } else {
            if (i16 != 4) {
                h3VarCreateViewHolder = super.createViewHolder(parent, i16);
                kotlin.jvm.internal.o.f(h3VarCreateViewHolder, "createViewHolder(...)");
                SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
                return h3VarCreateViewHolder;
            }
            View viewInflate3 = LayoutInflater.from(context).inflate(R.layout.c9t, parent, false);
            kotlin.jvm.internal.o.f(viewInflate3, "inflate(...)");
            xVar = new m(this, viewInflate3);
        }
        h3VarCreateViewHolder = xVar;
        SnsMethodCalculate.markEndTimeMs("onCreateViewHolder", "com.tencent.mm.plugin.sns.ui.picker.SnsAlbumPickerListAdapter");
        return h3VarCreateViewHolder;
    }
}

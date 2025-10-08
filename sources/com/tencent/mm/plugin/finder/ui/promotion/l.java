package com.tencent.mm.plugin.finder.ui.promotion;

import android.app.Activity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.s01;

/* loaded from: classes9.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f121945d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s01 f121946e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f121947f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(t tVar, s01 s01Var, List list, Continuation continuation) {
        super(2, continuation);
        this.f121945d = tVar;
        this.f121946e = s01Var;
        this.f121947f = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f121945d, this.f121946e, this.f121947f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l lVar = (l) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        lVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        int i16;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        final t tVar = this.f121945d;
        final int i17 = 0;
        tVar.getRecyclerView().setVisibility(0);
        FrameLayout frameLayout = tVar.f121961e;
        if (frameLayout == null) {
            kotlin.jvm.internal.o.o("loadingLayout");
            throw null;
        }
        frameLayout.setVisibility(8);
        tVar.E3().setOnClickListener(null);
        MMSwitchBtn mMSwitchBtn = tVar.f121966m;
        if (mMSwitchBtn == null) {
            kotlin.jvm.internal.o.o("switchBtn");
            throw null;
        }
        boolean z16 = true;
        mMSwitchBtn.setEnabled(true);
        s01 s01Var = this.f121946e;
        if (s01Var.getInteger(4) != 0) {
            TextView textView = tVar.f121965i;
            if (textView == null) {
                kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                throw null;
            }
            textView.setText(tVar.getContext().getString(R.string.nen, new Integer(s01Var.getInteger(4))));
            TextView textView2 = tVar.f121965i;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                throw null;
            }
            textView2.setVisibility(0);
        } else {
            TextView textView3 = tVar.f121965i;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
                throw null;
            }
            textView3.setVisibility(8);
        }
        ArrayList arrayList = tVar.f121969p;
        arrayList.clear();
        arrayList.addAll(this.f121947f);
        if (arrayList.isEmpty()) {
            View view = tVar.f121963g;
            if (view == null) {
                kotlin.jvm.internal.o.o("nothingView");
                throw null;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/ui/promotion/FinderPromotionUserListUIC", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/promotion/FinderPromotionUserListUIC", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            FrameLayout frameLayout2 = tVar.f121961e;
            if (frameLayout2 == null) {
                kotlin.jvm.internal.o.o("loadingLayout");
                throw null;
            }
            frameLayout2.setVisibility(0);
            tVar.getRecyclerView().setVisibility(8);
            View view2 = tVar.f121962f;
            if (view2 == null) {
                kotlin.jvm.internal.o.o("loadingView");
                throw null;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/ui/promotion/FinderPromotionUserListUIC", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/ui/promotion/FinderPromotionUserListUIC", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            tVar.getRecyclerView().setVisibility(8);
            View viewE3 = tVar.E3();
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewE3, arrayList4.toArray(), "com/tencent/mm/plugin/finder/ui/promotion/FinderPromotionUserListUIC", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewE3.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewE3, "com/tencent/mm/plugin/finder/ui/promotion/FinderPromotionUserListUIC", "showNothingTips", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            int integer = s01Var.getInteger(4);
            int i18 = tVar.f121978y;
            if (integer < i18) {
                WxRecyclerView recyclerView = tVar.getRecyclerView();
                pg pgVarA = qg.a(a3.f181960a);
                System.nanoTime();
                if (!oj.y() && !oj.Q() && !oj.A()) {
                    z16 = false;
                }
                String str = z.f182616a;
                int i19 = pgVarA.f196354a;
                if (!z16 && i19 > (i16 = pgVarA.f196355b)) {
                    i19 = i16;
                }
                final int dimension = (int) ((i19 - tVar.getContext().getResources().getDimension(R.dimen.akp)) / i18);
                WxRecyclerAdapter wxRecyclerAdapter = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.ui.promotion.FinderPromotionUserListUIC$getAdapter$1
                    @Override // c75.s
                    public c75.r getItemConvert(int type) {
                        if (type == e.class.getName().hashCode()) {
                            return new g(dimension, tVar.f121971r);
                        }
                        j42.k.a(d05.o.TAG, type);
                        return new l2();
                    }
                }, arrayList, false);
                tVar.f121968o = wxRecyclerAdapter;
                recyclerView.setAdapter(wxRecyclerAdapter);
                WxRecyclerView recyclerView2 = tVar.getRecyclerView();
                final Activity context = tVar.getContext();
                recyclerView2.setLayoutManager(new LinearLayoutManager(context) { // from class: com.tencent.mm.plugin.finder.ui.promotion.FinderPromotionUserListUIC$requestInit$1$1$1$1
                    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                    /* renamed from: canScrollVertically */
                    public boolean getF116385r() {
                        return false;
                    }
                });
            } else {
                WxRecyclerView recyclerView3 = tVar.getRecyclerView();
                WxRecyclerAdapter wxRecyclerAdapter2 = new WxRecyclerAdapter(new c75.s() { // from class: com.tencent.mm.plugin.finder.ui.promotion.FinderPromotionUserListUIC$getAdapter$1
                    @Override // c75.s
                    public c75.r getItemConvert(int type) {
                        if (type == e.class.getName().hashCode()) {
                            return new g(i17, tVar.f121971r);
                        }
                        j42.k.a(d05.o.TAG, type);
                        return new l2();
                    }
                }, arrayList, false);
                tVar.f121968o = wxRecyclerAdapter2;
                recyclerView3.setAdapter(wxRecyclerAdapter2);
                tVar.getRecyclerView().setLayoutManager(new GridLayoutManager(tVar.getContext(), i18));
            }
            WxRecyclerAdapter wxRecyclerAdapter3 = tVar.f121968o;
            if (wxRecyclerAdapter3 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            wxRecyclerAdapter3.notifyDataSetChanged();
            t.C3(tVar);
        }
        return f0.f319900a;
    }
}

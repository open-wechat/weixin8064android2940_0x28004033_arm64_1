package com.tencent.mm.plugin.finder.search;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import wq4.al2;

/* loaded from: classes2.dex */
public final class o0 extends s65.o3 {

    /* renamed from: a */
    public final /* synthetic */ FinderFansSearchUI f118357a;

    public o0(FinderFansSearchUI finderFansSearchUI) {
        this.f118357a = finderFansSearchUI;
    }

    @Override // s65.o3
    public void b(int i16) {
        View viewFindViewById;
        TextView textView;
        TextView textView2;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderFansSearchUI", "onLoadMoreBegin", null);
        FinderFansSearchUI finderFansSearchUI = this.f118357a;
        String str = finderFansSearchUI.f118086r;
        if (str != null) {
            if (finderFansSearchUI.f118088t != 1) {
                RefreshLoadMoreLayout refreshLoadMoreLayout = finderFansSearchUI.f118093y;
                if (refreshLoadMoreLayout == null) {
                    kotlin.jvm.internal.o.o("rlLayout");
                    throw null;
                }
                View f200111x = refreshLoadMoreLayout.getF200111x();
                if (f200111x != null && (textView = (TextView) f200111x.findViewById(R.id.ili)) != null) {
                    textView.setText(R.string.el3);
                }
                RefreshLoadMoreLayout refreshLoadMoreLayout2 = finderFansSearchUI.f118093y;
                if (refreshLoadMoreLayout2 == null) {
                    kotlin.jvm.internal.o.o("rlLayout");
                    throw null;
                }
                View f200111x2 = refreshLoadMoreLayout2.getF200111x();
                TextView textView3 = f200111x2 != null ? (TextView) f200111x2.findViewById(R.id.ili) : null;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
                RefreshLoadMoreLayout refreshLoadMoreLayout3 = finderFansSearchUI.f118093y;
                if (refreshLoadMoreLayout3 == null) {
                    kotlin.jvm.internal.o.o("rlLayout");
                    throw null;
                }
                View f200111x3 = refreshLoadMoreLayout3.getF200111x();
                viewFindViewById = f200111x3 != null ? f200111x3.findViewById(R.id.ilg) : null;
                if (viewFindViewById == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                View view = viewFindViewById;
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderFansSearchUI$initContentView$2", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/search/FinderFansSearchUI$initContentView$2", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (finderFansSearchUI.G) {
                bv4.m mVarC = bv4.n0.c(ap.i.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                String query = finderFansSearchUI.f118086r;
                com.tencent.mm.protobuf.g gVar = finderFansSearchUI.f118087s;
                AppCompatActivity context = finderFansSearchUI.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                al2 al2VarD = np2.c.d(context);
                l0 l0Var = new l0(finderFansSearchUI);
                n0 n0Var = new n0(finderFansSearchUI);
                kotlin.jvm.internal.o.g(query, "query");
                zo.m mVar = new zo.m(query, gVar, al2VarD);
                mVar.j().i(new ap.r(l0Var, n0Var));
                finderFansSearchUI.H = mVar;
            } else {
                com.tencent.mm.protobuf.g gVar2 = finderFansSearchUI.f118087s;
                AppCompatActivity context2 = finderFansSearchUI.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                finderFansSearchUI.C = new g32.a5(str, gVar2, np2.c.d(context2));
                rg0.j1.d().g(finderFansSearchUI.C);
                rg0.j1.d().a(6665, finderFansSearchUI);
            }
            RefreshLoadMoreLayout refreshLoadMoreLayout4 = finderFansSearchUI.f118093y;
            if (refreshLoadMoreLayout4 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            View f200111x4 = refreshLoadMoreLayout4.getF200111x();
            if (f200111x4 != null && (textView2 = (TextView) f200111x4.findViewById(R.id.ili)) != null) {
                textView2.setText(R.string.el1);
            }
            RefreshLoadMoreLayout refreshLoadMoreLayout5 = finderFansSearchUI.f118093y;
            if (refreshLoadMoreLayout5 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            View f200111x5 = refreshLoadMoreLayout5.getF200111x();
            TextView textView4 = f200111x5 != null ? (TextView) f200111x5.findViewById(R.id.ili) : null;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            RefreshLoadMoreLayout refreshLoadMoreLayout6 = finderFansSearchUI.f118093y;
            if (refreshLoadMoreLayout6 == null) {
                kotlin.jvm.internal.o.o("rlLayout");
                throw null;
            }
            View f200111x6 = refreshLoadMoreLayout6.getF200111x();
            viewFindViewById = f200111x6 != null ? f200111x6.findViewById(R.id.ilg) : null;
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            View view2 = viewFindViewById;
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderFansSearchUI$initContentView$2", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/search/FinderFansSearchUI$initContentView$2", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}

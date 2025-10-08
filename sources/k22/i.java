package k22;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.accessibility.base.MapExpandKt;
import com.tencent.mm.plugin.finder.feed.RoundLinearLayout;
import com.tencent.mm.plugin.finder.feed.m10;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import oh5.f0;
import wq4.ix4;

/* loaded from: classes2.dex */
public final class i extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final Intent f285825e;

    public i(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        this.f285825e = intent;
    }

    @Override // c75.r
    public int e() {
        return R.layout.dll;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        Button button;
        l22.b item = (l22.b) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View viewN = holder.n(R.id.qve);
        if (viewN != null) {
            ix4 ix4Var = item.f295298d;
            f0 f0Var = null;
            if (ix4Var != null) {
                String string = ix4Var.getString(0);
                if (string == null || string.length() == 0) {
                    View viewFindViewById = viewN.findViewById(R.id.qt_);
                    if (viewFindViewById != null) {
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(8);
                        Collections.reverse(arrayList);
                        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/convert/FinderGroupBuyConvert", "bindGroupBuyItem", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/PoiGroupBuyCoupon;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderGroupBuyConvert", "bindGroupBuyItem", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/PoiGroupBuyCoupon;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    }
                } else {
                    TextView textView = (TextView) viewN.findViewById(R.id.qtb);
                    if (textView != null) {
                        textView.setText(ix4Var.getString(0));
                    }
                }
                TextView textView2 = (TextView) viewN.findViewById(R.id.qta);
                if (textView2 != null) {
                    h12.f.f257991a.k(textView2, 14.0f, false);
                    x90.x xVar = (x90.x) n0.c(x90.x.class);
                    Context context = viewN.getContext();
                    String string2 = ix4Var.getString(1);
                    ((w90.e) xVar).getClass();
                    textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string2));
                }
                View viewFindViewById2 = viewN.findViewById(R.id.qth);
                if (viewFindViewById2 != null) {
                    n(viewFindViewById2, ix4Var.getList(2).size() >= 1 ? (String) ix4Var.getList(2).get(0) : null);
                }
                View viewFindViewById3 = viewN.findViewById(R.id.qti);
                if (viewFindViewById3 != null) {
                    n(viewFindViewById3, ix4Var.getList(2).size() >= 2 ? (String) ix4Var.getList(2).get(1) : null);
                }
                View viewFindViewById4 = viewN.findViewById(R.id.qtj);
                if (viewFindViewById4 != null) {
                    n(viewFindViewById4, ix4Var.getList(2).size() >= 3 ? (String) ix4Var.getList(2).get(2) : null);
                }
                TextView textView3 = (TextView) viewN.findViewById(R.id.qtg);
                if (textView3 != null) {
                    textView3.setText(ix4Var.getString(3));
                }
                TextView textView4 = (TextView) viewN.findViewById(R.id.qtf);
                if (textView4 != null) {
                    textView4.setText(ix4Var.getString(4));
                }
                TextView textView5 = (TextView) viewN.findViewById(R.id.qtc);
                if (textView5 != null) {
                    textView5.setText(ix4Var.getString(5));
                }
                p1 p1Var = p1.f319052a;
                gj0.c cVarB = p1Var.e().b(new z3(ix4Var.getString(6), f40.f119622f), p1Var.h(o1.f319036r));
                View viewFindViewById5 = viewN.findViewById(R.id.qvc);
                kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
                cVarB.c((ImageView) viewFindViewById5);
                FinderJumpInfo finderJumpInfo = (FinderJumpInfo) ix4Var.getCustom(9);
                if (finderJumpInfo != null && (button = (Button) viewN.findViewById(R.id.qt8)) != null) {
                    button.setOnClickListener(new e(finderJumpInfo, viewN, this));
                }
                FinderJumpInfo finderJumpInfo2 = (FinderJumpInfo) ix4Var.getCustom(7);
                if (finderJumpInfo2 != null) {
                    viewN.setOnClickListener(new g(finderJumpInfo2, viewN, this));
                    f0Var = f0.f319900a;
                }
            }
            if (f0Var == null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/activity/poi/convert/FinderGroupBuyConvert", "bindGroupBuyItem", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/PoiGroupBuyCoupon;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewN, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderGroupBuyConvert", "bindGroupBuyItem", "(Landroid/view/View;Lcom/tencent/mm/protocal/protobuf/PoiGroupBuyCoupon;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        RoundLinearLayout roundLinearLayout = (RoundLinearLayout) holder.n(R.id.qvd);
        Context context = holder.f20431e;
        if (roundLinearLayout != null) {
            float dimension = context.getResources().getDimension(R.dimen.f36464bn);
            roundLinearLayout.setCornerRadius(new m10(dimension, dimension, dimension, dimension));
        }
        RelativeLayout relativeLayout = (RelativeLayout) holder.n(R.id.qve);
        if (relativeLayout != null) {
            relativeLayout.getLayoutParams().height = is4.a.a(context, 120.0f);
        }
        ImageView imageView = (ImageView) holder.n(R.id.qvc);
        if (imageView != null) {
            imageView.getLayoutParams().height = is4.a.a(context, 100.0f);
            imageView.getLayoutParams().width = is4.a.a(context, 100.0f);
        }
        Button button = (Button) holder.n(R.id.qt8);
        if (button != null) {
            button.getLayoutParams().width = is4.a.a(button.getContext(), 80.0f);
            button.setBackground(context.getResources().getDrawable(R.drawable.f38456ju));
            h12.f.f257991a.k(button, 15.0f, false);
        }
    }

    public final void n(View view, String str) {
        f0 f0Var;
        if (str != null) {
            MapExpandKt.visitChild(view, new h(str));
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/convert/FinderGroupBuyConvert", "bindItemTag", "(Landroid/view/View;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderGroupBuyConvert", "bindItemTag", "(Landroid/view/View;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}

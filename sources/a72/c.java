package a72;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import com.tencent.mm.wallet_core.ui.r1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import ld2.n1;
import ld2.o1;
import pb0.s3;
import ph5.c0;
import ph5.d0;
import ph5.n0;
import qb0.g0;
import wq4.aa1;
import wq4.ep1;
import wq4.ts1;
import wq4.us1;
import wq4.vs1;
import wq4.y91;

/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f1474a = new c();

    public final n1 a(int i16) {
        List listI = i16 != 1 ? i16 != 2 ? (i16 == 3 || i16 != 6) ? c0.i("#D5AB71", "#F9E5B8", "#CC9C59") : c0.i("#D5AB71", "#F9E5B8", "#CC9C59") : c0.i("#B19696", "#FFF2F2", "#966D6D") : c0.i("#DE7E6C", "#FFC7BA", "#B84836");
        ArrayList arrayList = new ArrayList(d0.q(listI, 10));
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(Color.parseColor((String) it.next())));
        }
        return new n1(n0.P0(arrayList), new float[]{0.0f, 0.6f, 1.0f});
    }

    public final void b(List pageItems, ViewGroup parent, boolean z16, di5.a aVar) throws Resources.NotFoundException {
        String string;
        y91 y91Var;
        String string2;
        vs1 vs1Var;
        o.g(pageItems, "pageItems");
        o.g(parent, "parent");
        parent.removeAllViews();
        Iterator it = pageItems.iterator();
        while (it.hasNext()) {
            aa1 aa1Var = (aa1) it.next();
            int integer = aa1Var.getInteger(0);
            int i16 = R.id.scd;
            int i17 = R.id.scc;
            int i18 = R.id.scf;
            int i19 = R.layout.e3o;
            c cVar = f1474a;
            if (integer == 1) {
                us1 us1Var = (us1) aa1Var.getCustom(1);
                LinkedList list = (us1Var == null || (vs1Var = (vs1) us1Var.getCustom(0)) == null) ? null : vs1Var.getList(0);
                if (list != null) {
                    boolean z17 = !z16 && list.size() > 1;
                    Iterator it5 = list.iterator();
                    while (it5.hasNext()) {
                        ts1 ts1Var = (ts1) it5.next();
                        View viewInflate = ad.b(parent.getContext()).inflate(i19, parent, false);
                        TextView textView = (TextView) viewInflate.findViewById(i18);
                        TextView textView2 = (TextView) viewInflate.findViewById(i17);
                        TextView textView3 = (TextView) viewInflate.findViewById(i16);
                        View viewFindViewById = viewInflate.findViewById(R.id.sce);
                        if (z17) {
                            String string3 = parent.getContext().getResources().getString(R.string.f47347nh1);
                            o.f(string3, "getString(...)");
                            string2 = String.format(string3, Arrays.copyOf(new Object[]{Integer.valueOf(list.size())}, 1));
                            o.f(string2, "format(...)");
                        } else {
                            string2 = parent.getContext().getResources().getString(R.string.f47348nh2);
                        }
                        textView.setText(string2);
                        textView2.setText(ts1Var.getString(1));
                        textView3.setText(parent.getContext().getResources().getString(R.string.f47346nh0));
                        textView3.setVisibility(z17 ? 0 : 8);
                        int i26 = z17 ? 0 : 8;
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(i26));
                        Collections.reverse(arrayList);
                        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/anchormilestoneshare/util/FinderLiveAnchorMilestoneUIUtil", "insertMilestoneCards", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveAnchorClosePageItem;Landroid/view/ViewGroup;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/controller/anchormilestoneshare/util/FinderLiveAnchorMilestoneUIUtil", "insertMilestoneCards", "(Lcom/tencent/mm/protocal/protobuf/FinderLiveAnchorClosePageItem;Landroid/view/ViewGroup;ZLkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                        textView.setTextColor(parent.getContext().getResources().getColor(R.color.BW_F_Alpha_0_8));
                        textView.post(new o1(cVar.a(ts1Var.getInteger(0)), textView));
                        textView2.post(new o1(cVar.a(ts1Var.getInteger(0)), textView2));
                        parent.addView(viewInflate);
                        if (z17) {
                            textView3.setOnClickListener(new b(aVar));
                            break;
                        }
                        i16 = R.id.scd;
                        i17 = R.id.scc;
                        i18 = R.id.scf;
                        i19 = R.layout.e3o;
                    }
                }
            } else if (integer == 2) {
                ep1 ep1Var = (ep1) aa1Var.getCustom(2);
                if (ep1Var != null && (string = ep1Var.getString(0)) != null) {
                    View viewInflate2 = ad.b(parent.getContext()).inflate(R.layout.e3o, parent, false);
                    TextView textView4 = (TextView) viewInflate2.findViewById(R.id.scf);
                    TextView textView5 = (TextView) viewInflate2.findViewById(R.id.scc);
                    textView4.setText(parent.getContext().getResources().getString(R.string.ngz));
                    textView5.setText(string);
                    textView4.setTextColor(parent.getContext().getResources().getColor(R.color.BW_F_Alpha_0_8));
                    textView4.post(new o1(cVar.a(3), textView4));
                    textView5.post(new o1(cVar.a(3), textView5));
                    parent.addView(viewInflate2);
                }
            } else if (integer == 3 && (y91Var = (y91) aa1Var.getCustom(3)) != null && y91Var.getString(0) != null && y91Var.getString(1) != null) {
                View viewInflate3 = ad.b(parent.getContext()).inflate(R.layout.e3o, parent, false);
                TextView textView6 = (TextView) viewInflate3.findViewById(R.id.scf);
                TextView textView7 = (TextView) viewInflate3.findViewById(R.id.scc);
                TextView textView8 = (TextView) viewInflate3.findViewById(R.id.scd);
                textView6.setText(y91Var.getString(0));
                textView7.setText(y91Var.getString(1));
                String string4 = y91Var.getString(2);
                if (string4 == null) {
                    string4 = "";
                }
                textView8.setText(string4);
                textView8.setVisibility(y91Var.getString(2) == null ? 8 : 0);
                if (y91Var.getBoolean(3)) {
                    textView7.post(new o1(cVar.a(3), textView7));
                }
                if (y91Var.getInteger(4) == 2) {
                    g0 g0Var = (g0) bv4.n0.c(g0.class);
                    Context context = parent.getContext();
                    ((s3) g0Var).getClass();
                    textView7.setTypeface(r1.H(context, 4));
                }
                parent.addView(viewInflate3);
            }
        }
    }
}

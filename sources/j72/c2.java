package j72;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import org.json.JSONException;
import wq4.o00;
import y62.fl;
import zd2.n4;
import zd2.r4;

/* loaded from: classes3.dex */
public final class c2 {

    /* renamed from: a */
    public final View f278131a;

    /* renamed from: b */
    public final fl f278132b;

    /* renamed from: c */
    public final String f278133c;

    /* renamed from: d */
    public boolean f278134d;

    /* renamed from: e */
    public final ArrayList f278135e;

    /* renamed from: f */
    public WxRecyclerView f278136f;

    /* renamed from: g */
    public boolean f278137g;

    /* renamed from: h */
    public di5.r f278138h;

    /* renamed from: i */
    public di5.q f278139i;

    public c2(View root, fl controller) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f278131a = root;
        this.f278132b = controller;
        this.f278133c = "Finder.MileStoneVoteWidget";
        this.f278135e = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(j72.c2 r22, j72.d2 r23, java.lang.String r24, android.widget.TextView r25, java.lang.String r26, android.view.View r27, kotlin.coroutines.Continuation r28) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j72.c2.a(j72.c2, j72.d2, java.lang.String, android.widget.TextView, java.lang.String, android.view.View, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b(n4 n4Var, View view, TextView textView) {
        boolean z16;
        Object next;
        if (n4Var == null) {
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneVoteWidget", "refreshCountDownText", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveMilestoneLotterySlice$MilestoneLotteryInfoWrapper;Landroid/view/View;Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneVoteWidget", "refreshCountDownText", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveMilestoneLotterySlice$MilestoneLotteryInfoWrapper;Landroid/view/View;Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        Iterator it = this.f278135e.iterator();
        while (true) {
            z16 = true;
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((d2) next).f278147d.getInteger(2) > 0) {
                    break;
                }
            }
        }
        boolean z17 = next != null;
        int i16 = n4Var.f443956b;
        if (!(1 <= i16 && i16 < 60) && !z17) {
            z16 = false;
        }
        m2.j(this.f278133c, "refreshVoteCountDownText selfVoted:" + z17 + ", showCountDown:" + z16 + ", data.localRemainTime:" + n4Var.f443956b, null);
        TextView textView2 = view != null ? (TextView) view.findViewById(R.id.p8v) : null;
        int i17 = n4Var.f443956b;
        View view2 = this.f278131a;
        if (i17 <= 0 && z17) {
            if (textView != null) {
                textView.setText("");
            }
            if (textView2 == null) {
                return;
            }
            textView2.setText(view2.getContext().getString(R.string.dpn));
            return;
        }
        if (!z16) {
            if (view == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneVoteWidget", "refreshCountDownText", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveMilestoneLotterySlice$MilestoneLotteryInfoWrapper;Landroid/view/View;Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneVoteWidget", "refreshCountDownText", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveMilestoneLotterySlice$MilestoneLotteryInfoWrapper;Landroid/view/View;Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (view != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneVoteWidget", "refreshCountDownText", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveMilestoneLotterySlice$MilestoneLotteryInfoWrapper;Landroid/view/View;Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneVoteWidget", "refreshCountDownText", "(Lcom/tencent/mm/plugin/finder/live/viewmodel/data/business/LiveMilestoneLotterySlice$MilestoneLotteryInfoWrapper;Landroid/view/View;Landroid/widget/TextView;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        String strA = xi0.l.a(xi0.m.f423963a, n4Var.f443956b, ":", false, false, false, 24, null);
        if (textView != null) {
            textView.setText(strA);
        }
        if (textView2 == null) {
            return;
        }
        textView2.setText(view2.getContext().getString(R.string.dpr));
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(java.lang.String r26, boolean r27, kotlin.coroutines.Continuation r28) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 862
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j72.c2.c(java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void d(String str, TextView textView, View view, String str2, boolean z16) throws JSONException {
        Object next;
        Object next2;
        boolean z17;
        boolean z18;
        String str3;
        WxRecyclerView wxRecyclerView;
        androidx.recyclerview.widget.c2 adapter;
        String str4;
        ArrayList<d2> arrayList = this.f278135e;
        Iterator it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((d2) next).f278147d.getInteger(2) > 0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        boolean z19 = next != null;
        Iterator it5 = arrayList.iterator();
        while (true) {
            if (it5.hasNext()) {
                next2 = it5.next();
                if (((d2) next2).f278148e) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        boolean z26 = next2 != null;
        n4 n4VarC3 = ((r4) this.f278132b.business(r4.class)).C3();
        boolean z27 = (n4VarC3 != null ? n4VarC3.f443955a : 1) == 1;
        String str5 = this.f278133c;
        m2.j(str5, "refreshVoteState selfVoted:" + z19 + ", hasSelected:" + z26 + ", isRunning:" + z27, null);
        if (z19) {
            textView.setVisibility(8);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            String str6 = str5;
            z17 = z27;
            z18 = false;
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneVoteWidget", "refreshVoteState", "(Ljava/lang/String;Landroid/widget/TextView;Landroid/view/View;Ljava/lang/String;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneVoteWidget", "refreshVoteState", "(Ljava/lang/String;Landroid/widget/TextView;Landroid/view/View;Ljava/lang/String;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            long integer = 0;
            for (d2 d2Var : arrayList) {
                d2Var.f278149f = true;
                boolean z28 = d2Var.f278148e;
                o00 o00Var = d2Var.f278147d;
                if (!z28 || o00Var.getInteger(3) >= 1) {
                    str4 = str6;
                } else {
                    str4 = str6;
                    m2.j(str4, "refreshVoteState " + d2Var.f278151h + " modify select_count to 1", null);
                    o00Var.set(3, 1);
                }
                integer += o00Var.getInteger(3);
                str6 = str4;
            }
            String str7 = str6;
            Iterator it6 = arrayList.iterator();
            while (it6.hasNext()) {
                ((d2) it6.next()).f278150g = integer;
            }
            m2.j(str7, "refreshVoteState totalCount:" + integer, null);
            str3 = str7;
        } else {
            z17 = z27;
            z18 = false;
            textView.setVisibility(0);
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            str3 = str5;
            ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneVoteWidget", "refreshVoteState", "(Ljava/lang/String;Landroid/widget/TextView;Landroid/view/View;Ljava/lang/String;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneVoteWidget", "refreshVoteState", "(Ljava/lang/String;Landroid/widget/TextView;Landroid/view/View;Ljava/lang/String;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            Iterator it7 = arrayList.iterator();
            while (it7.hasNext()) {
                ((d2) it7.next()).f278149f = false;
            }
            View view2 = this.f278131a;
            if (z17) {
                if (z16) {
                    t.f278342a.e(str, 7, (28 & 4) != 0 ? null : null, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : null);
                }
                textView.setText(view2.getContext().getString(R.string.dry));
                if (z26) {
                    boolean zD = ld2.d2.d(textView, 9, 8);
                    boolean zE = ld2.d2.e(textView, 8);
                    if (!zD || !zE) {
                        textView.setBackgroundResource(R.drawable.a50);
                        textView.setTextColor(view2.getContext().getResources().getColor(R.color.an));
                    }
                } else {
                    boolean zD2 = ld2.d2.d(textView, 7, 8);
                    boolean zE2 = ld2.d2.e(textView, 6);
                    if (!zD2 || !zE2) {
                        textView.setBackgroundResource(R.drawable.a51);
                        textView.setTextColor(view2.getContext().getResources().getColor(R.color.aeu));
                    }
                }
            } else {
                textView.setText(view2.getContext().getString(R.string.dqc));
                boolean zD3 = ld2.d2.d(textView, 7, 8);
                boolean zE3 = ld2.d2.e(textView, 6);
                if (!zD3 || !zE3) {
                    textView.setBackgroundResource(R.drawable.a51);
                    textView.setTextColor(view2.getContext().getResources().getColor(R.color.aeu));
                }
            }
        }
        String str8 = str3;
        m2.j(str8, "refresh onChoiceClickListener, lotteryId:" + str + ", voteId:" + str2, null);
        boolean z29 = z19;
        boolean z36 = z18;
        this.f278138h = new x1(this, str, textView, view, str2);
        if (z29 || !z17) {
            this.f278137g = z36;
            textView.setOnClickListener(y1.f278419d);
        } else {
            this.f278137g = true;
        }
        m2.j(str8, "refresh enableChoiceClick:" + this.f278137g, null);
        if (!z16 || (wxRecyclerView = this.f278136f) == null || (adapter = wxRecyclerView.getAdapter()) == null) {
            return;
        }
        adapter.notifyDataSetChanged();
    }
}

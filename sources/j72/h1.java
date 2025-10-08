package j72;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import wq4.hb4;

/* loaded from: classes3.dex */
public final class h1 extends c75.q0 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ o1 f278215h;

    public h1(o1 o1Var) {
        this.f278215h = o1Var;
    }

    @Override // c75.q0
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public void w(w0 holder, int i16, List payloads) throws JSONException {
        TextView textView;
        o1 o1Var;
        int i17;
        String str;
        TextView textView2;
        View view;
        TextView textView3;
        boolean z16;
        TextView textView4;
        View view2;
        TextView textView5;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        TextView textView6 = holder.f278382e;
        if (textView6 != null) {
            ld2.d2.e(textView6, 3);
        }
        TextView textView7 = holder.f278383f;
        if (textView7 != null) {
            ld2.d2.e(textView7, 3);
        }
        TextView textView8 = holder.f278384g;
        if (textView8 != null) {
            ld2.d2.e(textView8, 4);
        }
        TextView textView9 = holder.f278386i;
        if (textView9 != null) {
            ld2.d2.e(textView9, 3);
        }
        if (textView9 != null) {
            ld2.d2.d(textView9, 7, 5);
        }
        TextView textView10 = holder.f278387m;
        if (textView10 != null) {
            ld2.d2.e(textView10, 3);
        }
        TextView textView11 = holder.f278391q;
        if (textView11 != null) {
            ld2.d2.e(textView11, 8);
        }
        if (textView11 != null) {
            ld2.d2.d(textView11, 9, 5);
        }
        TextView textView12 = holder.f278389o;
        if (textView12 != null) {
            ld2.d2.e(textView12, 4);
        }
        WeImageView weImageView = holder.f278390p;
        if (weImageView != null) {
            ld2.d2.c(weImageView, 4);
        }
        View view3 = holder.f278395u;
        if (view3 != null) {
            ld2.d2.f(view3, 6, 0);
        }
        o1 o1Var2 = this.f278215h;
        hb4 hb4Var = (hb4) ph5.n0.Y(o1Var2.f278292e, i16);
        ArrayList arrayList = o1Var2.f278292e;
        String str8 = o1Var2.f278290c;
        if (hb4Var == null) {
            View view4 = holder.itemView;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            textView = textView12;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            m2.e(str8, "_onBindViewHolder position:" + i16 + " data empty, dataList size:" + arrayList.size(), null);
            o1Var = o1Var2;
        } else {
            textView = textView12;
            View view5 = holder.itemView;
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            o1Var = o1Var2;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(view5, arrayList3.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view5.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view5, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        StringBuilder sb6 = new StringBuilder("bind position:");
        sb6.append(i16);
        sb6.append(", time:");
        sb6.append(hb4Var != null ? hb4Var.f400709f : null);
        sb6.append(", title:");
        sb6.append(hb4Var != null ? hb4Var.f400707d : null);
        sb6.append("sub_title:");
        sb6.append(hb4Var != null ? hb4Var.f400708e : null);
        sb6.append("status:");
        sb6.append(hb4Var != null ? Integer.valueOf(hb4Var.f400710g) : null);
        sb6.append(", isAttend:");
        sb6.append(hb4Var != null ? Integer.valueOf(hb4Var.f400714n) : null);
        sb6.append(", isReserved:");
        sb6.append(hb4Var != null ? Integer.valueOf(hb4Var.f400712i) : null);
        m2.j(str8, sb6.toString(), null);
        if (textView6 != null) {
            if (hb4Var == null || (str7 = hb4Var.f400709f) == null) {
                str7 = "";
            }
            textView6.setText(str7);
        }
        if (textView7 != null) {
            if (hb4Var == null || (str6 = hb4Var.f400707d) == null) {
                str6 = "";
            }
            textView7.setText(str6);
        }
        if (textView8 != null) {
            if (hb4Var == null || (str5 = hb4Var.f400708e) == null) {
                str5 = "";
            }
            textView8.setText(str5);
        }
        View view6 = holder.f278385h;
        if (view6 != null) {
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(view6, arrayList4.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (textView9 == null) {
            i17 = 8;
        } else {
            i17 = 8;
            textView9.setVisibility(8);
        }
        if (textView10 != null) {
            textView10.setVisibility(i17);
        }
        if (textView11 != null) {
            textView11.setVisibility(i17);
        }
        View view7 = holder.f278388n;
        if (view7 == null) {
            str = "";
        } else {
            ArrayList arrayList5 = new ArrayList();
            str = "";
            arrayList5.add(Integer.valueOf(i17));
            Collections.reverse(arrayList5);
            ie0.a.d(view7, arrayList5.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        boolean z17 = (hb4Var != null ? hb4Var.f400714n : 0) > 0;
        boolean z18 = (hb4Var != null ? hb4Var.f400712i : 0) > 0;
        View view8 = holder.f278392r;
        if (view8 == null) {
            textView2 = textView8;
        } else {
            ArrayList arrayList6 = new ArrayList();
            textView2 = textView8;
            arrayList6.add(8);
            Collections.reverse(arrayList6);
            ie0.a.d(view8, arrayList6.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view8.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view8, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view9 = holder.f278394t;
        if (view9 == null) {
            view = view8;
        } else {
            ArrayList arrayList7 = new ArrayList();
            view = view8;
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(view9, arrayList7.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view9.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view9, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view10 = holder.f278393s;
        if (view10 == null) {
            textView3 = textView7;
        } else {
            ArrayList arrayList8 = new ArrayList();
            textView3 = textView7;
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(view10, arrayList8.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view10.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view10, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (i16 != arrayList.size() - 1) {
            z16 = z17;
            textView4 = textView11;
            view2 = view;
            if (view3 != null) {
                ArrayList arrayList9 = new ArrayList();
                arrayList9.add(0);
                Collections.reverse(arrayList9);
                ie0.a.d(view3, arrayList9.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList9.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else if (view3 == null) {
            z16 = z17;
            textView4 = textView11;
            view2 = view;
        } else {
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(8);
            Collections.reverse(arrayList10);
            textView4 = textView11;
            view2 = view;
            z16 = z17;
            ie0.a.d(view3, arrayList10.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        int i18 = hb4Var != null ? hb4Var.f400710g : 0;
        t tVar = t.f278342a;
        o1 o1Var3 = o1Var;
        View view11 = o1Var3.f278288a;
        if (i18 == 2) {
            TextView textView13 = textView;
            if (view9 != null) {
                ArrayList arrayList11 = new ArrayList();
                arrayList11.add(0);
                Collections.reverse(arrayList11);
                ie0.a.d(view9, arrayList11.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view9.setVisibility(((Integer) arrayList11.get(0)).intValue());
                ie0.a.f(view9, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (z16) {
                if (textView13 != null) {
                    textView13.setText(view11.getContext().getString(R.string.dr7));
                }
                if (view7 != null) {
                    ArrayList arrayList12 = new ArrayList();
                    arrayList12.add(0);
                    Collections.reverse(arrayList12);
                    ie0.a.d(view7, arrayList12.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view7.setVisibility(((Integer) arrayList12.get(0)).intValue());
                    ie0.a.f(view7, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                if (view7 != null) {
                    view7.setOnClickListener(new z0(o1Var3, holder, hb4Var));
                }
            } else {
                tVar.e((hb4Var == null || (str2 = hb4Var.f400713m) == null) ? str : str2, 24, (28 & 4) != 0 ? null : null, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : null);
                if (textView4 == null) {
                    textView5 = textView4;
                } else {
                    textView5 = textView4;
                    textView5.setVisibility(0);
                }
                if (textView5 != null) {
                    textView5.setOnClickListener(new b1(hb4Var, o1Var3, holder));
                }
            }
            if (textView3 != null) {
                ld2.d2.e(textView3, 9);
            }
            if (textView2 != null) {
                ld2.d2.e(textView2, 10);
                return;
            }
            return;
        }
        if (i18 == 3) {
            if (view10 != null) {
                ArrayList arrayList13 = new ArrayList();
                arrayList13.add(0);
                Collections.reverse(arrayList13);
                ie0.a.d(view10, arrayList13.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view10.setVisibility(((Integer) arrayList13.get(0)).intValue());
                ie0.a.f(view10, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            if (z18) {
                if (textView10 == null) {
                    return;
                }
                textView10.setVisibility(0);
                return;
            } else {
                tVar.e((hb4Var == null || (str4 = hb4Var.f400713m) == null) ? str : str4, 22, (28 & 4) != 0 ? null : null, (28 & 8) != 0 ? null : (hb4Var == null || (str3 = hb4Var.f400711h) == null) ? str : str3, (28 & 16) != 0 ? null : null);
                if (textView9 != null) {
                    textView9.setVisibility(0);
                }
                if (textView9 != null) {
                    textView9.setOnClickListener(new d1(hb4Var, holder, o1Var3));
                    return;
                }
                return;
            }
        }
        if (i18 != 4) {
            StringBuilder sb7 = new StringBuilder();
            sb7.append(i16);
            sb7.append(" button_status Unknown:");
            sb7.append(hb4Var != null ? Integer.valueOf(hb4Var.f400710g) : null);
            m2.e(str8, sb7.toString(), null);
            if (view6 == null) {
                return;
            }
            ArrayList arrayList14 = new ArrayList();
            arrayList14.add(8);
            Collections.reverse(arrayList14);
            ie0.a.d(view6, arrayList14.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view6.setVisibility(((Integer) arrayList14.get(0)).intValue());
            ie0.a.f(view6, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (view2 != null) {
            ArrayList arrayList15 = new ArrayList();
            arrayList15.add(0);
            Collections.reverse(arrayList15);
            ie0.a.d(view2, arrayList15.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList15.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (textView != null) {
            textView.setText(view11.getContext().getString(R.string.dqb));
        }
        if (view7 != null) {
            ArrayList arrayList16 = new ArrayList();
            arrayList16.add(0);
            Collections.reverse(arrayList16);
            ie0.a.d(view7, arrayList16.toArray(), "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view7.setVisibility(((Integer) arrayList16.get(0)).intValue());
            ie0.a.f(view7, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$initViews$2$1", "_onBindViewHolder", "(Lcom/tencent/mm/plugin/finder/live/controller/milestonelottery/MileStoneMainWidget$LotteryItemHolder;ILjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (view7 != null) {
            view7.setOnClickListener(new g1(o1Var3, hb4Var));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f278215h.f278292e.size();
    }

    @Override // c75.q0
    public void v(c75.r0 r0Var, int i16) throws JSONException {
        w0 holder = (w0) r0Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        w(holder, i16, new ArrayList());
    }

    @Override // c75.q0
    public c75.r0 x(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.bra, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        w0 w0Var = new w0(viewInflate);
        TextView textView = w0Var.f278386i;
        if (textView != null) {
            sj.a(textView);
        }
        TextView textView2 = w0Var.f278387m;
        if (textView2 != null) {
            sj.a(textView2);
        }
        TextView textView3 = w0Var.f278389o;
        if (textView3 != null) {
            sj.a(textView3);
        }
        TextView textView4 = w0Var.f278391q;
        if (textView4 != null) {
            sj.a(textView4);
        }
        return w0Var;
    }
}

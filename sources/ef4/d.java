package ef4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import wq4.fy6;

/* loaded from: classes10.dex */
public final class d extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public ArrayList f220937d;

    /* renamed from: e */
    public int f220938e;

    /* renamed from: f */
    public boolean f220939f;

    /* renamed from: g */
    public long f220940g;

    /* renamed from: h */
    public AdapterView.OnItemClickListener f220941h;

    /* renamed from: i */
    public final /* synthetic */ s f220942i;

    public d(s sVar) {
        this.f220942i = sVar;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        ArrayList arrayList = this.f220937d;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        s sVar;
        a holder = (a) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        ArrayList arrayList = this.f220937d;
        if (arrayList != null) {
            int size = arrayList.size();
            s sVar2 = this.f220942i;
            if (i16 < size) {
                Object obj = arrayList.get(i16);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                fy6 fy6Var = (fy6) obj;
                boolean z16 = sVar2.f221083f;
                TextView textView = holder.f220889g;
                TextView textView2 = holder.f220888f;
                FragmentActivity fragmentActivity = sVar2.f221078a;
                if (z16) {
                    textView2.setTextColor(fragmentActivity.getResources().getColor(R.color.BW_100_Alpha_0_8));
                    textView.setTextColor(fragmentActivity.getResources().getColor(R.color.BW_100_Alpha_0_5));
                }
                boolean z17 = this.f220939f;
                WeImageView weImageView = holder.f220890h;
                if (z17 && i16 == 2) {
                    weImageView.setVisibility(8);
                    textView2.setTextSize(1, 17.0f);
                    String string = fragmentActivity.getString(R.string.l9r);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    sVar = sVar2;
                    String string2 = fragmentActivity.getString(R.string.l9o, String.valueOf(this.f220940g / 100));
                    kotlin.jvm.internal.o.f(string2, "getString(...)");
                    textView2.setText(string);
                    textView2.setContentDescription(string);
                    textView.setText(string2);
                    View view = holder.f220891i;
                    ArrayList arrayList2 = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList2.add(4);
                    Collections.reverse(arrayList2);
                    ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/BuyGoodsBottomDialog$RecycleViewAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/wallet/wecoin/ui/BuyGoodsBottomDialog$RecycleViewAdapter$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/wallet/wecoin/ui/BuyGoodsBottomDialog$RecycleViewAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/wallet/wecoin/ui/BuyGoodsBottomDialog$RecycleViewAdapter$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                } else {
                    sVar = sVar2;
                    weImageView.setVisibility(0);
                    textView2.setTextSize(1, 24.0f);
                    textView2.setText(String.valueOf(fy6Var.f399506e));
                    textView2.setContentDescription(fragmentActivity.getString(R.string.l99, String.valueOf(fy6Var.f399506e)));
                    String string3 = fragmentActivity.getString(R.string.l_1, String.valueOf(com.tencent.mm.wallet_core.ui.r1.i("" + fy6Var.f399507f, "100", 0, RoundingMode.CEILING).longValue()));
                    kotlin.jvm.internal.o.f(string3, "getString(...)");
                    textView.setText(string3);
                    fy6Var.f399509h = false;
                    View view2 = holder.f220891i;
                    ArrayList arrayList3 = new ArrayList();
                    ThreadLocal threadLocal2 = je0.c.f279565a;
                    arrayList3.add(4);
                    Collections.reverse(arrayList3);
                    ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/wallet/wecoin/ui/BuyGoodsBottomDialog$RecycleViewAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/wallet/wecoin/ui/BuyGoodsBottomDialog$RecycleViewAdapter$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/mm/plugin/wallet/wecoin/ui/BuyGoodsBottomDialog$RecycleViewAdapter", "onBindViewHolder", "(Lcom/tencent/mm/plugin/wallet/wecoin/ui/BuyGoodsBottomDialog$RecycleViewAdapter$ViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                View view3 = holder.f220886d;
                lq1.a.c(view3);
                lq1.a.h(view3, "pay_coin_view");
                oh5.l[] lVarArr = new oh5.l[7];
                String str = fy6Var.f399505d;
                lVarArr[0] = new oh5.l("product_id", str != null ? str : "");
                lVarArr[1] = new oh5.l("wecoin_count", Integer.valueOf(fy6Var.f399506e));
                lVarArr[2] = new oh5.l(oa.b.PRICE, Integer.valueOf(fy6Var.f399507f));
                lVarArr[3] = new oh5.l("discount_wecoin_count", Integer.valueOf(fy6Var.f399508g));
                lVarArr[4] = new oh5.l("new_user_discount", Boolean.valueOf(fy6Var.f399509h));
                lVarArr[5] = new oh5.l("coin_report_session_id", af4.r.f2940c);
                lVarArr[6] = new oh5.l("coin_business_id", Integer.valueOf(af4.r.f2938a));
                lq1.a.j(view3, ph5.c1.k(lVarArr));
                lq1.a.k(view3, 40, 25955);
            } else {
                sVar = sVar2;
            }
            s sVar3 = sVar;
            c cVar = new c(sVar3, this, holder);
            if (this.f220938e <= 0) {
                View view4 = sVar3.f221086i;
                if (view4 == null) {
                    kotlin.jvm.internal.o.o("mCustomView");
                    throw null;
                }
                if (view4.getWidth() <= 0) {
                    View view5 = sVar3.f221086i;
                    if (view5 != null) {
                        view5.post(new b(cVar));
                        return;
                    } else {
                        kotlin.jvm.internal.o.o("mCustomView");
                        throw null;
                    }
                }
            }
            cVar.invoke();
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f220942i.f221078a).inflate(R.layout.o9, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new a(this, viewInflate);
    }
}

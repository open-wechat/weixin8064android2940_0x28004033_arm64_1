package od2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.notice.NoticeCouponMiniInfoView;
import com.tencent.mm.ui.ad;
import java.util.LinkedList;
import wq4.rv1;
import wq4.ym2;

/* loaded from: classes.dex */
public final class p6 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f318463d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.l f318464e;

    /* renamed from: f, reason: collision with root package name */
    public LinkedList f318465f;

    public p6(di5.l lVar, di5.l lVar2) {
        this.f318463d = lVar;
        this.f318464e = lVar2;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        LinkedList linkedList = this.f318465f;
        if (linkedList != null) {
            return linkedList.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        TextView textView;
        oh5.f0 f0Var;
        l6 holder = (l6) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Context context = holder.itemView.getContext();
        LinkedList linkedList = this.f318465f;
        rv1 rv1Var = linkedList != null ? (rv1) linkedList.get(i16) : null;
        if (rv1Var != null) {
            holder.f318364d.setText(md2.j4.t(md2.j4.f304079a, rv1Var, R.string.e1u, false, false, false, 20, null));
            ym2 ym2VarA = md2.o.a(rv1Var);
            oh5.f0 f0Var2 = oh5.f0.f319900a;
            NoticeCouponMiniInfoView noticeCouponMiniInfoView = holder.f318366f;
            TextView textView2 = holder.f318365e;
            if (ym2VarA != null) {
                kotlin.jvm.internal.o.f(noticeCouponMiniInfoView, "<get-couponMiniInfoView>(...)");
                textView = textView2;
                NoticeCouponMiniInfoView.a(noticeCouponMiniInfoView, false, ym2VarA, false, false, false, 28, null);
                textView.setVisibility(8);
                f0Var = f0Var2;
            } else {
                textView = textView2;
                f0Var = null;
            }
            if (f0Var == null) {
                noticeCouponMiniInfoView.setVisibility(8);
                String string = rv1Var.getString(3);
                if (!(true ^ (string == null || string.length() == 0))) {
                    string = null;
                }
                if (string != null) {
                    textView.setVisibility(0);
                    textView.setText(rv1Var.getString(3));
                } else {
                    f0Var2 = null;
                }
                if (f0Var2 == null) {
                    textView.setVisibility(8);
                }
            }
            holder.f318367g.setText(context.getString(R.string.dyx, md2.k4.f304092a.T(rv1Var.getInteger(5), 4)));
            di5.l lVar = this.f318464e;
            if (lVar != null) {
                boolean zBooleanValue = ((Boolean) lVar.invoke(rv1Var.getString(4))).booleanValue();
                View view = holder.f318368h;
                TextView textView3 = holder.f318369i;
                if (zBooleanValue) {
                    textView3.setText(context.getString(R.string.dyw));
                    textView3.setTextColor(context.getResources().getColor(R.color.FG_2));
                    view.setOnClickListener(null);
                } else {
                    textView3.setText(context.getString(R.string.dyv));
                    textView3.setTextColor(context.getResources().getColor(R.color.FG_0));
                    view.setOnClickListener(new n6(this, rv1Var));
                }
            }
            holder.itemView.setOnClickListener(new o6(context, rv1Var));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.avp, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new l6(this, viewInflate);
    }
}

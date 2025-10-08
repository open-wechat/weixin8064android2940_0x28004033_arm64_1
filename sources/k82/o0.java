package k82;

import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import wq4.s56;

/* loaded from: classes3.dex */
public final class o0 extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f287218d;

    /* renamed from: e, reason: collision with root package name */
    public int f287219e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e1 f287220f;

    public o0(e1 e1Var, LinkedList data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f287220f = e1Var;
        this.f287218d = data;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f287218d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        l0 holder = (l0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f287218d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        s56 s56Var = (s56) obj;
        try {
            holder.f287193d.setBackground(new ColorDrawable(Color.parseColor(s56Var.getString(6))));
        } catch (Exception unused) {
            m2.j("GiftSkinSelectPanelWidget", "color:" + s56Var.getString(6) + " is not valid", null);
        }
        holder.itemView.setTag(R.id.f3a, Integer.valueOf(i16));
        int i17 = this.f287219e;
        View view = holder.f287194e;
        if (i17 == i16) {
            view.setScaleX(1.3f);
            view.setScaleY(1.3f);
        } else {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.pe(holder.itemView, "live_gift_color_select");
        lq1.v vVarAe = aVar.ae(holder.itemView, 8, 25652);
        View view2 = holder.itemView;
        e1 e1Var = this.f287220f;
        ((kq1.a) vVarAe).Xd(view2, ph5.c1.j(new oh5.l("gift_id", e1Var.f287141h.field_rewardProductId), new oh5.l("thing_index", e1.b(e1Var)), new oh5.l("gift_color", s56Var.getString(6))));
        holder.itemView.setOnClickListener(new n0(this, holder, e1Var, s56Var));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f287220f.f287134a).inflate(R.layout.as8, (ViewGroup) null);
        kotlin.jvm.internal.o.d(viewInflate);
        return new l0(this, viewInflate);
    }
}

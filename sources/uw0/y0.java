package uw0;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Vibrator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public final class y0 extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f376409d;

    /* renamed from: e, reason: collision with root package name */
    public final p1 f376410e;

    /* renamed from: f, reason: collision with root package name */
    public final List f376411f;

    public y0(List items, p1 dialog) {
        kotlin.jvm.internal.o.g(items, "items");
        kotlin.jvm.internal.o.g(dialog, "dialog");
        this.f376409d = items;
        this.f376410e = dialog;
        ArrayList arrayList = new ArrayList();
        this.f376411f = arrayList;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : items) {
            if (((q0) obj).f376372a) {
                arrayList2.add(obj);
            }
        }
        arrayList.addAll(arrayList2);
        p1 p1Var = this.f376410e;
        int size = ((ArrayList) this.f376411f).size();
        p1Var.getClass();
        p1Var.f376364s.setEnabled(size != 0);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f376409d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return this.f376409d.get(i16) instanceof z0 ? 2 : 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 holder, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        boolean z16 = holder instanceof u0;
        List list = this.f376409d;
        if (z16) {
            u0 u0Var = (u0) holder;
            u0Var.f376389d.setText(((q0) list.get(i16)).f376373b);
            boolean z17 = ((q0) list.get(i16)).f376372a;
            MMSwitchBtn mMSwitchBtn = u0Var.f376390e;
            mMSwitchBtn.setCheck(z17);
            mMSwitchBtn.setSwitchListener(new v0(this, holder, i16));
            return;
        }
        if (holder instanceof s0) {
            s0 s0Var = (s0) holder;
            boolean z18 = ((q0) list.get(i16)).f376372a;
            MMSwitchBtn mMSwitchBtn2 = s0Var.f376383f;
            mMSwitchBtn2.setCheck(z18);
            s0Var.f376381d.setText(((q0) list.get(i16)).f376373b);
            int i17 = ((q0) list.get(i16)).f376372a ? 0 : 8;
            WeImageView weImageView = s0Var.f376382e;
            weImageView.setVisibility(i17);
            mMSwitchBtn2.setSwitchListener(new w0(this, holder, i16));
            q0 q0Var = (q0) list.get(i16);
            if (q0Var instanceof z0) {
                v(i16, ((z0) q0Var).f376414e, false, s0Var, (q0) list.get(i16));
                weImageView.setOnClickListener(new x0(q0Var, this, i16, holder));
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 2) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.cx7, (ViewGroup) null);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new s0(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(parent.getContext()).inflate(R.layout.cx8, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
        return new u0(viewInflate2);
    }

    public final void v(int i16, boolean z16, boolean z17, s0 s0Var, q0 q0Var) throws Resources.NotFoundException {
        Resources resources;
        int i17;
        d1 d1Var;
        p1 p1Var = this.f376410e;
        c1 c1Var = p1Var.f376353e;
        if (c1Var != null) {
            c1Var.a(b1.f376294d, z16, q0Var, z17);
        }
        if (z17) {
            if (z16) {
                Object systemService = p1Var.f376352d.getSystemService("vibrator");
                kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                ((Vibrator) systemService).vibrate(10L);
                d1 d1Var2 = p1Var.f376354f;
                if (d1Var2 != null) {
                    ((com.tencent.mm.plugin.appbrand.jsapi.msgsubscription.j) d1Var2).a(p1Var.f376352d, true);
                }
            } else if (s0Var.f376383f.f197967x && (d1Var = p1Var.f376354f) != null) {
                ((com.tencent.mm.plugin.appbrand.jsapi.msgsubscription.j) d1Var).a(p1Var.f376352d, false);
            }
        }
        if (z16) {
            resources = s0Var.f376382e.getContext().getResources();
            i17 = R.color.f36352a82;
        } else {
            resources = s0Var.f376382e.getContext().getResources();
            i17 = R.color.BW_0_Alpha_0_5;
        }
        int color = resources.getColor(i17);
        Drawable drawable = s0Var.itemView.getContext().getResources().getDrawable(z16 ? R.raw.icons_bell_on : R.raw.icons_outlined_bellring_close);
        gk.f(drawable, color);
        WeImageView weImageView = s0Var.f376382e;
        weImageView.setImageDrawable(drawable);
        weImageView.setIconColor(color);
    }

    public final void w(boolean z16, h3 holder, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        boolean z17 = holder instanceof u0;
        List list = this.f376411f;
        p1 p1Var = this.f376410e;
        List list2 = this.f376409d;
        if (z17) {
            MMSwitchBtn mMSwitchBtn = ((u0) holder).f376390e;
            mMSwitchBtn.setCheck(z16);
            ((q0) list2.get(i16)).f376372a = mMSwitchBtn.f197967x;
            if (((q0) list2.get(i16)).f376372a) {
                ((ArrayList) list).add(list2.get(i16));
            } else {
                ((ArrayList) list).remove(list2.get(i16));
            }
            int size = ((ArrayList) list).size();
            p1Var.getClass();
            p1Var.f376364s.setEnabled(size != 0);
            return;
        }
        if (holder instanceof s0) {
            s0 s0Var = (s0) holder;
            MMSwitchBtn mMSwitchBtn2 = s0Var.f376383f;
            mMSwitchBtn2.setCheck(z16);
            q0 q0Var = (q0) list2.get(i16);
            boolean z18 = mMSwitchBtn2.f197967x;
            q0Var.f376372a = z18;
            s0Var.f376382e.setVisibility(z18 ? 0 : 8);
            q0 q0Var2 = (q0) list2.get(i16);
            if (q0Var2.f376372a) {
                ((ArrayList) list).add(q0Var2);
            } else {
                ((ArrayList) list).remove(q0Var2);
                if (q0Var2 instanceof z0) {
                    ((z0) q0Var2).f376414e = false;
                    v(i16, false, true, s0Var, (q0) list2.get(i16));
                }
            }
            int size2 = ((ArrayList) list).size();
            p1Var.getClass();
            p1Var.f376364s.setEnabled(size2 != 0);
        }
    }
}

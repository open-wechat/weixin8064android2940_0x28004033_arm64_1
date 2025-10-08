package tb4;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class p1 extends ki3.a implements View.OnClickListener {

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f363252f;

    /* renamed from: g, reason: collision with root package name */
    public final Context f363253g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f363254h;

    /* renamed from: i, reason: collision with root package name */
    public int f363255i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(ViewGroup parent, ui3.z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f363252f = parent;
        this.f363253g = parent.getContext();
        this.f363254h = oh5.h.a(new o1(this));
        this.f363255i = -1;
        View viewFindViewById = parent.findViewById(R.id.jgg);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        z((ViewGroup) viewFindViewById, R.raw.icons_filled_crop, R.string.ctr);
        View viewFindViewById2 = parent.findViewById(R.id.jgo);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        z((ViewGroup) viewFindViewById2, R.raw.icons_filled_sticker, R.string.cts);
        View viewFindViewById3 = parent.findViewById(R.id.jhh);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        z((ViewGroup) viewFindViewById3, R.raw.icons_filled_text, R.string.ctu);
        View viewFindViewById4 = parent.findViewById(R.id.jhg);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        z((ViewGroup) viewFindViewById4, R.raw.icons_outline_change_speed, R.string.ctt);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/vlog/ui/plugin/MultiEditMenuPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        ui3.z zVar = this.f289929d;
        if (numValueOf != null && numValueOf.intValue() == R.id.jgg) {
            ui3.y yVar = ui3.y.Z1;
            Bundle bundle = new Bundle();
            bundle.putInt("EDIT_VLOG_SELECT_TRACK", this.f363255i);
            zVar.l(yVar, bundle);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.jgo) {
            ui3.z.p(zVar, ui3.y.I, null, 2, null);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.jhh) {
            ui3.z.p(zVar, ui3.y.K, null, 2, null);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.jhg) {
            ui3.z.p(zVar, ui3.y.f373208c2, null, 2, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/vlog/ui/plugin/MultiEditMenuPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void reset() {
        this.f363255i = -1;
        setVisibility(4);
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        ((ViewGroup) ((oh5.n) this.f363254h).getValue()).setVisibility(i16);
    }

    public final void z(ViewGroup viewGroup, int i16, int i17) {
        TextView textView = (TextView) viewGroup.findViewById(R.id.obc);
        Context context = this.f363253g;
        textView.setText(is4.a.r(context, i17));
        ((ImageView) viewGroup.findViewById(R.id.h5n)).setImageDrawable(gk.e(context, i16, -1));
        viewGroup.setOnClickListener(this);
    }
}

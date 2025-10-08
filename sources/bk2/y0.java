package bk2;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class y0 extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public final List f16811m;

    /* renamed from: n, reason: collision with root package name */
    public d72.c0 f16812n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f16811m = new ArrayList();
    }

    public static final void N3(y0 y0Var) {
        d72.c0 c0Var = y0Var.f16812n;
        if (c0Var != null) {
            c0Var.c(8);
        }
        ((zd2.v0) y0Var.business(zd2.v0.class)).D1 = false;
        Bundle bundle = new Bundle();
        bundle.putBoolean("PARAM_FINDER_LIVE_SCREEN_CLEAR", false);
        y0Var.L3(aj0.b.S2, bundle);
    }

    public final void O3() {
        d72.c0 c0Var = this.f16812n;
        if (c0Var == null) {
            return;
        }
        Iterator it = ((ArrayList) this.f16811m).iterator();
        while (it.hasNext()) {
            TextView textView = (TextView) it.next();
            boolean zB = kotlin.jvm.internal.o.b(textView.getTag(), Float.valueOf(((dk2.j) business(dk2.j.class)).B));
            View view = c0Var.f208507a;
            if (zB) {
                textView.setTextColor(view.getContext().getResources().getColor(R.color.f35342m));
            } else {
                textView.setTextColor(view.getContext().getResources().getColor(R.color.f35393an));
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        ek2.a0 a0Var;
        View viewFindViewById;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ViewGroup viewGroup = (ViewGroup) pluginLayout.findViewById(R.id.kx5);
        kotlin.jvm.internal.o.d(viewGroup);
        this.f16812n = new d72.c0(viewGroup, this);
        if (viewGroup.getContext().getResources().getConfiguration().orientation != 2 && (viewFindViewById = viewGroup.findViewById(R.id.f41705h03)) != null) {
            viewFindViewById.setOnClickListener(new w0(this));
        }
        viewGroup.setOnClickListener(new x0(this));
        TextView textView = (TextView) viewGroup.findViewById(R.id.nep);
        textView.setTag(Float.valueOf(0.5f));
        ArrayList arrayList = (ArrayList) this.f16811m;
        arrayList.add(textView);
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.neu);
        textView2.setTag(Float.valueOf(1.0f));
        arrayList.add(textView2);
        TextView textView3 = (TextView) viewGroup.findViewById(R.id.ner);
        textView3.setTag(Float.valueOf(1.25f));
        arrayList.add(textView3);
        TextView textView4 = (TextView) viewGroup.findViewById(R.id.nes);
        textView4.setTag(Float.valueOf(1.5f));
        arrayList.add(textView4);
        TextView textView5 = (TextView) viewGroup.findViewById(R.id.net);
        textView5.setTag(Float.valueOf(2.0f));
        arrayList.add(textView5);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((TextView) it.next()).setOnClickListener(new v0(this, viewGroup));
        }
        O3();
        float f16 = ((dk2.j) business(dk2.j.class)).B;
        ((dk2.j) business(dk2.j.class)).B = f16;
        u1 u1Var = (u1) E3(u1.class);
        if (u1Var != null && (a0Var = u1Var.f16795q) != null) {
            a0Var.f221889a.setPlaySpeed(f16);
        }
        O3();
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        d72.c0 c0Var = this.f16812n;
        if (c0Var != null) {
            c0Var.c(8);
        }
        ((ArrayList) this.f16811m).clear();
    }
}

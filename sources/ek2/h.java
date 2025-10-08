package ek2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.ArrayList;
import java.util.Collections;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import pp2.f5;
import wq4.dz3;

/* loaded from: classes2.dex */
public final class h extends FrameLayout {

    /* renamed from: h */
    public static final /* synthetic */ int f221910h = 0;

    /* renamed from: d */
    public final ImageView f221911d;

    /* renamed from: e */
    public final View f221912e;

    /* renamed from: f */
    public final ViewGroup f221913f;

    /* renamed from: g */
    public final View f221914g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.aye, (ViewGroup) this, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f221912e = viewInflate;
        addView(viewInflate);
        setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        View viewFindViewById = findViewById(R.id.l47);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f221911d = (ImageView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.cut);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = findViewById(R.id.l3x);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f221913f = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.kwq);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f221914g = viewFindViewById4;
    }

    public final void setDimension(float f16) {
        ViewGroup viewGroup = this.f221913f;
        ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
        if (f16 > 1.0f) {
            layoutParams.width = (int) getContext().getResources().getDimension(R.dimen.c7);
            layoutParams.height = (int) getContext().getResources().getDimension(R.dimen.by);
        } else {
            layoutParams.width = (int) getContext().getResources().getDimension(R.dimen.by);
            layoutParams.height = (int) getContext().getResources().getDimension(R.dimen.c7);
        }
        viewGroup.setLayoutParams(layoutParams);
    }

    public final void setFragment(dz3 fragment) {
        kotlin.jvm.internal.o.g(fragment, "fragment");
        View view = this.f221914g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/replay/widget/FinderLiveReplayFragmentThumbView", "setFragment", "(Lcom/tencent/mm/protocal/protobuf/LiveReplayWonderfulFragment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/replay/widget/FinderLiveReplayFragmentThumbView", "setFragment", "(Lcom/tencent/mm/protocal/protobuf/LiveReplayWonderfulFragment;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        gj0.c cVarA = new m1((ij0.e) ((oh5.n) ((p3) ((r4) d05.u.f207372a.e(f5.class).c(r4.class))).H).getValue()).a(new z3(fragment.getString(2), f40.f119622f));
        g gVar = new g(this, fragment);
        cVarA.getClass();
        cVarA.f247285d = gVar;
        cVarA.f();
    }
}

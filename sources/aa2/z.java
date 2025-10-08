package aa2;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.picker.CustomOptionPickNew;
import java.util.ArrayList;
import java.util.LinkedList;
import md2.n4;

/* loaded from: classes.dex */
public final class z extends com.tencent.mm.plugin.finder.live.widget.d0 implements View.OnClickListener {
    public final di5.p H;
    public CustomOptionPickNew I;

    /* renamed from: J, reason: collision with root package name */
    public Button f2063J;
    public Button K;
    public final LinkedList L;
    public int M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Context context, di5.p onSelect) {
        super(context, false, null, 0.0f, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(onSelect, "onSelect");
        this.H = onSelect;
        this.L = new LinkedList();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        TextView textView = (TextView) rootView.findViewById(R.id.odb);
        textView.setText(textView.getContext().getResources().getString(R.string.ml7));
        sj.a(textView);
        View viewFindViewById = rootView.findViewById(R.id.qv6);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.I = (CustomOptionPickNew) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.b5i);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f2063J = (Button) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.c9z);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.K = (Button) viewFindViewById3;
        Button button = this.f2063J;
        if (button == null) {
            kotlin.jvm.internal.o.o("cancelBtn");
            throw null;
        }
        button.setOnClickListener(this);
        Button button2 = this.K;
        if (button2 == null) {
            kotlin.jvm.internal.o.o("confirmBtn");
            throw null;
        }
        button2.setOnClickListener(this);
        CustomOptionPickNew customOptionPickNew = this.I;
        if (customOptionPickNew == null) {
            kotlin.jvm.internal.o.o("pickView");
            throw null;
        }
        if (customOptionPickNew == null) {
            kotlin.jvm.internal.o.o("pickView");
            throw null;
        }
        customOptionPickNew.addView(customOptionPickNew.getView(), new FrameLayout.LayoutParams(-1, -2));
        CustomOptionPickNew customOptionPickNew2 = this.I;
        if (customOptionPickNew2 != null) {
            customOptionPickNew2.setOnValueChangedListener(new y(this));
        } else {
            kotlin.jvm.internal.o.o("pickView");
            throw null;
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.dl6;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pay/panel/FinderLivePayMicDurationSelectPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        Button button = this.f2063J;
        if (button == null) {
            kotlin.jvm.internal.o.o("cancelBtn");
            throw null;
        }
        int id6 = button.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            com.tencent.mm.plugin.finder.live.widget.d0.h(this, false, 1, null);
        } else {
            Button button2 = this.K;
            if (button2 == null) {
                kotlin.jvm.internal.o.o("confirmBtn");
                throw null;
            }
            int id7 = button2.getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                com.tencent.mm.plugin.finder.live.widget.d0.h(this, false, 1, null);
                LinkedList linkedList = this.L;
                Object obj = linkedList.get(this.M);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                String string = this.f111497e.getResources().getString(R.string.lzf, linkedList.get(this.M));
                kotlin.jvm.internal.o.f(string, "getString(...)");
                this.H.invoke(obj, string);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pay/panel/FinderLivePayMicDurationSelectPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int q() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public View r(n4 uiMode) {
        kotlin.jvm.internal.o.g(uiMode, "uiMode");
        return LayoutInflater.from(this.f111497e).inflate(R.layout.dl6, (ViewGroup) m(), false);
    }
}

package ba2;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.picker.CustomOptionPickNew;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class m0 extends com.tencent.mm.plugin.finder.live.widget.f implements View.OnClickListener {

    /* renamed from: h, reason: collision with root package name */
    public final di5.p f13804h;

    /* renamed from: i, reason: collision with root package name */
    public CustomOptionPickNew f13805i;

    /* renamed from: m, reason: collision with root package name */
    public Button f13806m;

    /* renamed from: n, reason: collision with root package name */
    public Button f13807n;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f13808o;

    /* renamed from: p, reason: collision with root package name */
    public int f13809p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(Context context, di5.p onSelect) {
        super(context, false, null, false, 14, null);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(onSelect, "onSelect");
        this.f13804h = onSelect;
        this.f13808o = new LinkedList();
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int h() {
        return R.layout.dl6;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public int i() {
        return 8;
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.f
    public void m(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        View viewFindViewById = rootView.findViewById(R.id.qv6);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f13805i = (CustomOptionPickNew) viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.b5i);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f13806m = (Button) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.c9z);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f13807n = (Button) viewFindViewById3;
        Button button = this.f13806m;
        if (button == null) {
            kotlin.jvm.internal.o.o("cancelBtn");
            throw null;
        }
        button.setOnClickListener(this);
        Button button2 = this.f13807n;
        if (button2 == null) {
            kotlin.jvm.internal.o.o("confirmBtn");
            throw null;
        }
        button2.setOnClickListener(this);
        CustomOptionPickNew customOptionPickNew = this.f13805i;
        if (customOptionPickNew == null) {
            kotlin.jvm.internal.o.o("pickView");
            throw null;
        }
        if (customOptionPickNew == null) {
            kotlin.jvm.internal.o.o("pickView");
            throw null;
        }
        customOptionPickNew.addView(customOptionPickNew.getView(), new FrameLayout.LayoutParams(-1, -2));
        CustomOptionPickNew customOptionPickNew2 = this.f13805i;
        if (customOptionPickNew2 != null) {
            customOptionPickNew2.setOnValueChangedListener(new l0(this));
        } else {
            kotlin.jvm.internal.o.o("pickView");
            throw null;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/mic/pk/FinderLivePkDurationSelectPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        Button button = this.f13806m;
        if (button == null) {
            kotlin.jvm.internal.o.o("cancelBtn");
            throw null;
        }
        int id6 = button.getId();
        if (numValueOf != null && numValueOf.intValue() == id6) {
            a();
        } else {
            Button button2 = this.f13807n;
            if (button2 == null) {
                kotlin.jvm.internal.o.o("confirmBtn");
                throw null;
            }
            int id7 = button2.getId();
            if (numValueOf != null && numValueOf.intValue() == id7) {
                a();
                LinkedList linkedList = this.f13808o;
                Object obj = linkedList.get(this.f13809p);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                String string = this.f111732d.getResources().getString(R.string.lzf, Integer.valueOf(((Number) linkedList.get(this.f13809p)).intValue() / 60));
                kotlin.jvm.internal.o.f(string, "getString(...)");
                this.f13804h.invoke(obj, string);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/mic/pk/FinderLivePkDurationSelectPanelWidget", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    public final void w(LinkedList battleDurationList, int i16) {
        kotlin.jvm.internal.o.g(battleDurationList, "battleDurationList");
        u();
        LinkedList linkedList = this.f13808o;
        linkedList.clear();
        linkedList.addAll(battleDurationList);
        this.f13809p = battleDurationList.indexOf(Integer.valueOf(i16));
        CustomOptionPickNew customOptionPickNew = this.f13805i;
        if (customOptionPickNew == null) {
            kotlin.jvm.internal.o.o("pickView");
            throw null;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(battleDurationList, 10));
        Iterator it = battleDurationList.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f111732d.getResources().getString(R.string.lzf, Integer.valueOf(((Number) it.next()).intValue() / 60)));
        }
        customOptionPickNew.setOptionsArray((String[]) arrayList.toArray(new String[0]));
        CustomOptionPickNew customOptionPickNew2 = this.f13805i;
        if (customOptionPickNew2 == null) {
            kotlin.jvm.internal.o.o("pickView");
            throw null;
        }
        customOptionPickNew2.setValue(this.f13809p);
        CustomOptionPickNew customOptionPickNew3 = this.f13805i;
        if (customOptionPickNew3 != null) {
            customOptionPickNew3.c(this.f13809p);
        } else {
            kotlin.jvm.internal.o.o("pickView");
            throw null;
        }
    }
}

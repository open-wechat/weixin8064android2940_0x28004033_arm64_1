package c75;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;

/* loaded from: classes2.dex */
public class s0 extends r0 {

    /* renamed from: e */
    public final Context f20431e;

    /* renamed from: f */
    public c2 f20432f;

    /* renamed from: g */
    public final q5.a f20433g;

    /* renamed from: h */
    public Object f20434h;

    /* renamed from: i */
    public Object f20435i;

    /* renamed from: m */
    public RecyclerView f20436m;

    public s0(View view, q5.a aVar) {
        super(view);
        this.f20436m = null;
        new LinkedHashSet();
        new LinkedHashSet();
        this.f20431e = view.getContext();
        this.f20433g = aVar;
    }

    public Object j() {
        return this.f20435i;
    }

    public Context k() {
        return this.f20431e;
    }

    public RecyclerView l() {
        if (this.f20436m != null || !(this.itemView.getParent() instanceof RecyclerView)) {
            return this.f20436m;
        }
        RecyclerView recyclerView = (RecyclerView) this.itemView.getParent();
        this.f20436m = recyclerView;
        return recyclerView;
    }

    public View n(int i16) {
        return this.itemView.findViewById(i16);
    }

    public void o(Object obj) {
        this.f20435i = obj;
    }

    public s0 p(int i16, int i17) {
        ((TextView) n(i16)).setText(i17);
        return this;
    }

    public s0 q(int i16, CharSequence charSequence) {
        ((TextView) n(i16)).setText(charSequence);
        return this;
    }

    public s0 r(int i16, int i17) {
        ((TextView) n(i16)).setTextColor(i17);
        return this;
    }

    public s0 s(int i16, int i17) {
        View viewN = n(i16);
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/view/recyclerview/SimpleViewHolder", "setVisible", "(II)Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/view/recyclerview/SimpleViewHolder", "setVisible", "(II)Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return this;
    }

    public s0(View view) {
        super(view);
        this.f20436m = null;
        new LinkedHashSet();
        new LinkedHashSet();
        this.f20431e = view.getContext();
    }
}

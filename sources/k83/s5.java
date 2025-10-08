package k83;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class s5 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final Context f287614d;

    /* renamed from: e */
    public final ArrayList f287615e;

    public s5(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f287614d = context;
        this.f287615e = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return (int) Math.ceil(this.f287615e.size() / 5);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        t5 holder = (t5) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        int size = (i16 + 1) * 5;
        ArrayList arrayList = this.f287615e;
        if (size >= arrayList.size()) {
            size = arrayList.size();
        }
        Context context = this.f287614d;
        LinearLayout linearLayout = new LinearLayout(context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        if (i16 != 0) {
            layoutParams.topMargin = i1.f287432d;
        }
        if (i16 == getItemCount() - 1) {
            int size2 = arrayList.size() % 5;
            layoutParams.leftMargin = size2 == 0 ? 0 : ((i1.f287437i + i1.f287432d) * (5 - size2)) / 2;
        }
        linearLayout.setLayoutParams(layoutParams);
        int i17 = i16 * 5;
        for (int i18 = i17; i18 < size; i18++) {
            ImageView imageView = new ImageView(context);
            int i19 = i1.f287437i;
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(i19, i19);
            if (i18 != i17) {
                layoutParams2.leftMargin = i1.f287432d;
            }
            imageView.setLayoutParams(layoutParams2);
            linearLayout.addView(imageView);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
            String str = (String) arrayList.get(i18);
            ((o53.a) u0Var).getClass();
            String strC = nt0.x1.c(str);
            ((w90.e) xVar).getClass();
            imageView.setContentDescription(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strC));
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(imageView, (String) arrayList.get(i18));
        }
        RelativeLayout relativeLayout = holder.f287623d;
        if (relativeLayout != null) {
            relativeLayout.addView(linearLayout);
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(this.f287614d).inflate(R.layout.c3y, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new t5(viewInflate);
    }

    public final boolean v(String userName) {
        Object next;
        kotlin.jvm.internal.o.g(userName, "userName");
        Iterator it = this.f287615e.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b((String) next, userName)) {
                break;
            }
        }
        return next != null;
    }
}

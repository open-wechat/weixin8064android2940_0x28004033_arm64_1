package jl3;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoSixFragment;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class z extends c2 {

    /* renamed from: d */
    public final /* synthetic */ DemoSixFragment f280921d;

    public z(DemoSixFragment demoSixFragment) {
        this.f280921d = demoSixFragment;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f280921d.f148745d).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        y holder = (y) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        int i17 = i16 % 2;
        DemoSixFragment demoSixFragment = this.f280921d;
        ImageView imageView = holder.f280920d;
        if (i17 == 0) {
            Resources resources = demoSixFragment.getResources();
            ThreadLocal threadLocal = w3.q.f388726a;
            imageView.setImageDrawable(w3.l.a(resources, R.drawable.bhm, null));
        } else {
            Resources resources2 = demoSixFragment.getResources();
            ThreadLocal threadLocal2 = w3.q.f388726a;
            imageView.setImageDrawable(w3.l.a(resources2, R.drawable.bho, null));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        DemoSixFragment demoSixFragment = this.f280921d;
        View viewInflate = LayoutInflater.from(demoSixFragment.getContext()).inflate(R.layout.cf4, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new y(demoSixFragment, viewInflate);
    }
}

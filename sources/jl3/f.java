package jl3;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.demo.refresh.fragment.DemoFiveFragment;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class f extends c2 {

    /* renamed from: d */
    public final /* synthetic */ DemoFiveFragment f280899d;

    public f(DemoFiveFragment demoFiveFragment) {
        this.f280899d = demoFiveFragment;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f280899d.f148745d).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        e holder = (e) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        int i17 = i16 % 2;
        DemoFiveFragment demoFiveFragment = this.f280899d;
        ImageView imageView = holder.f280897d;
        if (i17 == 0) {
            Resources resources = demoFiveFragment.getResources();
            ThreadLocal threadLocal = w3.q.f388726a;
            imageView.setImageDrawable(w3.l.a(resources, R.drawable.bhm, null));
        } else {
            Resources resources2 = demoFiveFragment.getResources();
            ThreadLocal threadLocal2 = w3.q.f388726a;
            imageView.setImageDrawable(w3.l.a(resources2, R.drawable.c16, null));
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        DemoFiveFragment demoFiveFragment = this.f280899d;
        View viewInflate = LayoutInflater.from(demoFiveFragment.getContext()).inflate(R.layout.cf5, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new e(demoFiveFragment, viewInflate);
    }
}

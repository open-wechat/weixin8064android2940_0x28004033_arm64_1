package i52;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.fragment.FinderProfileCardFragment;
import java.util.ArrayList;
import pp2.n7;
import wd2.p4;
import x52.nl;

/* loaded from: classes.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderProfileCardFragment f267053d;

    /* renamed from: e */
    public final /* synthetic */ Context f267054e;

    public c0(FinderProfileCardFragment finderProfileCardFragment, Context context) {
        this.f267053d = finderProfileCardFragment;
        this.f267054e = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment$initPostBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f267053d.getClass();
        Context context = this.f267054e;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((p4) ((n7) zVar.a((AppCompatActivity) context).c(n7.class))).C3(new Intent(), ((Number) nl.J4.p()).intValue() == 1);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/fragment/FinderProfileCardFragment$initPostBtn$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

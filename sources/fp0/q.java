package fp0;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import ph5.c0;

/* loaded from: classes6.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f232546d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f232547e;

    public q(u uVar, ArrayList arrayList) {
        this.f232546d = uVar;
        this.f232547e = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = this.f232546d;
        uVar.getAdapter().w(this.f232547e);
        ArrayList arrayList = uVar.W;
        int i16 = uVar.f232553J.f255116d;
        TabLayout tabLayout = uVar.Q;
        if (tabLayout != null) {
            tabLayout.n();
            int i17 = 0;
            for (Object obj : arrayList) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    c0.p();
                    throw null;
                }
                gp0.j jVar = (gp0.j) obj;
                View viewInflate = ad.b(uVar.getContext()).inflate(R.layout.dg8, (ViewGroup) null);
                kotlin.jvm.internal.o.e(viewInflate, "null cannot be cast to non-null type android.view.View");
                ((TextView) viewInflate.findViewById(R.id.q8e)).setText(jVar.f255109a);
                ea.i iVarL = tabLayout.l();
                iVarL.e(viewInflate);
                tabLayout.d(iVarL, jVar.f255110b == i16);
                i17 = i18;
            }
        }
        uVar.S(uVar.f232553J, true);
    }
}

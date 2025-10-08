package pg2;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.c1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.live.square.NearbyLiveSquareUIC;

/* loaded from: classes9.dex */
public final class k implements ea.c {

    /* renamed from: d */
    public final /* synthetic */ y f327055d;

    public k(y yVar) {
        this.f327055d = yVar;
    }

    @Override // ea.c
    public void W1(ea.i t16) {
        kotlin.jvm.internal.o.g(t16, "t");
    }

    @Override // ea.c
    public void j1(ea.i t16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(t16, "t");
        Object obj = t16.f219935a;
        if (obj instanceof i) {
            i iVar = (i) obj;
            y yVar = this.f327055d;
            int i16 = yVar.f327079n ? R.color.BW_0_Alpha_0_9_Night_Mode : R.color.a0c;
            TextView textView = iVar.f327052d;
            if (textView != null) {
                View view = iVar.f327049a.f219940f;
                kotlin.jvm.internal.o.d(view);
                textView.setTextColor(view.getContext().getResources().getColor(i16));
            }
            iVar.a(true);
            Fragment fragment = yVar.getFragment();
            kotlin.jvm.internal.o.d(fragment);
            c1 c1VarA = d05.z.f207384a.b(fragment).a(NearbyLiveSquareUIC.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            NearbyLiveSquareUIC.G3((NearbyLiveSquareUIC) c1VarA, iVar.f327050b, false, null, 6, null);
        }
    }

    @Override // ea.c
    public void m2(ea.i t16) {
        kotlin.jvm.internal.o.g(t16, "t");
        Object obj = t16.f219935a;
        boolean z16 = obj instanceof i;
        y yVar = this.f327055d;
        if (z16) {
            i iVar = (i) obj;
            int i16 = yVar.f327079n ? R.color.BW_0_Alpha_0_5_Night_Mode : R.color.jj;
            TextView textView = iVar.f327052d;
            if (textView != null) {
                View view = iVar.f327049a.f219940f;
                kotlin.jvm.internal.o.d(view);
                textView.setTextColor(view.getContext().getResources().getColor(i16));
            }
            iVar.a(false);
        }
        yVar.E3().announceForAccessibility(yVar.getContext().getString(R.string.ech, String.valueOf(t16.f219937c)));
    }
}

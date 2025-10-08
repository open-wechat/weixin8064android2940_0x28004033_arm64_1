package pg2;

import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.k0;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.plugin.finder.extension.reddot.j9;
import com.tencent.mm.plugin.finder.extension.reddot.p9;
import com.tencent.mm.plugin.finder.extension.reddot.q9;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import wq4.kr2;
import wq4.nk2;

/* loaded from: classes9.dex */
public final class u implements k0 {

    /* renamed from: d */
    public final /* synthetic */ y f327068d;

    public u(y yVar) {
        this.f327068d = yVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) throws JSONException {
        com.tencent.mm.protobuf.g gVar;
        ea.i iVarK;
        Object obj2;
        String strX;
        j9 j9Var = (j9) obj;
        ra raVar = j9Var.f99559c;
        if (raVar == null || (gVar = raVar.field_ctrInfo.f404136f) == null) {
            return;
        }
        nk2 nk2Var = new nk2();
        byte[] bArr = gVar.f181696a;
        String str = "";
        if (bArr != null) {
            try {
                nk2Var.parseFrom(bArr);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        int integer = nk2Var.getInteger(12);
        y yVar = this.f327068d;
        TabLayout tabLayoutE3 = yVar.E3();
        kotlin.jvm.internal.o.f(tabLayoutE3, "access$getTabLayout(...)");
        Integer any = Integer.valueOf(integer);
        kotlin.jvm.internal.o.g(any, "any");
        int tabCount = tabLayoutE3.getTabCount();
        int i16 = 0;
        while (true) {
            if (i16 >= tabCount) {
                iVarK = null;
                break;
            }
            iVarK = tabLayoutE3.k(i16);
            if ((iVarK != null ? iVarK.f219935a : null) instanceof i) {
                Object obj3 = iVarK.f219935a;
                kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.nearby.live.square.tab.NearbyLiveSquareTabLayoutUIC.NearbyTab");
                if (((i) obj3).f327051c == any.intValue()) {
                    break;
                }
            }
            i16++;
        }
        if (iVarK == null || (obj2 = iVarK.f219935a) == null) {
            return;
        }
        i iVar = (i) obj2;
        StringBuilder sb6 = new StringBuilder("registerRedDot tabId:");
        sb6.append(integer);
        sb6.append(" isShow=");
        boolean z16 = j9Var.f99557a;
        sb6.append(Boolean.valueOf(z16));
        sb6.append(" show_type=");
        kr2 kr2Var = j9Var.f99558b;
        sb6.append(kr2Var != null ? Integer.valueOf(kr2Var.f403372d) : null);
        m2.j("NearbyLiveSquareTabLayoutUIC", sb6.toString(), null);
        boolean z17 = z16;
        ImageView imageView = iVar.f327053e;
        if (!z17) {
            if (imageView == null) {
                return;
            }
            imageView.setVisibility(4);
            return;
        }
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        AbsNearByFragment absNearByFragmentC3 = yVar.C3();
        if (absNearByFragmentC3 != null && (strX = absNearByFragmentC3.X()) != null) {
            str = strX;
        }
        p9 p9Var = q9.f100003a;
        Fragment fragment = yVar.getFragment();
        kotlin.jvm.internal.o.d(fragment);
        p9Var.l(1, ((jz) d05.z.f207384a.b(fragment).a(jz.class)).J3(), 0, str);
    }
}

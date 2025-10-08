package lp2;

import android.content.res.Resources;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.finder.view.tabcomp.IFinderTabProvider;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import com.tencent.mm.sdk.platformtools.m2;
import d05.u;
import dz0.w6;
import kotlin.jvm.internal.o;
import nt0.w1;
import po2.h;
import po2.i;
import po2.y;
import to2.k2;

/* loaded from: classes2.dex */
public final class e extends h {

    /* renamed from: w, reason: collision with root package name */
    public int f299057w;

    /* renamed from: x, reason: collision with root package name */
    public final y f299058x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f299058x = new d();
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public IFinderTabProvider K3() {
        return new c(this);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC
    public void X3() {
        m2.j("Finder.FinderMsgNotifyUIC", "unsetRedDot", null);
        String[] strArr = a.f299050m;
        int i16 = 0;
        int i17 = 0;
        while (i16 < 2) {
            String str = strArr[i16];
            int i18 = i17 + 1;
            i iVarP3 = P3(i17);
            if (iVarP3 instanceof wo2.b) {
                ((wo2.b) iVarP3).r("", false);
            }
            i16++;
            i17 = i18;
        }
    }

    @Override // po2.h, com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC, com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, Resources.NotFoundException, SecurityException, IllegalArgumentException {
        super.onCreate(bundle);
        androidx.appcompat.app.b supportActionBar = getActivity().getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        c1 c1VarA = u.f207372a.e(w6.class).a(k2.class);
        o.f(c1VarA, "get(...)");
        String strS = w1.s();
        o.f(strS, "getUsernameFromUserInfo(...)");
        int iA3 = ((k2) c1VarA).A3("Finder.FinderMsgNotifyUIC_findTabIndex", 3, strS);
        m2.j("Finder.FinderMsgNotifyUIC", "[findTabIndex] index=" + iA3, null);
        this.f299057w = iA3;
        FinderTabUIC.h4(this, iA3, false, 2, null);
    }
}

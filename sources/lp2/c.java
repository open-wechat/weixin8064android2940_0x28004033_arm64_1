package lp2;

import android.content.res.Resources;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import java.util.Set;
import kotlin.jvm.internal.o;
import lp2.a;
import ph5.c0;
import ph5.o1;

/* loaded from: classes2.dex */
public final class c extends po2.d {
    /* JADX WARN: Type inference failed for: r0v0, types: [com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment, com.tencent.mm.plugin.finder.wxmessage.FinderWxNotifyTabUIC$FinderWxMessageFragment] */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment, com.tencent.mm.plugin.finder.wxmessage.FinderWxNotifyTabUIC$FinderWxMessageFragment] */
    public c(e eVar) throws Resources.NotFoundException {
        ?? r06 = new FinderHomeTabFragment() { // from class: com.tencent.mm.plugin.finder.wxmessage.FinderWxNotifyTabUIC$FinderWxMessageFragment
            @Override // com.tencent.mm.ui.component.UIComponentFragment
            /* renamed from: O */
            public Set getF116373n() {
                return o1.a(a.class);
            }

            @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
            public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                super.onCreate(bundle);
                m2.j("FinderWxMessageFragment", "index:" + this.f121580p, null);
                ((a) z.f207384a.b(this).a(a.class)).f299051d = this.f121580p;
            }
        };
        r06.f121580p = 0;
        ?? r26 = new FinderHomeTabFragment() { // from class: com.tencent.mm.plugin.finder.wxmessage.FinderWxNotifyTabUIC$FinderWxMessageFragment
            @Override // com.tencent.mm.ui.component.UIComponentFragment
            /* renamed from: O */
            public Set getF116373n() {
                return o1.a(a.class);
            }

            @Override // com.tencent.mm.ui.component.UIComponentFragment, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
            public void onCreate(Bundle bundle) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                super.onCreate(bundle);
                m2.j("FinderWxMessageFragment", "index:" + this.f121580p, null);
                ((a) z.f207384a.b(this).a(a.class)).f299051d = this.f121580p;
            }
        };
        r26.f121580p = 1;
        setFragments(c0.d(r06, r26));
        setTabContainer(new wo2.c());
        b bVar = new b(R.string.ery);
        String string = eVar.getString(R.string.erx);
        o.g(string, "<set-?>");
        bVar.f329213h = string;
        setTabs(c0.d(bVar, new b(R.string.erv)));
        setTabViewAction(eVar.f299058x);
        this.f329197a = new po2.a(false, 0, 3, null);
    }
}

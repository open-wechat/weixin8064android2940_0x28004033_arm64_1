package xo2;

import android.content.Intent;
import com.tencent.mm.plugin.finder.feed.ui.FinderTeenModeLimitUI;
import com.tencent.mm.plugin.finder.viewmodel.teenmode.FinderTeenModeLimitVM;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import zp2.v0;

/* loaded from: classes7.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTeenModeLimitVM f425726d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f425727e;

    public i(FinderTeenModeLimitVM finderTeenModeLimitVM, boolean z16) {
        this.f425726d = finderTeenModeLimitVM;
        this.f425727e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.f425726d.f128533f.iterator();
        while (it.hasNext()) {
            e eVar = (e) ((yp2.a) it.next());
            StringBuilder sb6 = new StringBuilder("onEnjoyFinderOverLimit ");
            f fVar = eVar.f425720a;
            sb6.append(fVar.f425721d);
            m2.j("FinderTeenModeFloatPageUIC", sb6.toString(), null);
            if (!fVar.f425721d) {
                v0.f446720a.a(fVar.getActivity());
                Intent intent = new Intent();
                intent.putExtra("key_is_curfew", this.f425727e);
                intent.putExtra("key_finder_teen_mode_scene", fVar.f425723f);
                intent.setClass(fVar.getActivity(), FinderTeenModeLimitUI.class);
                fVar.getActivity().startActivityForResult(intent, 11111);
            }
        }
    }
}

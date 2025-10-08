package com.tencent.mm.plugin.finder.shopping;

import androidx.fragment.app.Fragment;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener;
import com.tencent.mm.plugin.finder.live.component.FinderLiveAnchorUIC;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import de2.k4;
import fe2.l5;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import p62.v1;
import pp2.va;
import qb2.nc;
import td2.a;
import td2.b;
import td2.c;
import wd2.o6;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/shopping/MiniProgramFullScreenStatusChangeListener;", "Lcom/tencent/mm/plugin/appbrand/config/WeAppHalfScreenStatusChangeListener;", "Lpp2/va;", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class MiniProgramFullScreenStatusChangeListener extends WeAppHalfScreenStatusChangeListener implements va {

    /* renamed from: f, reason: collision with root package name */
    public final WeakReference f118834f;

    public MiniProgramFullScreenStatusChangeListener(k0 k0Var) {
        super(false, 1, null);
        this.f118834f = new WeakReference(k0Var);
    }

    @Override // pp2.va
    public void a() {
        Fragment uicFragment;
        Fragment fragment;
        m2.j("MiniProgramFullScreenStatusChangeListener", "exitMiniPro", null);
        k0 k0Var = (k0) this.f118834f.get();
        if (k0Var == null) {
            m2.j("MiniProgramFullScreenStatusChangeListener", "exitMiniWindow baseLivePluginLayout:0, router is null", null);
            return;
        }
        m2.j("MiniProgramFullScreenStatusChangeListener", "exitMiniWindow baseLivePluginLayout:" + k0Var.hashCode(), null);
        if (k0Var instanceof c) {
            c cVar = (c) k0Var;
            Fragment uicFragment2 = cVar.getUicFragment();
            if (uicFragment2 != null) {
                fragment = uicFragment2.isAdded() ? uicFragment2 : null;
                if (fragment != null) {
                    ((o6) z.f207384a.b(fragment).a(o6.class)).G3();
                    nc.f334681a.o();
                    l5 startUIC = cVar.getStartUIC();
                    if (startUIC != null) {
                        startUIC.Y();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (!(k0Var instanceof a)) {
            if (!(k0Var instanceof b) || (uicFragment = ((b) k0Var).getUicFragment()) == null) {
                return;
            }
            fragment = uicFragment.isAdded() ? uicFragment : null;
            if (fragment != null) {
                ((v1) z.f207384a.b(fragment).a(v1.class)).D3();
                nc.f334681a.o();
                return;
            }
            return;
        }
        a aVar = (a) k0Var;
        Fragment uicFragment3 = aVar.getUicFragment();
        if (uicFragment3 != null) {
            fragment = uicFragment3.isAdded() ? uicFragment3 : null;
            if (fragment != null) {
                ((FinderLiveAnchorUIC) z.f207384a.b(fragment).a(FinderLiveAnchorUIC.class)).D3();
                k4 startUIC2 = aVar.getStartUIC();
                if (startUIC2 != null) {
                    startUIC2.N(true);
                }
            }
        }
    }
}

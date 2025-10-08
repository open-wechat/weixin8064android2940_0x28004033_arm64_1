package com.tencent.mm.plugin.finder.shopping;

import android.graphics.drawable.Drawable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import bk2.u1;
import bk2.y1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.HeightInfo;
import com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener;
import com.tencent.mm.plugin.finder.live.component.FinderLiveAnchorUIC;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.plugin.finder.replay.shopping.FinderLiveShoppingReplayPluginLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import d05.z;
import de2.k4;
import ee2.r2;
import ek2.a0;
import fe2.l5;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import org.json.JSONException;
import p62.v1;
import pp2.va;
import qb2.nc;
import td2.a;
import td2.b;
import td2.c;
import wd2.o6;
import xj2.o;

@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/finder/shopping/MiniProgramHalfScreenStatusChangeListener;", "Lcom/tencent/mm/plugin/appbrand/config/WeAppHalfScreenStatusChangeListener;", "Lpp2/va;", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public class MiniProgramHalfScreenStatusChangeListener extends WeAppHalfScreenStatusChangeListener implements va {

    /* renamed from: f, reason: collision with root package name */
    public final WeakReference f118835f;

    /* renamed from: g, reason: collision with root package name */
    public int f118836g;

    public MiniProgramHalfScreenStatusChangeListener(k0 k0Var, boolean z16) {
        super(z16);
        this.f118835f = new WeakReference(k0Var);
    }

    @Override // pp2.va
    public void a() {
        StringBuilder sb6 = new StringBuilder("exitMiniPro style:");
        sb6.append(this.f118836g);
        sb6.append("! monitorHeightChanged: ");
        boolean z16 = this.f72975d;
        sb6.append(z16);
        m2.j("MiniProgramHalfScreenStatusChangeListener", sb6.toString(), null);
        if (this.f118836g == 1 || z16) {
            i();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener
    public void b() throws JSONException {
        WeImageView weImageView;
        a0 a0Var;
        this.f118836g = 1;
        k0 k0Var = (k0) this.f118835f.get();
        if (k0Var instanceof c) {
            c cVar = (c) k0Var;
            Fragment uicFragment = cVar.getUicFragment();
            if (uicFragment != null) {
                if (!uicFragment.isAdded()) {
                    uicFragment = null;
                }
                if (uicFragment != null) {
                    ((o6) z.f207384a.b(uicFragment).a(o6.class)).I3();
                    l5 startUIC = cVar.getStartUIC();
                    if (startUIC != null) {
                        startUIC.a0();
                    }
                }
            }
        } else if (k0Var instanceof a) {
            a aVar = (a) k0Var;
            Fragment uicFragment2 = aVar.getUicFragment();
            if (uicFragment2 != null) {
                if (!uicFragment2.isAdded()) {
                    uicFragment2 = null;
                }
                if (uicFragment2 != null) {
                    ((FinderLiveAnchorUIC) z.f207384a.b(uicFragment2).a(FinderLiveAnchorUIC.class)).E3();
                    k4 startUIC2 = aVar.getStartUIC();
                    if (startUIC2 != null) {
                        startUIC2.P();
                    }
                }
            }
        } else if (k0Var instanceof b) {
            b bVar = (b) k0Var;
            Fragment uicFragment3 = bVar.getUicFragment();
            if (uicFragment3 != null) {
                if (!uicFragment3.isAdded()) {
                    uicFragment3 = null;
                }
                if (uicFragment3 != null) {
                    ((v1) z.f207384a.b(uicFragment3).a(v1.class)).E3();
                    r2 startUIC3 = bVar.getStartUIC();
                    if (startUIC3 != null) {
                        startUIC3.n();
                    }
                }
            }
        } else if (k0Var instanceof FinderLiveShoppingReplayPluginLayout) {
            o shoppingReplayBaseUIC = ((FinderLiveShoppingReplayPluginLayout) k0Var).getShoppingReplayBaseUIC();
            shoppingReplayBaseUIC.getClass();
            m2.j("FinderLiveReplayBaseUIC", "pause", null);
            u1 u1Var = shoppingReplayBaseUIC.f424202e;
            if (u1Var != null && (a0Var = u1Var.f16795q) != null) {
                a0Var.d();
            }
            y1 y1Var = shoppingReplayBaseUIC.f424204g;
            AppCompatActivity appCompatActivity = shoppingReplayBaseUIC.f424185b;
            if (y1Var != null && (weImageView = y1Var.f16815r) != null) {
                Drawable drawable = appCompatActivity.getDrawable(R.raw.icons_filled_play);
                gk.f(drawable, -1);
                weImageView.setImageDrawable(drawable);
            }
            y1 y1Var2 = shoppingReplayBaseUIC.f424204g;
            WeImageView weImageView2 = y1Var2 != null ? y1Var2.f16815r : null;
            if (weImageView2 != null) {
                weImageView2.setContentDescription(appCompatActivity.getString(R.string.eau));
            }
            shoppingReplayBaseUIC.f424205h = true;
        }
        StringBuilder sb6 = new StringBuilder("onEnterFullScreen baseLivePluginLayout:");
        sb6.append(k0Var != null ? k0Var.hashCode() : 0);
        m2.j("MiniProgramHalfScreenStatusChangeListener", sb6.toString(), null);
    }

    @Override // com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener
    public void c() {
        this.f118836g = 0;
        m2.j("MiniProgramHalfScreenStatusChangeListener", "onEnterHalfScreen!", null);
        i();
    }

    @Override // com.tencent.mm.plugin.appbrand.config.WeAppHalfScreenStatusChangeListener
    public void h(HeightInfo info) {
        kotlin.jvm.internal.o.g(info, "info");
        m2.j("MiniProgramHalfScreenStatusChangeListener", "onHeightChanged info:" + info + '!', null);
    }

    public final void i() {
        Fragment uicFragment;
        Fragment fragment;
        k0 k0Var = (k0) this.f118835f.get();
        StringBuilder sb6 = new StringBuilder("exitMiniWindow baseLivePluginLayout:");
        sb6.append(k0Var != null ? k0Var.hashCode() : 0);
        m2.j("MiniProgramHalfScreenStatusChangeListener", sb6.toString(), null);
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

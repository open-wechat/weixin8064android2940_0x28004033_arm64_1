package bk2;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.plugin.wc;
import com.tencent.mm.plugin.finder.replay.FinderLiveReplayPluginLayout;
import java.util.ArrayList;
import wd2.t4;

/* loaded from: classes3.dex */
public final class j implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f16725d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f16726e;

    public j(k kVar, ViewGroup viewGroup) {
        this.f16725d = kVar;
        this.f16726e = viewGroup;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ek2.d0 uiClickListener;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/replay/plugin/ReplayClosePlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k kVar = this.f16725d;
        ((dk2.j) kVar.P0(dk2.j.class)).L3(true);
        ((zd2.v0) kVar.P0(zd2.v0.class)).E1 = false;
        wc wcVar = (wc) kVar.W0(wc.class);
        if (wcVar != null) {
            wcVar.K0(8);
        }
        Context context = this.f16726e.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((t4) zVar.a((AppCompatActivity) context).a(t4.class)).f391093i = true;
        kVar.R0().finish();
        com.tencent.mm.plugin.finder.live.view.k0 k0VarR0 = kVar.R0();
        FinderLiveReplayPluginLayout finderLiveReplayPluginLayout = k0VarR0 instanceof FinderLiveReplayPluginLayout ? (FinderLiveReplayPluginLayout) k0VarR0 : null;
        if (finderLiveReplayPluginLayout != null && (uiClickListener = finderLiveReplayPluginLayout.getUiClickListener()) != null) {
            uiClickListener.c(xb5.o.f422299h);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/replay/plugin/ReplayClosePlugin$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

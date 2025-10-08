package bk2;

import android.content.Context;
import android.view.View;
import android.view.Window;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes3.dex */
public final class o1 {
    public o1(kotlin.jvm.internal.i iVar) {
    }

    public final void a(long j16, com.tencent.mm.plugin.finder.live.view.k0 k0Var) {
        Window window;
        View decorView;
        y72.a aVar = y72.a.f432712a;
        y72.r rVar = (y72.r) y72.a.f432713b.get(Long.valueOf(j16));
        m2.j("FinderFluentReplaySwitchManager", "recordFluentSwitchInRoomPlayer feedId:" + j16 + " director:" + rVar, null);
        if (rVar instanceof y72.i) {
            y72.i iVar = (y72.i) rVar;
            iVar.d();
            y72.a.f432714c.put(Long.valueOf(j16), iVar.d());
        }
        m2.j("FinderFluentReplaySwitchManager", "getSwitchInLiveRoomDirector feedId:" + j16 + " checkDetach:true director:" + rVar, null);
        if (rVar != null && rVar.i()) {
            rVar = null;
        }
        StringBuilder sb6 = new StringBuilder("detachBlock feedId: ");
        sb6.append(j16);
        sb6.append(" director: ");
        sb6.append(rVar);
        sb6.append(" isDetach: ");
        sb6.append(rVar != null ? Boolean.valueOf(rVar.i()) : null);
        m2.j("FinderLiveReplayerPlugin", sb6.toString(), null);
        if ((rVar == null || rVar.i()) ? false : true) {
            rVar.g();
        }
        if (k0Var != null) {
            k0Var.setAlpha(1.0f);
        }
        Context context = k0Var != null ? k0Var.getContext() : null;
        MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
        if (mMActivity == null || (window = mMActivity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
            return;
        }
        decorView.setBackgroundColor(-16777216);
    }
}

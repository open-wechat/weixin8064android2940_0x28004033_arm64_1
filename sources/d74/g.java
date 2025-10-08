package d74;

import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import com.tencent.mm.plugin.thumbplayer.view.MMMvVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n3;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;

/* loaded from: classes10.dex */
public final class g implements n3 {

    /* renamed from: d */
    public final /* synthetic */ MMMvVideoLayout f208591d;

    public g(MMMvVideoLayout mMMvVideoLayout) {
        this.f208591d = mMMvVideoLayout;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message it) {
        r64.a aVar;
        r64.a aVar2;
        kotlin.jvm.internal.o.g(it, "it");
        if (it.what == this.f208591d.getCOMPLETE()) {
            MMMvVideoLayout mMMvVideoLayout = this.f208591d;
            y64.v currentPlayer = mMMvVideoLayout.getCurrentPlayer();
            m2.j(mMMvVideoLayout.f164517d, "onCompletion " + currentPlayer + ' ' + mMMvVideoLayout.c(), null);
            String str = mMMvVideoLayout.f164517d;
            StringBuilder sb6 = new StringBuilder("seekToNext ");
            sb6.append(mMMvVideoLayout.c());
            m2.j(str, sb6.toString(), null);
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            StringBuilder sb7 = new StringBuilder("recreatePlayer currentPlayer:");
            sb7.append(mMMvVideoLayout.currentPlayer);
            sb7.append(", playerSurface:");
            Surface surface = mMMvVideoLayout.f164530t;
            sb7.append(surface != null ? surface.hashCode() : 0);
            String string = sb7.toString();
            String str2 = mMMvVideoLayout.f164517d;
            m2.j(str2, string, null);
            y64.v vVar = mMMvVideoLayout.currentPlayer;
            if (vVar != null) {
                vVar.F(null);
                vVar.R();
                y64.b.i(vVar, null, 1, null);
                vVar.P();
                vVar.recycle();
                mMMvVideoLayout.reportInfo.a(mMMvVideoLayout.currentPlayIndex, vVar.M);
            }
            m2.j(mMMvVideoLayout.f164517d, "removeCompleteTimer", null);
            y64.v vVar2 = mMMvVideoLayout.currentPlayer;
            if (vVar2 != null) {
                y64.b.b(vVar2, null, 0L, 2, null);
            }
            q3 q3Var = mMMvVideoLayout.playTimer;
            if (q3Var != null) {
                q3Var.removeCallbacksAndMessages(null);
            }
            Context context = mMMvVideoLayout.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            y64.v vVar3 = new y64.v(context);
            u64.h0 h0Var = mMMvVideoLayout.effector;
            h0Var.getClass();
            vVar3.F(new u64.w(h0Var));
            mMMvVideoLayout.currentPlayer = vVar3;
            m2.j(str2, "recreatePlayer finished, cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
            mMMvVideoLayout.currentPlayIndex = mMMvVideoLayout.currentPlayIndex + 1;
            List list = mMMvVideoLayout.mediaInfoList;
            if ((list != null ? list.size() : 0) <= mMMvVideoLayout.currentPlayIndex) {
                mMMvVideoLayout.currentPlayIndex = 0;
            }
            List list2 = mMMvVideoLayout.mediaInfoList;
            if (list2 != null && (aVar = (r64.a) list2.get(mMMvVideoLayout.currentPlayIndex)) != null) {
                y64.v vVar4 = mMMvVideoLayout.currentPlayer;
                if (vVar4 != null) {
                    vVar4.B(aVar);
                }
                y64.v vVar5 = mMMvVideoLayout.currentPlayer;
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                String str3 = mMMvVideoLayout.f164517d;
                StringBuilder sb8 = new StringBuilder("initPlayer ");
                sb8.append(mMMvVideoLayout.c());
                sb8.append(", playerSurface:");
                Surface surface2 = mMMvVideoLayout.f164530t;
                sb8.append(surface2 != null ? surface2.hashCode() : 0);
                sb8.append(", player:");
                sb8.append(vVar5 != null ? vVar5.hashCode() : 0);
                m2.j(str3, sb8.toString(), null);
                if (vVar5 != null) {
                    vVar5.f432468k = true;
                }
                if (vVar5 != null) {
                    vVar5.C(true);
                }
                if (vVar5 != null) {
                    r64.a aVar3 = vVar5.f432461d;
                    vVar5.A(aVar3 != null ? aVar3.f342876l : false);
                }
                if (vVar5 != null && (aVar2 = vVar5.f432461d) != null) {
                    vVar5.Q = aVar2.f342880p;
                    u uVar = mMMvVideoLayout.mediaChangeListener;
                    if (uVar != null) {
                        uVar.a(mMMvVideoLayout.currentPlayIndex, aVar2);
                    }
                }
                if (vVar5 != null) {
                    vVar5.I(new k(mMMvVideoLayout, vVar5), mMMvVideoLayout.f164531u);
                }
                m2.j(mMMvVideoLayout.f164517d, "start recreatePlayerSurface", null);
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                Surface surface3 = mMMvVideoLayout.f164530t;
                if (surface3 != null) {
                    surface3.release();
                }
                mMMvVideoLayout.f164530t = null;
                mMMvVideoLayout.f164529s = null;
                u64.h0 h0Var2 = mMMvVideoLayout.effector;
                l lVar = new l(mMMvVideoLayout, vVar5, jElapsedRealtime3);
                h0Var2.getClass();
                h0Var2.e(new u64.b0(h0Var2, lVar));
                mMMvVideoLayout.logFrameRender = false;
                if (vVar5 != null) {
                    vVar5.f432482y = mMMvVideoLayout.playerActionListener;
                }
                String str4 = mMMvVideoLayout.f164517d;
                StringBuilder sb9 = new StringBuilder("initPlayer ");
                sb9.append(vVar5 != null ? vVar5.w() : null);
                sb9.append(", currentPlayIndex:");
                sb9.append(mMMvVideoLayout.currentPlayIndex);
                sb9.append(", cost:");
                sb9.append(SystemClock.elapsedRealtime() - jElapsedRealtime2);
                m2.j(str4, sb9.toString(), null);
                mMMvVideoLayout.A = SystemClock.elapsedRealtime();
                y64.v vVar6 = mMMvVideoLayout.currentPlayer;
                if (vVar6 != null) {
                    vVar6.O();
                }
                MMMvVideoLayout.d(mMMvVideoLayout, false, false, 2, null);
                m2.j(mMMvVideoLayout.f164517d, "start play " + mMMvVideoLayout.c(), null);
                x64.e eVar = mMMvVideoLayout.reportInfo;
                eVar.getClass();
                eVar.f421144b = SystemClock.elapsedRealtime();
            }
        }
        return false;
    }
}

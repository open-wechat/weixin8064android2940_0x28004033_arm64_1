package jk4;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ph5.b1;

/* loaded from: classes9.dex */
public final class d0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i0 f280693d;

    public d0(i0 i0Var) {
        this.f280693d = i0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public final boolean onTimerExpired() {
        t0 t0Var;
        Map mapI3;
        String strE0;
        List list;
        i0 i0Var = this.f280693d;
        Activity context = i0Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        w wVar = (w) zVar.a((AppCompatActivity) context).a(w.class);
        if (wVar.f280781f || (mapI3 = wVar.I3()) == null) {
            t0Var = null;
        } else {
            Object obj = mapI3.get("item_exptime");
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.Long");
            long jLongValue = ((Long) obj).longValue();
            Object obj2 = mapI3.get("itemid");
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            x xVar = wVar.f280782g;
            if (xVar == null || (list = xVar.f280789d) == null) {
                strE0 = "";
            } else {
                ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    arrayList.add(((y) it.next()).a());
                }
                strE0 = ph5.n0.e0(arrayList, "#", null, null, 0, null, null, 62, null);
            }
            t0Var = new t0(TXLiveConstants.PLAY_EVT_STREAM_SWITCH_SUCC, str, strE0, wVar.f280781f, b1.d(new oh5.l("expstaytime", Long.valueOf(jLongValue))));
        }
        if (t0Var == null) {
            return true;
        }
        i0Var.O3(t0Var.f280769a, t0Var.f280770b, t0Var.f280771c, t0Var.f280772d, t0Var.f280773e);
        return true;
    }
}

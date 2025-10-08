package tc2;

import android.os.Bundle;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import fk2.f5;
import fk2.j1;
import fk2.k1;
import org.json.JSONException;
import sh0.i;

/* loaded from: classes3.dex */
public final class d implements i {

    /* renamed from: a */
    public final /* synthetic */ e f363592a;

    public d(e eVar) {
        this.f363592a = eVar;
    }

    @Override // sh0.i
    public void callback(int i16, Bundle bundle) throws JSONException {
        j1 j1Var;
        e eVar = this.f363592a;
        m2.j(eVar.f363597k, "preload, notify first frame from preload", null);
        if (i16 == 2001) {
            j1 j1Var2 = k1.f230397d;
            if (j1Var2 == null) {
                return;
            }
            j1Var2.f230376d = SystemClock.elapsedRealtime();
            return;
        }
        if (i16 == 2008) {
            j1 j1Var3 = k1.f230397d;
            if (j1Var3 == null) {
                return;
            }
            j1Var3.f230377e = SystemClock.elapsedRealtime();
            return;
        }
        if (i16 == 2003) {
            f5.f230325a.a();
            k1.f230394a.d(eVar.f363593g, null);
            m2.j(eVar.f363597k, "TXLivePlayer:receive first frame", null);
        } else if (i16 == 2004 && (j1Var = k1.f230397d) != null) {
            j1Var.f230378f = SystemClock.elapsedRealtime();
        }
    }
}

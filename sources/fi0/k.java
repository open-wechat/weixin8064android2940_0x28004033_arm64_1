package fi0;

import android.hardware.display.VirtualDisplay;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.h0;

/* loaded from: classes12.dex */
public final class k extends VirtualDisplay.Callback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h0 f229474a;

    public k(h0 h0Var) {
        this.f229474a = h0Var;
    }

    @Override // android.hardware.display.VirtualDisplay.Callback
    public void onPaused() {
        super.onPaused();
        m2.j("FinderLiveScreenRecordHelper", "#createRecorder.VirtualDisplay.onPaused", null);
    }

    @Override // android.hardware.display.VirtualDisplay.Callback
    public void onResumed() {
        List list;
        Iterator it;
        super.onResumed();
        m2.j("FinderLiveScreenRecordHelper", "#createRecorder.VirtualDisplay.onResumed", null);
        h hVar = (h) this.f229474a.f292782d;
        if (hVar == null || (list = hVar.f229452k) == null || (it = list.iterator()) == null) {
            return;
        }
        while (it.hasNext()) {
            ((di5.a) it.next()).invoke();
        }
    }

    @Override // android.hardware.display.VirtualDisplay.Callback
    public void onStopped() {
        super.onStopped();
        m2.j("FinderLiveScreenRecordHelper", "#createRecorder.VirtualDisplay.onStopped", null);
    }
}

package by0;

import android.content.Context;
import android.view.OrientationEventListener;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class c extends OrientationEventListener {

    /* renamed from: a, reason: collision with root package name */
    public a f18631a;

    /* renamed from: b, reason: collision with root package name */
    public final int f18632b;

    /* renamed from: c, reason: collision with root package name */
    public final b f18633c;

    public c(Context context, b bVar) {
        super(context);
        this.f18631a = a.NONE;
        this.f18632b = 45;
        this.f18633c = bVar;
        m2.j("MicroMsg.OrientationListenerHelper", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, null);
    }

    @Override // android.view.OrientationEventListener
    public void disable() {
        super.disable();
        this.f18631a = a.NONE;
    }

    @Override // android.view.OrientationEventListener
    public void enable() {
        super.enable();
    }

    @Override // android.view.OrientationEventListener
    public void onOrientationChanged(int i16) {
        if (i16 == -1) {
            return;
        }
        a aVar = this.f18631a;
        int i17 = this.f18632b;
        a aVar2 = ((i16 < 360 - i17 || i16 >= 360) && (i16 < 0 || i16 > i17 + 0)) ? (i16 < 270 - i17 || i16 > i17 + 270) ? (i16 < 180 - i17 || i16 > i17 + 180) ? (i16 < 90 - i17 || i16 > i17 + 90) ? aVar : a.REVERSE_LANDSCAPE : a.REVERSE_PORTRAIT : a.LANDSCAPE : a.PORTRAIT;
        if (aVar2 != aVar) {
            b bVar = this.f18633c;
            if (bVar != null && aVar != a.NONE) {
                bVar.a(aVar, aVar2);
            }
            this.f18631a = aVar2;
        }
    }
}

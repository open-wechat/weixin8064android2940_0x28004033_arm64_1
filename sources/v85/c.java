package v85;

import android.content.res.Configuration;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes3.dex */
public final class c extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f f380246d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(f fVar) {
        super(0);
        this.f380246d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        this.f380246d.getClass();
        Configuration configuration = a3.f181960a.getResources().getConfiguration();
        o.f(configuration, "getConfiguration(...)");
        Object systemService = a3.f181960a.getSystemService("window");
        o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        int rotation = ((WindowManager) systemService).getDefaultDisplay().getRotation();
        int i16 = 2;
        if (((rotation != 0 && rotation != 2) || configuration.orientation != 2) && ((rotation != 1 && rotation != 3) || configuration.orientation != 1)) {
            i16 = 1;
        }
        Integer numValueOf = Integer.valueOf(i16);
        m2.j("MicroMsg.VoIPMPDeviceController", "naturalDefaultOrientation " + numValueOf.intValue(), null);
        return numValueOf;
    }
}

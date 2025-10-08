package be3;

import android.util.Range;
import com.tencent.mm.sdk.platformtools.m2;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes13.dex */
public final class i implements ui3.t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y f14751a;

    public i(y yVar) {
        this.f14751a = yVar;
    }

    @Override // ui3.t
    public void a(int i16, Range zoomRange) throws NoSuchAlgorithmException {
        kotlin.jvm.internal.o.g(zoomRange, "zoomRange");
        m2.j("MicroMsg.PalmPrintCameraSettingUIC", "[onOpenFinish] ret: " + i16 + ", zoomRange\uff1a" + zoomRange, null);
        if (i16 != 0) {
            y yVar = this.f14751a;
            yVar.f14811n.set(true);
            ae3.g.f2712a.i(yVar.getActivity(), 80002, "ERR_PALM_INIT_CAMERA", (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
        }
    }
}

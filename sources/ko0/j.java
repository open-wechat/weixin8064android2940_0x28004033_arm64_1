package ko0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;

/* loaded from: classes12.dex */
public final class j extends th5.a implements q0 {

    /* renamed from: d */
    public final /* synthetic */ m f291776d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(p0 p0Var, m mVar) {
        super(p0Var);
        this.f291776d = mVar;
    }

    @Override // kotlinx.coroutines.q0
    public void handleException(th5.l lVar, Throwable th6) {
        this.f291776d.b();
        m2.e("MJAudioTaskManager", "Error occurred: " + th6.getMessage(), th6);
    }
}

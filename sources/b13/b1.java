package b13;

import com.tencent.mm.plugin.location.ui.VolumeMeter;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VolumeMeter f10982d;

    public b1(VolumeMeter volumeMeter) {
        this.f10982d = volumeMeter;
    }

    @Override // java.lang.Runnable
    public void run() {
        q3 q3Var = new q3();
        VolumeMeter volumeMeter = this.f10982d;
        volumeMeter.f136010n = q3Var;
        q3Var.post(volumeMeter);
    }
}

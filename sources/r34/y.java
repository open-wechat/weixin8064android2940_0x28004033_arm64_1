package r34;

import android.os.Looper;
import com.tencent.mm.plugin.talkroom.component.ILiveConEngineCallback_AIDL;
import com.tencent.mm.plugin.talkroom.component.v2engine;
import com.tencent.mm.sdk.platformtools.q3;
import eo.d0;

/* loaded from: classes11.dex */
public class y extends b {

    /* renamed from: f, reason: collision with root package name */
    public final q3 f341829f = new q3(Looper.getMainLooper());

    /* renamed from: e, reason: collision with root package name */
    public final v2engine f341828e = new v2engine();

    static {
        lb0.p.a();
        y.class.getClassLoader();
        d0.n("voipMain");
    }

    @Override // r34.c
    public int T4(ILiveConEngineCallback_AIDL iLiveConEngineCallback_AIDL, int i16, int i17, int i18, long j16, int[] iArr, int[] iArr2, int i19, String[] strArr) {
        short[] sArr = new short[iArr2.length];
        for (int i26 = 0; i26 < iArr2.length; i26++) {
            sArr[i26] = (short) iArr2[i26];
        }
        return ((Integer) new u(this, 3000L, -99999, strArr, iArr2, iLiveConEngineCallback_AIDL, i16, i17, i18, j16, i19).a(this.f341829f)).intValue();
    }

    @Override // r34.c
    public n U5(h hVar) {
        return (n) new w(this, 3000L, null, hVar).a(this.f341829f);
    }

    @Override // r34.c
    public int Vf(int i16) {
        return ((Integer) new r(this, 3000L, -99999, i16).a(this.f341829f)).intValue();
    }

    @Override // r34.c
    public int W7() {
        return ((Integer) new q(this, 3000L, -99999).a(this.f341829f)).intValue();
    }

    @Override // r34.c
    public k Y3() {
        return (k) new x(this, 3000L, null).a(this.f341829f);
    }

    @Override // r34.c
    public int a7() {
        return ((Integer) new t(this, 30000L, -99999).a(this.f341829f)).intValue();
    }

    @Override // r34.c
    public int hg() {
        return ((Integer) new s(this, 3000L, -99999).a(this.f341829f)).intValue();
    }

    @Override // r34.c
    public byte[] v1(int[] iArr, String str) {
        return (byte[]) new v(this, 3000L, null, iArr, str).a(this.f341829f);
    }
}

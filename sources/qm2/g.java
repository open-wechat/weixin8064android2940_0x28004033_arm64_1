package qm2;

import ah0.v;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;
import java.lang.reflect.Proxy;

/* loaded from: classes9.dex */
public final class g implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dm.j f338098d;

    public g() throws IllegalArgumentException {
        if (!dm.j.class.isInterface()) {
            throw new IllegalArgumentException("T must be an interface".toString());
        }
        Object objNewProxyInstance = Proxy.newProxyInstance(dm.j.class.getClassLoader(), new Class[]{dm.j.class}, v.f3297b);
        if (objNewProxyInstance == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.tencent.mm.cdn.keep_TaskInfo.TaskCallback");
        }
        this.f338098d = (dm.j) objNewProxyInstance;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
        this.f338098d.N(str, byteArrayOutputStream);
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        StringBuilder sb6 = new StringBuilder("[preUploadCallback] mediaId:");
        sb6.append(str);
        sb6.append(" startRet:");
        sb6.append(i16);
        sb6.append(" sceneResult:");
        sb6.append(gVar != null ? gVar.toString() : null);
        m2.j("LogPost.FinderMediaUploadManager", sb6.toString(), null);
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return this.f338098d.w(str, bArr);
    }
}

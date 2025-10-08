package my2;

import com.tencent.ilink.NetworkManager;

/* loaded from: classes8.dex */
public final class t implements NetworkManager.RequestCheckResourceCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f307762a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f307763b;

    public t(v vVar, long j16) {
        this.f307762a = vVar;
        this.f307763b = j16;
    }

    @Override // com.tencent.ilink.NetworkManager.RequestCheckResourceCallback
    public final void complete(int i16, byte[] bArr) {
        this.f307762a.fa(this.f307763b, i16, bArr);
    }
}

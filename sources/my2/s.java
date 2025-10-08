package my2;

import com.tencent.ilink.NetworkManager;

/* loaded from: classes8.dex */
public final class s implements NetworkManager.RequestCheckResourceCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v f307760a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f307761b;

    public s(v vVar, long j16) {
        this.f307760a = vVar;
        this.f307761b = j16;
    }

    @Override // com.tencent.ilink.NetworkManager.RequestCheckResourceCallback
    public final void complete(int i16, byte[] bArr) {
        this.f307760a.fa(this.f307761b, i16, bArr);
    }
}

package hd;

import com.tencent.mars.cdn.CronetLogic;

/* loaded from: classes8.dex */
public class e implements CronetLogic.CronetTaskNetworkStateCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f260584a;

    public e(a aVar) {
        this.f260584a = aVar;
    }

    @Override // com.tencent.mars.cdn.CronetLogic.CronetTaskNetworkStateCallback
    public void onNetWeakChange(boolean z16) {
        x61.b.x(this.f260584a.F(), z16);
    }
}

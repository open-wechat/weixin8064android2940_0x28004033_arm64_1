package su4;

import android.os.Bundle;
import rd5.t0;

/* loaded from: classes10.dex */
public final class h implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f359249d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f359250e;

    public h(String str, i iVar) {
        this.f359249d = str;
        this.f359250e = iVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        ((t0) t0.f344539d).g(new g((Bundle) obj, this.f359249d, this.f359250e));
    }
}

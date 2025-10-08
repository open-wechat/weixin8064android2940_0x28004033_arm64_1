package je;

import com.tencent.mm.plugin.appbrand.x0;
import kotlin.jvm.internal.q;

/* loaded from: classes8.dex */
public final class j extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f279557d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar) {
        super(0);
        this.f279557d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f279557d;
        i iVar = new i(kVar);
        x0.a(kVar.f279558d, iVar);
        return iVar;
    }
}

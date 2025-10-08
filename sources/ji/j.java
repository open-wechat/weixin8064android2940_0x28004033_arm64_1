package ji;

import com.tencent.matrix.resource.processor.NativeForkAnalyzeProcessor$screenStateReceiver$2$1;

/* loaded from: classes11.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f280118d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.matrix.resource.watcher.f f280119e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, com.tencent.matrix.resource.watcher.f fVar) {
        super(0);
        this.f280118d = kVar;
        this.f280119e = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        return new NativeForkAnalyzeProcessor$screenStateReceiver$2$1(this);
    }
}

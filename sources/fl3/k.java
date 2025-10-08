package fl3;

import com.tencent.mm.sdk.storage.mvvm.MvvmStorage;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lfl3/k;", "Lcom/tencent/mm/sdk/storage/mvvm/MvvmStorage;", "Lfl3/o;", "Ljt4/b;", "dbProvider", "<init>", "(Ljt4/b;)V", "ui-repairer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class k extends MvvmStorage<o> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(jt4.b dbProvider) {
        super(dbProvider);
        kotlin.jvm.internal.o.g(dbProvider, "dbProvider");
    }

    @Override // com.tencent.mm.sdk.storage.mvvm.MvvmStorage, ht4.a1
    public String B3() {
        return "MicroMsg.DemoStorage";
    }
}

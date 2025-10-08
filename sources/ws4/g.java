package ws4;

import com.tencent.mm.sdk.event.pending.StoragePendingEventNotifier;
import com.tencent.mm.sdk.platformtools.q3;
import kotlin.jvm.internal.q;

/* loaded from: classes6.dex */
public final class g extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ StoragePendingEventNotifier f416945d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(StoragePendingEventNotifier storagePendingEventNotifier) {
        super(0);
        this.f416945d = storagePendingEventNotifier;
    }

    @Override // di5.a
    public Object invoke() {
        StoragePendingEventNotifier storagePendingEventNotifier = this.f416945d;
        f fVar = new f(storagePendingEventNotifier);
        ee5.b bVarA = (ee5.b) ee5.b.f220768e.get(storagePendingEventNotifier.f181901e);
        if (bVarA == null) {
            bVarA = ee5.b.a(storagePendingEventNotifier.f181901e);
        }
        q3 q3Var = new q3(bVarA, fVar);
        q3Var.setLogging(false);
        return q3Var;
    }
}

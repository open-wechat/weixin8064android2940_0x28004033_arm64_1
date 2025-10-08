package h42;

import android.os.Looper;
import android.os.Message;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes2.dex */
public final class g extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f258926a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(n nVar, Looper looper) {
        super(looper);
        this.f258926a = nVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        RecyclerView recyclerView;
        n nVar = this.f258926a;
        n.b(nVar);
        StringBuilder sb6 = new StringBuilder("handleMessage ");
        sb6.append(message != null ? Integer.valueOf(message.what) : null);
        m2.j("Finder.FinderFeedFlowEventSubscriber", sb6.toString(), null);
        if (message != null) {
            int i16 = message.what;
            if (i16 != 0) {
                if (i16 == 1 && (recyclerView = nVar.f258949m) != null) {
                    nVar.g(recyclerView, 9);
                    return;
                }
                return;
            }
            RecyclerView recyclerView2 = nVar.f258949m;
            if (recyclerView2 != null) {
                nVar.g(recyclerView2, 5);
            }
        }
    }
}

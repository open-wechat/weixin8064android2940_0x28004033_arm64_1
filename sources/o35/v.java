package o35;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.c0;
import oh5.f0;
import ph5.d0;

/* loaded from: classes2.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f316435d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w f316436e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c0 f316437f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ b0 f316438g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c2 f316439h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f316440i;

    public v(List list, w wVar, c0 c0Var, b0 b0Var, c2 c2Var, RecyclerView recyclerView) {
        this.f316435d = list;
        this.f316436e = wVar;
        this.f316437f = c0Var;
        this.f316438g = b0Var;
        this.f316439h = c2Var;
        this.f316440i = recyclerView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object objM311constructorimpl;
        b0 b0Var = this.f316438g;
        List<int[]> list = this.f316435d;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Result.Companion companion = Result.INSTANCE;
            for (int[] iArr : list) {
                if (this.f316437f.f292771d) {
                    return;
                }
                int i16 = iArr[1];
                ConcurrentLinkedDeque concurrentLinkedDeque = (ConcurrentLinkedDeque) b0Var.f316377c.get(Integer.valueOf(iArr[0]));
                int size = concurrentLinkedDeque != null ? concurrentLinkedDeque.size() : 0;
                if (i16 > 0 && size < i16) {
                    int i17 = i16 - size;
                    for (int i18 = 0; i18 < i17; i18++) {
                        h3 h3VarCreateViewHolder = this.f316439h.createViewHolder(this.f316440i, iArr[0]);
                        kotlin.jvm.internal.o.f(h3VarCreateViewHolder, "createViewHolder(...)");
                        b0Var.d(h3VarCreateViewHolder);
                    }
                }
            }
            StringBuilder sb6 = new StringBuilder();
            sb6.append("[supportPreCreateView] cost=");
            sb6.append(System.currentTimeMillis() - jCurrentTimeMillis);
            sb6.append("ms types=");
            ArrayList arrayList = new ArrayList(d0.q(list, 10));
            for (int[] iArr2 : list) {
                arrayList.add(iArr2[0] + " => " + iArr2[1]);
            }
            sb6.append(arrayList);
            sb6.append(" tag=");
            sb6.append(this.f316436e.hashCode());
            m2.j("DynamicViewCacheEx", sb6.toString(), null);
            objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.n("DynamicViewCacheEx", thM314exceptionOrNullimpl, "", new Object[0]);
        }
    }
}

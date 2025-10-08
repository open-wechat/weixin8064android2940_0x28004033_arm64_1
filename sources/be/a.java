package be;

import com.tencent.mm.plugin.appbrand.jsruntime.x;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes8.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h f14674d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(h hVar) {
        super(0);
        this.f14674d = hVar;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList;
        h hVar = this.f14674d;
        synchronized (hVar) {
            arrayList = new ArrayList(hVar.f14688i);
            arrayList.addAll(hVar.f14689m);
            hVar.f14688i.clear();
            hVar.f14689m.clear();
        }
        m2.j("WorkerNativeJsRuntimeWrapper", "postCleanupJob count:" + arrayList.size(), null);
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            x xVar = (x) arrayList.get(i16);
            if (xVar != null) {
                xVar.onDestroy();
            }
        }
        return f0.f319900a;
    }
}

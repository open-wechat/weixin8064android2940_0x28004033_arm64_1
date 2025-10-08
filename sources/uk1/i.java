package uk1;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.modelsimple.j0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import wq4.sz2;
import wq4.wn3;

/* loaded from: classes6.dex */
public final class i implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Continuation f373582d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashMap f373583e;

    public i(Continuation continuation, HashMap map) {
        this.f373582d = continuation;
        this.f373583e = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        m2.j("MicroMsg.Preload.TmplInfoManager", "[processTmplInfo]errType:%d, errCode:%d errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        n1Var.setHasCallbackToQueue(true);
        Continuation continuation = this.f373582d;
        try {
            if (i16 != 0 || i17 != 0) {
                continuation.resumeWith(Result.m311constructorimpl(""));
                return;
            }
            j0 j0Var = (j0) ((q20.k) n1Var);
            LinkedList<wn3> linkedList = ((sz2) j0Var.f67210e.f66621b.f66604a).f410315x;
            o.f(linkedList, "getHttpHeader(...)");
            HashMap map = this.f373583e;
            for (wn3 wn3Var : linkedList) {
                String str2 = wn3Var.f413561d;
                if (!(str2 == null || str2.length() == 0)) {
                    String str3 = wn3Var.f413562e;
                    if (!(str3 == null || str3.length() == 0)) {
                        String Key = wn3Var.f413561d;
                        o.f(Key, "Key");
                        String Value = wn3Var.f413562e;
                        o.f(Value, "Value");
                        map.put(Key, Value);
                    }
                }
            }
            Result.Companion companion = Result.INSTANCE;
            continuation.resumeWith(Result.m311constructorimpl(j0Var.S()));
        } catch (Exception e16) {
            m2.e("MicroMsg.Preload.TmplInfoManager", "NetSceneGetA8Key ex " + e16.getMessage(), null);
        }
    }
}

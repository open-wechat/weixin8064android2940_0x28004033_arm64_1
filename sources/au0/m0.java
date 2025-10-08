package au0;

import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes10.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f9225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f9226e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(long j16, LinkedList linkedList) {
        super(1);
        this.f9225d = j16;
        this.f9226e = linkedList;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map.Entry it = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(it, "it");
        if (this.f9225d - ((l0) it.getValue()).f9221c < 600000) {
            return Boolean.FALSE;
        }
        this.f9226e.add(it.getValue());
        return Boolean.TRUE;
    }
}

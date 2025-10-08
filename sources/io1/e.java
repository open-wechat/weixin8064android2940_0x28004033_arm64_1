package io1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.support.CancellationSignal;
import java.util.List;

/* loaded from: classes10.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f271508d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f271509e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f271510f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(List list, CancellationSignal cancellationSignal, List list2) {
        super(0);
        this.f271508d = list;
        this.f271509e = cancellationSignal;
        this.f271510f = list2;
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.C2CWildFileCleaner", "cleanWildFunctions record", null);
        List list = this.f271508d;
        if (!list.isEmpty()) {
            m.f271586a.e(this.f271509e, list, this.f271510f);
        }
        return oh5.f0.f319900a;
    }
}

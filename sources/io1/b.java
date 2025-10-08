package io1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.support.CancellationSignal;
import java.security.NoSuchAlgorithmException;
import java.util.List;

/* loaded from: classes10.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f271487d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f271488e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f271489f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(List list, CancellationSignal cancellationSignal, List list2) {
        super(0);
        this.f271487d = list;
        this.f271488e = cancellationSignal;
        this.f271489f = list2;
    }

    @Override // di5.a
    public Object invoke() throws NoSuchAlgorithmException {
        m2.j("MicroMsg.C2CWildFileCleaner", "cleanWildFunctions image", null);
        List list = this.f271487d;
        if (!list.isEmpty()) {
            m.f271586a.d(this.f271488e, list, this.f271489f);
        }
        return oh5.f0.f319900a;
    }
}

package io1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.support.CancellationSignal;
import java.security.NoSuchAlgorithmException;
import java.util.List;

/* loaded from: classes10.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f271497d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f271498e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f271499f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(List list, CancellationSignal cancellationSignal, List list2) {
        super(0);
        this.f271497d = list;
        this.f271498e = cancellationSignal;
        this.f271499f = list2;
    }

    @Override // di5.a
    public Object invoke() throws NoSuchAlgorithmException {
        m2.j("MicroMsg.C2CWildFileCleaner", "cleanWildFunctions video", null);
        List list = this.f271497d;
        if (!list.isEmpty()) {
            m.f271586a.f(this.f271498e, list, this.f271499f);
        }
        return oh5.f0.f319900a;
    }
}

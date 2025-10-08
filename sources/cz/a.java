package cz;

import com.tencent.wcdb.core.Handle;
import com.tencent.wcdb.core.Transaction;

/* loaded from: classes8.dex */
public final class a implements Transaction {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f206904a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f206905b;

    public a(di5.l lVar, e eVar) {
        this.f206904a = lVar;
        this.f206905b = eVar;
    }

    @Override // com.tencent.wcdb.core.Transaction
    public final boolean insideTransaction(Handle it) {
        kotlin.jvm.internal.o.g(it, "it");
        return ((Boolean) this.f206904a.invoke(this.f206905b)).booleanValue();
    }
}

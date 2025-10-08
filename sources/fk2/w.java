package fk2;

import com.tencent.mm.plugin.finder.storage.e30;

/* loaded from: classes2.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e30 f230672d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(e30 e30Var) {
        super(1);
        this.f230672d = e30Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(((e30) obj).field_localId == this.f230672d.field_localId);
    }
}

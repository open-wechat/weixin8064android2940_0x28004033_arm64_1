package iu1;

import java.util.List;

/* loaded from: classes.dex */
public final class v extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f272524d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(di5.l lVar, List list) {
        super(1);
        this.f272524d = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        this.f272524d.get(((Number) obj).intValue());
        return null;
    }
}

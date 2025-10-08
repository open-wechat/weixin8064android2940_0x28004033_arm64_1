package dk2;

import kotlin.jvm.internal.q;
import wq4.zv2;

/* loaded from: classes3.dex */
public final class c extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f212096d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(int i16) {
        super(1);
        this.f212096d = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(((zv2) obj).getInteger(0) == this.f212096d);
    }
}

package th1;

import java.util.HashSet;

/* loaded from: classes.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashSet f364495d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(HashSet hashSet) {
        super(1);
        this.f364495d = hashSet;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(!this.f364495d.contains(((fs2.w) obj).f233145e));
    }
}

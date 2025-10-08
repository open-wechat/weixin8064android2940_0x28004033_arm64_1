package e42;

import com.tencent.mm.autogen.events.FinderNativeDramaUnlockEvent;
import kotlin.jvm.internal.q;
import wq4.r04;

/* loaded from: classes2.dex */
public final class d extends q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderNativeDramaUnlockEvent f218456d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(FinderNativeDramaUnlockEvent finderNativeDramaUnlockEvent) {
        super(1);
        this.f218456d = finderNativeDramaUnlockEvent;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return Boolean.valueOf(((r04) obj).getLong(0) == this.f218456d.f51654g.f213659a);
    }
}

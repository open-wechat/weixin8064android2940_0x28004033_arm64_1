package sw0;

import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import di5.p;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes13.dex */
public final class c extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f359381d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f359382e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f359383f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(boolean z16, boolean z17, boolean z18) {
        super(2);
        this.f359381d = z16;
        this.f359382e = z17;
        this.f359383f = z18;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SubscribeMsgTmpItem subscribeMsgTmpItem = (SubscribeMsgTmpItem) obj;
        SubscribeMsgTmpItem toUpdateItem = (SubscribeMsgTmpItem) obj2;
        kotlin.jvm.internal.o.g(toUpdateItem, "toUpdateItem");
        if (subscribeMsgTmpItem != null) {
            if (this.f359381d) {
                subscribeMsgTmpItem.f67687m = toUpdateItem.f67687m;
                subscribeMsgTmpItem.f67695u = toUpdateItem.f67695u;
                subscribeMsgTmpItem.f67694t = toUpdateItem.f67694t;
                subscribeMsgTmpItem.f67698x = toUpdateItem.f67698x;
                subscribeMsgTmpItem.f67697w = toUpdateItem.f67697w;
            }
            if (this.f359382e) {
                subscribeMsgTmpItem.f67689o = toUpdateItem.f67689o;
            }
            if (this.f359383f) {
                subscribeMsgTmpItem.f67688n = toUpdateItem.f67688n;
            }
        }
        return f0.f319900a;
    }
}

package pv;

import com.tencent.pigeon.biz_base.ContactInfo;
import kotlin.Result;

/* loaded from: classes8.dex */
public final class w1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f331019d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(di5.l lVar) {
        super(1);
        this.f331019d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ContactInfo contactInfo = (ContactInfo) obj;
        kotlin.jvm.internal.o.g(contactInfo, "contactInfo");
        this.f331019d.invoke(Result.m310boximpl(Result.m311constructorimpl(contactInfo)));
        return oh5.f0.f319900a;
    }
}

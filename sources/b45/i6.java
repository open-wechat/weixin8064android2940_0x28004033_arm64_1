package b45;

import com.tencent.mm.opensdk.modelmsg.WXImageObject;

/* loaded from: classes4.dex */
public final class i6 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXImageObject f12140d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f12141e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(WXImageObject wXImageObject, di5.l lVar) {
        super(2);
        this.f12140d = wXImageObject;
        this.f12141e = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        if (iIntValue == 2) {
            this.f12140d.imagePath = str;
        }
        this.f12141e.invoke(Integer.valueOf(iIntValue));
        return oh5.f0.f319900a;
    }
}

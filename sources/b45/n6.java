package b45;

import com.tencent.mm.opensdk.modelmsg.WXAppExtendObject;

/* loaded from: classes4.dex */
public final class n6 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXAppExtendObject f12225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f12226e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n6(WXAppExtendObject wXAppExtendObject, di5.l lVar) {
        super(2);
        this.f12225d = wXAppExtendObject;
        this.f12226e = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        if (iIntValue == 2) {
            this.f12225d.filePath = str;
        }
        this.f12226e.invoke(Integer.valueOf(iIntValue));
        return oh5.f0.f319900a;
    }
}

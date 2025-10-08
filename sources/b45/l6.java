package b45;

import com.tencent.mm.opensdk.modelmsg.WXVideoFileObject;

/* loaded from: classes4.dex */
public final class l6 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXVideoFileObject f12191d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f12192e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6(WXVideoFileObject wXVideoFileObject, di5.l lVar) {
        super(2);
        this.f12191d = wXVideoFileObject;
        this.f12192e = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        if (iIntValue == 2) {
            this.f12191d.filePath = str;
        }
        this.f12192e.invoke(Integer.valueOf(iIntValue));
        return oh5.f0.f319900a;
    }
}

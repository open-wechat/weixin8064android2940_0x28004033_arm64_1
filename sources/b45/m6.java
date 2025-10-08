package b45;

import com.tencent.mm.opensdk.modelmsg.WXGameVideoFileObject;

/* loaded from: classes7.dex */
public final class m6 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXGameVideoFileObject f12208d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f12209e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m6(WXGameVideoFileObject wXGameVideoFileObject, di5.l lVar) {
        super(2);
        this.f12208d = wXGameVideoFileObject;
        this.f12209e = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        if (iIntValue == 2) {
            this.f12208d.filePath = str;
        }
        this.f12209e.invoke(Integer.valueOf(iIntValue));
        return oh5.f0.f319900a;
    }
}

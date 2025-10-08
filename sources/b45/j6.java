package b45;

import com.tencent.mm.opensdk.modelmsg.WXFileObject;

/* loaded from: classes7.dex */
public final class j6 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXFileObject f12158d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f12159e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j6(WXFileObject wXFileObject, di5.l lVar) {
        super(2);
        this.f12158d = wXFileObject;
        this.f12159e = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        if (iIntValue == 2) {
            this.f12158d.filePath = str;
        }
        this.f12159e.invoke(Integer.valueOf(iIntValue));
        return oh5.f0.f319900a;
    }
}

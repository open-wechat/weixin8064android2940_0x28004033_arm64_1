package b45;

import com.tencent.mm.opensdk.modelmsg.WXEmojiObject;

/* loaded from: classes7.dex */
public final class k6 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXEmojiObject f12178d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f12179e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k6(WXEmojiObject wXEmojiObject, di5.l lVar) {
        super(2);
        this.f12178d = wXEmojiObject;
        this.f12179e = lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String str = (String) obj2;
        if (iIntValue == 2) {
            this.f12178d.emojiPath = str;
        }
        this.f12179e.invoke(Integer.valueOf(iIntValue));
        return oh5.f0.f319900a;
    }
}

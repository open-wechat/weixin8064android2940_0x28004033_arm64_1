package qu1;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiGroupInfo;

/* loaded from: classes10.dex */
public final class k extends p {

    /* renamed from: a, reason: collision with root package name */
    public final EmojiGroupInfo f340209a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(EmojiGroupInfo groupInfo) {
        super(0);
        kotlin.jvm.internal.o.g(groupInfo, "groupInfo");
        this.f340209a = groupInfo;
    }

    @Override // qu1.i
    public String a() {
        EmojiGroupInfo emojiGroupInfo = this.f340209a;
        if (x8.K0(emojiGroupInfo.field_packIconUrl)) {
            String str = emojiGroupInfo.field_packGrayIconUrl;
            return str == null ? "" : str;
        }
        String str2 = emojiGroupInfo.field_packIconUrl;
        kotlin.jvm.internal.o.f(str2, "getPackIconUrl(...)");
        return str2;
    }

    @Override // qu1.i
    public String b() {
        String str = this.f340209a.field_productID;
        return str == null ? "" : str;
    }

    @Override // qu1.i
    public String c() {
        String str = this.f340209a.field_packName;
        return str == null ? "" : str;
    }
}

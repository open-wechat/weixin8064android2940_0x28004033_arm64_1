package up;

import com.tencent.mm.storage.emotion.EmojiGroupInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class a implements sj0.c {

    /* renamed from: d, reason: collision with root package name */
    public final EmojiGroupInfo f374645d;

    public a(EmojiGroupInfo groupInfo) {
        o.g(groupInfo, "groupInfo");
        this.f374645d = groupInfo;
    }

    @Override // sj0.c
    public String m() {
        String str = this.f374645d.field_productID;
        o.f(str, "getProductID(...)");
        return str;
    }
}

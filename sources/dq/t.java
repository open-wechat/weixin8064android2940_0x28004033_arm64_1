package dq;

import com.tencent.mm.storage.emotion.EmojiGroupInfo;

/* loaded from: classes10.dex */
public final class t extends r {

    /* renamed from: b */
    public final EmojiGroupInfo f215395b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(int i16, EmojiGroupInfo info) {
        super(i16);
        kotlin.jvm.internal.o.g(info, "info");
        this.f215395b = info;
    }

    @Override // dq.r
    public String c() {
        String str = this.f215395b.field_productID;
        return str == null ? "" : str;
    }

    @Override // dq.r
    public String d() {
        String str = this.f215395b.field_packGrayIconUrl;
        return str == null ? "" : str;
    }

    @Override // dq.r
    public String e() {
        String str = this.f215395b.field_packName;
        return str == null ? "" : str;
    }

    @Override // dq.r
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}

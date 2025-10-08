package qe0;

import com.tencent.mm.api.IEmojiInfo;

/* loaded from: classes3.dex */
public final class m extends n {

    /* renamed from: b, reason: collision with root package name */
    public final l f335910b;

    /* renamed from: c, reason: collision with root package name */
    public p f335911c;

    /* renamed from: d, reason: collision with root package name */
    public final IEmojiInfo f335912d;

    /* renamed from: e, reason: collision with root package name */
    public gf0.f f335913e;

    /* renamed from: f, reason: collision with root package name */
    public final String f335914f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(l editType, p handleType, IEmojiInfo emojiInfo, gf0.f fVar, String str) {
        super(editType, handleType, str, fVar);
        kotlin.jvm.internal.o.g(editType, "editType");
        kotlin.jvm.internal.o.g(handleType, "handleType");
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        this.f335910b = editType;
        this.f335911c = handleType;
        this.f335912d = emojiInfo;
        this.f335913e = fVar;
        this.f335914f = str;
    }

    @Override // qe0.n
    public gf0.f a() {
        return this.f335913e;
    }

    @Override // qe0.n
    public p b() {
        return this.f335911c;
    }

    @Override // qe0.n
    public String c() {
        return this.f335914f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f335910b == mVar.f335910b && this.f335911c == mVar.f335911c && kotlin.jvm.internal.o.b(this.f335912d, mVar.f335912d) && kotlin.jvm.internal.o.b(this.f335913e, mVar.f335913e) && kotlin.jvm.internal.o.b(this.f335914f, mVar.f335914f);
    }

    public int hashCode() {
        int iHashCode = ((((this.f335910b.hashCode() * 31) + this.f335911c.hashCode()) * 31) + this.f335912d.hashCode()) * 31;
        gf0.f fVar = this.f335913e;
        int iHashCode2 = (iHashCode + (fVar == null ? 0 : fVar.hashCode())) * 31;
        String str = this.f335914f;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "EmojiEditData(editType=" + this.f335910b + ", handleType=" + this.f335911c + ", emojiInfo=" + this.f335912d + ", emojiItem=" + this.f335913e + ", lastEditId=" + this.f335914f + ')';
    }
}

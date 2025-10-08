package aq;

import com.tencent.mm.storage.emotion.EmojiInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final EmojiInfo f8674a;

    /* renamed from: b, reason: collision with root package name */
    public final String f8675b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f8676c;

    /* renamed from: d, reason: collision with root package name */
    public final String f8677d;

    /* renamed from: e, reason: collision with root package name */
    public final String f8678e;

    /* renamed from: f, reason: collision with root package name */
    public final String f8679f;

    /* renamed from: g, reason: collision with root package name */
    public final int f8680g;

    public c(EmojiInfo emojiInfo, String verifyMd5, boolean z16, String aesKey, String path, String tempPath, int i16) {
        o.g(emojiInfo, "emojiInfo");
        o.g(verifyMd5, "verifyMd5");
        o.g(aesKey, "aesKey");
        o.g(path, "path");
        o.g(tempPath, "tempPath");
        this.f8674a = emojiInfo;
        this.f8675b = verifyMd5;
        this.f8676c = z16;
        this.f8677d = aesKey;
        this.f8678e = path;
        this.f8679f = tempPath;
        this.f8680g = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return o.b(this.f8674a, cVar.f8674a) && o.b(this.f8675b, cVar.f8675b) && this.f8676c == cVar.f8676c && o.b(this.f8677d, cVar.f8677d) && o.b(this.f8678e, cVar.f8678e) && o.b(this.f8679f, cVar.f8679f) && this.f8680g == cVar.f8680g;
    }

    public int hashCode() {
        return (((((((((((this.f8674a.hashCode() * 31) + this.f8675b.hashCode()) * 31) + Boolean.hashCode(this.f8676c)) * 31) + this.f8677d.hashCode()) * 31) + this.f8678e.hashCode()) * 31) + this.f8679f.hashCode()) * 31) + Integer.hashCode(this.f8680g);
    }

    public String toString() {
        return "EmojiVerifyConfig(emojiInfo=" + this.f8674a + ", verifyMd5=" + this.f8675b + ", needDecrypt=" + this.f8676c + ", aesKey=" + this.f8677d + ", path=" + this.f8678e + ", tempPath=" + this.f8679f + ", fetcherType=" + this.f8680g + ')';
    }
}

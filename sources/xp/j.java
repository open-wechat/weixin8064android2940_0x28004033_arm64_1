package xp;

import com.tencent.mm.storage.emotion.EmojiInfo;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public final EmojiInfo f425763a;

    /* renamed from: b, reason: collision with root package name */
    public final String f425764b;

    /* renamed from: c, reason: collision with root package name */
    public final String f425765c;

    /* renamed from: d, reason: collision with root package name */
    public final String f425766d;

    /* renamed from: e, reason: collision with root package name */
    public final int f425767e;

    public j(EmojiInfo emojiInfo, String url, String path, String authKey, int i16) {
        o.g(emojiInfo, "emojiInfo");
        o.g(url, "url");
        o.g(path, "path");
        o.g(authKey, "authKey");
        this.f425763a = emojiInfo;
        this.f425764b = url;
        this.f425765c = path;
        this.f425766d = authKey;
        this.f425767e = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return o.b(this.f425763a, jVar.f425763a) && o.b(this.f425764b, jVar.f425764b) && o.b(this.f425765c, jVar.f425765c) && o.b(this.f425766d, jVar.f425766d) && this.f425767e == jVar.f425767e;
    }

    public int hashCode() {
        return (((((((this.f425763a.hashCode() * 31) + this.f425764b.hashCode()) * 31) + this.f425765c.hashCode()) * 31) + this.f425766d.hashCode()) * 31) + Integer.hashCode(this.f425767e);
    }

    public String toString() {
        return "EmojiFetcherConfig(emojiInfo=" + this.f425763a + ", url=" + this.f425764b + ", path=" + this.f425765c + ", authKey=" + this.f425766d + ", fetcherType=" + this.f425767e + ')';
    }
}

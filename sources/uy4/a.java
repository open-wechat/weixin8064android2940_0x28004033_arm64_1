package uy4;

import com.eclipsesource.mmv8.Platform;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    public static final a f376932e;

    /* renamed from: f, reason: collision with root package name */
    public static final a f376933f;

    /* renamed from: g, reason: collision with root package name */
    public static final a f376934g;

    /* renamed from: h, reason: collision with root package name */
    public static final a f376935h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ a[] f376936i;

    /* renamed from: d, reason: collision with root package name */
    public final String f376937d;

    static {
        a aVar = new a("QuoteFromEmoji", 0, "handleEmojiQuoteMsgFillingFrom");
        a aVar2 = new a("QuoteFromVoice", 1, "handleVoiceQuoteMsgFillingFrom");
        f376932e = aVar2;
        a aVar3 = new a("QuoteFromImg", 2, "handleImgQuoteMsgFillingFrom");
        f376933f = aVar3;
        a aVar4 = new a("QuoteFromVideo", 3, "handleVideoQuoteMsgFillingFrom");
        f376934g = aVar4;
        a aVar5 = new a("UnKnown", 4, Platform.UNKNOWN);
        f376935h = aVar5;
        a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5};
        f376936i = aVarArr;
        wh5.b.a(aVarArr);
    }

    public a(String str, int i16, String str2) {
        this.f376937d = str2;
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f376936i.clone();
    }
}

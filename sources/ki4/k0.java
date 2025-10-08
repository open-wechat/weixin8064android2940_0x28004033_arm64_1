package ki4;

/* loaded from: classes9.dex */
public final class k0 implements gi4.g {

    /* renamed from: h, reason: collision with root package name */
    public static final j0 f290424h = new j0(null);

    /* renamed from: a, reason: collision with root package name */
    public final String f290425a;

    /* renamed from: b, reason: collision with root package name */
    public final String f290426b;

    /* renamed from: c, reason: collision with root package name */
    public y f290427c;

    /* renamed from: d, reason: collision with root package name */
    public q f290428d;

    /* renamed from: e, reason: collision with root package name */
    public final String f290429e;

    /* renamed from: f, reason: collision with root package name */
    public final String f290430f;

    /* renamed from: g, reason: collision with root package name */
    public String f290431g;

    public k0(String str, String str2, String str3, String str4, y yVar, String str5, int i16, String str6, int i17, int i18, q qVar, int i19, int i26, long j16, int i27, String str7, String str8, String str9, int i28, int i29, kotlin.jvm.internal.i iVar) {
        String word = (i29 & 1) != 0 ? "" : str;
        String query = (i29 & 2) != 0 ? "" : str2;
        String tagTitle = (i29 & 4) != 0 ? "" : str3;
        String tagColor = (i29 & 8) != 0 ? "" : str4;
        y yVar2 = (i29 & 16) != 0 ? null : yVar;
        String requestId = (i29 & 32) != 0 ? "" : str5;
        String mixerCommonContext = (i29 & 128) != 0 ? "" : str6;
        q qVar2 = (i29 & 1024) == 0 ? qVar : null;
        String title = (32768 & i29) != 0 ? "" : str7;
        String docInfo = (65536 & i29) != 0 ? "" : str8;
        String imgUrl = (i29 & 131072) == 0 ? str9 : "";
        kotlin.jvm.internal.o.g(word, "word");
        kotlin.jvm.internal.o.g(query, "query");
        kotlin.jvm.internal.o.g(tagTitle, "tagTitle");
        kotlin.jvm.internal.o.g(tagColor, "tagColor");
        kotlin.jvm.internal.o.g(requestId, "requestId");
        kotlin.jvm.internal.o.g(mixerCommonContext, "mixerCommonContext");
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(docInfo, "docInfo");
        kotlin.jvm.internal.o.g(imgUrl, "imgUrl");
        this.f290425a = word;
        this.f290426b = tagTitle;
        this.f290427c = yVar2;
        this.f290428d = qVar2;
        this.f290429e = docInfo;
        this.f290430f = imgUrl;
    }

    @Override // gi4.g
    public String v() {
        return this.f290425a + '-' + this.f290426b + '-' + hashCode();
    }

    @Override // gi4.g
    public void w() {
    }
}

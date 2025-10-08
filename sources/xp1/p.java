package xp1;

/* loaded from: classes13.dex */
public enum p {
    NONE("", "", "", "", false, false),
    NOTEUL("<wx-ul>", "</wx-ul>", "<wx-li>", "</wx-li>", false, true),
    NOTEOL("<wx-ol>", "</wx-ol>", "<wx-li>", "</wx-li>", false, true),
    NOTETODO("", "", "<wn-todo checked=\"1\" >", "</wn-todo>", false, true);


    /* renamed from: d, reason: collision with root package name */
    public final String f425815d;

    /* renamed from: e, reason: collision with root package name */
    public final String f425816e;

    /* renamed from: f, reason: collision with root package name */
    public String f425817f;

    /* renamed from: g, reason: collision with root package name */
    public final String f425818g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f425819h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f425820i = false;

    p(String str, String str2, String str3, String str4, boolean z16, boolean z17) {
        this.f425815d = str;
        this.f425816e = str2;
        this.f425817f = str3;
        this.f425818g = str4;
        this.f425819h = z17;
    }

    public boolean h() {
        return this == NOTETODO;
    }
}

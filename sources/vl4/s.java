package vl4;

/* loaded from: classes13.dex */
public enum s {
    NONE("", "", "", "", false, false),
    NOTEUL("<wx-ul>", "</wx-ul>", "<wx-li>", "</wx-li>", false, true),
    NOTEOL("<wx-ol>", "</wx-ol>", "<wx-li>", "</wx-li>", false, true),
    NOTETODO("", "", "<wn-todo checked=\"1\" >", "</wn-todo>", false, true);


    /* renamed from: d, reason: collision with root package name */
    public final String f384396d;

    /* renamed from: e, reason: collision with root package name */
    public final String f384397e;

    /* renamed from: f, reason: collision with root package name */
    public String f384398f;

    /* renamed from: g, reason: collision with root package name */
    public final String f384399g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f384400h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f384401i = false;

    s(String str, String str2, String str3, String str4, boolean z16, boolean z17) {
        this.f384396d = str;
        this.f384397e = str2;
        this.f384398f = str3;
        this.f384399g = str4;
        this.f384400h = z17;
    }

    public boolean h() {
        return this == NOTETODO;
    }
}

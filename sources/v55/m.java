package v55;

import com.eclipsesource.mmv8.Platform;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class m {

    /* renamed from: e, reason: collision with root package name */
    public static final l f378935e;

    /* renamed from: f, reason: collision with root package name */
    public static final m f378936f;

    /* renamed from: g, reason: collision with root package name */
    public static final m f378937g;

    /* renamed from: h, reason: collision with root package name */
    public static final m f378938h;

    /* renamed from: i, reason: collision with root package name */
    public static final m f378939i;

    /* renamed from: m, reason: collision with root package name */
    public static final m f378940m;

    /* renamed from: n, reason: collision with root package name */
    public static final m f378941n;

    /* renamed from: o, reason: collision with root package name */
    public static final m f378942o;

    /* renamed from: p, reason: collision with root package name */
    public static final m f378943p;

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ m[] f378944q;

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ wh5.a f378945r;

    /* renamed from: d, reason: collision with root package name */
    public final String f378946d;

    static {
        m mVar = new m("IMAGE", 0, "image");
        f378936f = mVar;
        m mVar2 = new m("VIDEO", 1, "video");
        f378937g = mVar2;
        m mVar3 = new m("FILE", 2, "opendata");
        f378938h = mVar3;
        m mVar4 = new m("APP_MSG", 3, "appmsg");
        f378939i = mVar4;
        m mVar5 = new m("RECORD", 4, "record");
        f378940m = mVar5;
        m mVar6 = new m("EMOJI", 5, "emoji");
        f378941n = mVar6;
        m mVar7 = new m("AUDIO", 6, "audio");
        f378942o = mVar7;
        m mVar8 = new m("UNKNOWN", 7, Platform.UNKNOWN);
        f378943p = mVar8;
        m[] mVarArr = {mVar, mVar2, mVar3, mVar4, mVar5, mVar6, mVar7, mVar8};
        f378944q = mVarArr;
        f378945r = wh5.b.a(mVarArr);
        f378935e = new l(null);
    }

    public m(String str, int i16, String str2) {
        this.f378946d = str2;
    }

    public static m valueOf(String str) {
        return (m) Enum.valueOf(m.class, str);
    }

    public static m[] values() {
        return (m[]) f378944q.clone();
    }
}

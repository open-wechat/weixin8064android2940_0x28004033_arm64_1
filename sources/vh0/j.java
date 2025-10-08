package vh0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class j {

    /* renamed from: d, reason: collision with root package name */
    public static final j f381708d;

    /* renamed from: e, reason: collision with root package name */
    public static final j f381709e;

    /* renamed from: f, reason: collision with root package name */
    public static final j f381710f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ j[] f381711g;

    static {
        j jVar = new j("NO_LINK_MIC", 0);
        f381708d = jVar;
        j jVar2 = new j("AUDIO_LINK_MIC", 1);
        f381709e = jVar2;
        j jVar3 = new j("VIDEO_LINK_MIC", 2);
        f381710f = jVar3;
        j[] jVarArr = {jVar, jVar2, jVar3};
        f381711g = jVarArr;
        wh5.b.a(jVarArr);
    }

    public j(String str, int i16) {
    }

    public static j valueOf(String str) {
        return (j) Enum.valueOf(j.class, str);
    }

    public static j[] values() {
        return (j[]) f381711g.clone();
    }
}

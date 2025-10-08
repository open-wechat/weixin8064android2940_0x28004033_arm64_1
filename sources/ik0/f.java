package ik0;

/* loaded from: classes.dex */
public final class f extends Enum {

    /* renamed from: d */
    public static final /* synthetic */ f[] f270562d;

    static {
        f[] fVarArr = {new f("None", 0), new f("TimelineCoverPreview", 1), new f("TimelineCoverFullscreen", 2), new f("AlbumCoverPreview", 3), new f("AlbumCoverFullscreen", 4), new f("CommentPreview", 5), new f("CommentFullscreen", 6)};
        f270562d = fVarArr;
        wh5.b.a(fVarArr);
    }

    public f(String str, int i16) {
        super(str, i16);
    }

    public static f valueOf(String str) {
        return (f) Enum.valueOf(f.class, str);
    }

    public static f[] values() {
        return (f[]) f270562d.clone();
    }
}

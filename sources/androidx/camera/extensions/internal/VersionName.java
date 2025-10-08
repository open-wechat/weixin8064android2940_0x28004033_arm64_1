package androidx.camera.extensions.internal;

/* loaded from: classes11.dex */
public class VersionName {
    private static final VersionName CURRENT = new VersionName("1.1.0");
    private final Version mVersion;

    public VersionName(String str) {
        this.mVersion = Version.parse(str);
    }

    public static VersionName getCurrentVersion() {
        return CURRENT;
    }

    public Version getVersion() {
        return this.mVersion;
    }

    public String toVersionString() {
        return this.mVersion.toString();
    }

    public VersionName(int i16, int i17, int i18, String str) {
        this.mVersion = Version.create(i16, i17, i18, str);
    }
}

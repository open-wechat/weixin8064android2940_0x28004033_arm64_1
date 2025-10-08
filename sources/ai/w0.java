package ai;

import java.io.File;
import java.io.Serializable;

/* loaded from: classes11.dex */
public class w0 implements Serializable {

    /* renamed from: d, reason: collision with root package name */
    public final File f3611d;

    /* renamed from: e, reason: collision with root package name */
    public final String f3612e;

    /* renamed from: f, reason: collision with root package name */
    public final String f3613f;

    public w0(File file, String str, String str2) {
        ci.b.a(file, "hprofFile");
        this.f3611d = file;
        ci.b.a(str, "refKey");
        this.f3612e = str;
        ci.b.a(str2, "activityName");
        this.f3613f = str2;
    }
}

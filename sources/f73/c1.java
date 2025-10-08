package f73;

import java.util.ArrayList;

/* loaded from: classes11.dex */
public class c1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f226365a;

    /* renamed from: b, reason: collision with root package name */
    public long f226366b;

    /* renamed from: c, reason: collision with root package name */
    public long f226367c;

    /* renamed from: d, reason: collision with root package name */
    public long f226368d;

    /* renamed from: e, reason: collision with root package name */
    public long f226369e;

    /* renamed from: f, reason: collision with root package name */
    public long f226370f;

    /* renamed from: g, reason: collision with root package name */
    public int f226371g;

    /* renamed from: h, reason: collision with root package name */
    public final ArrayList f226372h = new ArrayList(20);

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f226373i = new ArrayList(20);

    /* renamed from: j, reason: collision with root package name */
    public boolean f226374j = false;

    public c1(String str) {
        this.f226365a = str;
    }

    public String toString() {
        return String.format("FileResult hash(%d) root[%s], canceled[%b], dirCount[%d], fileCount[%d], totalSize[%d], fileLenInvalidCount[%d], subDirResult[%d], tempAccDirResult[%d], totalTime[%d], depth[%d]", Integer.valueOf(hashCode()), this.f226365a, Boolean.valueOf(this.f226374j), Long.valueOf(this.f226366b), Long.valueOf(this.f226367c), Long.valueOf(this.f226368d), Long.valueOf(this.f226369e), Integer.valueOf(this.f226372h.size()), Integer.valueOf(this.f226373i.size()), Long.valueOf(this.f226370f), Integer.valueOf(this.f226371g));
    }
}

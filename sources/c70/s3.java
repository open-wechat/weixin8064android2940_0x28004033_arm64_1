package c70;

import android.app.ActivityManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public class s3 {
    public int A;
    public int B;
    public String E;
    public String F;
    public String G;
    public String H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public int f19879J;
    public int K;
    public int L;
    public int M;
    public int O;

    /* renamed from: a, reason: collision with root package name */
    public int f19880a;

    /* renamed from: c, reason: collision with root package name */
    public Map f19882c;

    /* renamed from: d, reason: collision with root package name */
    public Map f19883d;

    /* renamed from: e, reason: collision with root package name */
    public int f19884e;

    /* renamed from: h, reason: collision with root package name */
    public boolean f19887h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f19888i;

    /* renamed from: l, reason: collision with root package name */
    public boolean f19891l;

    /* renamed from: m, reason: collision with root package name */
    public long f19892m;

    /* renamed from: n, reason: collision with root package name */
    public long f19893n;

    /* renamed from: o, reason: collision with root package name */
    public long f19894o;

    /* renamed from: p, reason: collision with root package name */
    public long f19895p;

    /* renamed from: q, reason: collision with root package name */
    public long f19896q;

    /* renamed from: r, reason: collision with root package name */
    public long f19897r;

    /* renamed from: s, reason: collision with root package name */
    public long f19898s;

    /* renamed from: t, reason: collision with root package name */
    public long f19899t;

    /* renamed from: u, reason: collision with root package name */
    public long f19900u;

    /* renamed from: x, reason: collision with root package name */
    public ActivityManager.MemoryInfo f19903x;

    /* renamed from: y, reason: collision with root package name */
    public int f19904y;

    /* renamed from: z, reason: collision with root package name */
    public int f19905z;

    /* renamed from: b, reason: collision with root package name */
    public String f19881b = "current";

    /* renamed from: f, reason: collision with root package name */
    public int f19885f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f19886g = "default";

    /* renamed from: j, reason: collision with root package name */
    public final List f19889j = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public final boolean f19890k = b();

    /* renamed from: v, reason: collision with root package name */
    public final long f19901v = Thread.currentThread().getId();

    /* renamed from: w, reason: collision with root package name */
    public long f19902w = -1;
    public s3[] C = new s3[0];
    public final List D = new ArrayList();
    public List N = new ArrayList();
    public List P = new ArrayList();

    public static boolean b() {
        return com.tencent.mm.sdk.platformtools.a3.m() || com.tencent.mm.sdk.platformtools.a3.v();
    }

    public final String a(Map map) {
        if (map == null) {
            return "null";
        }
        StringBuilder sb6 = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            if (!((String) entry.getKey()).equals("java-heap") && !((String) entry.getKey()).equals("native-heap")) {
                sb6.append(((String) entry.getKey()).replaceFirst("summary.", ""));
                sb6.append("=");
                sb6.append((String) entry.getValue());
                sb6.append(", ");
            }
        }
        sb6.delete(sb6.length() - 2, sb6.length());
        return sb6.toString();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder(" \n");
        sb6.append(String.format(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> MemoryInfo(tid=%s) <<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<", Long.valueOf(this.f19901v)));
        sb6.append("\n| Activity:\t");
        sb6.append(this.f19886g);
        sb6.append("\tAppForeground:");
        sb6.append(this.f19887h);
        sb6.append("\tProcessForeground:");
        sb6.append(this.f19888i);
        sb6.append(b() ? "\thasActivity:" : "");
        sb6.append(b() ? Boolean.valueOf(this.f19891l) : "");
        sb6.append("\toom_adj:");
        sb6.append(this.f19879J);
        sb6.append("\toom_score_adj:");
        sb6.append(this.K);
        sb6.append("\n| Source:\t ");
        sb6.append(this.f19885f);
        sb6.append("\n| VmSize:\t ");
        sb6.append(this.f19884e);
        sb6.append("kB\n| SystemMemoryInfo:\t totalMem=");
        sb6.append(this.f19903x.totalMem);
        sb6.append(", availMem=");
        sb6.append(this.f19903x.availMem);
        sb6.append(", lowMemory=");
        sb6.append(this.f19903x.lowMemory);
        sb6.append(", threshold=");
        sb6.append(this.f19903x.threshold);
        sb6.append("\n| Dalvik:\t memClass=");
        sb6.append(this.f19898s);
        sb6.append(", memLargeClass=");
        sb6.append(this.f19899t);
        sb6.append(" B, UsedMemory=");
        sb6.append(this.f19895p);
        sb6.append(" B, RecycledMemory=");
        sb6.append(this.f19896q);
        sb6.append(" B, MaxMemory=");
        sb6.append(this.f19897r);
        sb6.append(" B\n| NATIVE:\t HeapSize=");
        sb6.append(this.f19892m);
        sb6.append(" B, AllocatedSize=");
        sb6.append(this.f19893n);
        sb6.append(" B, RecycledSize=");
        sb6.append(this.f19894o);
        sb6.append(" B\n| Stats:\t pss-sum:");
        sb6.append(this.A);
        sb6.append(" KB, ");
        sb6.append(a(this.f19882c));
        sb6.append("\n| AMSStats:\t ");
        sb6.append(a(this.f19883d));
        sb6.append("\n| FgService:\t");
        sb6.append(Arrays.toString(((ArrayList) this.f19889j).toArray()));
        sb6.append("\n>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>> END(cost:");
        sb6.append(this.f19900u);
        sb6.append("ms) <<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<\n");
        s3[] s3VarArr = this.C;
        if (s3VarArr != null) {
            for (s3 s3Var : s3VarArr) {
                sb6.append("| Process: ");
                sb6.append(s3Var.f19881b);
                sb6.append(", pid: ");
                sb6.append(s3Var.f19880a);
                sb6.append(", totalPss: ");
                sb6.append(s3Var.f19904y);
                sb6.append("\n");
            }
            if (this.B != 0) {
                sb6.append("| Process: IsolatedXWeb, pid: ?, totalPss: ");
                sb6.append(this.B);
                sb6.append("\n");
            }
        }
        sb6.append("| TPCount: ");
        sb6.append(this.L);
        sb6.append("\n| FlutterEngineCount: ");
        sb6.append(this.M);
        sb6.append("\n");
        if (this.M > 0) {
            sb6.append("| FlutterBiz:");
            sb6.append(this.N.toString());
            sb6.append("\n");
        }
        sb6.append("| LiteAppEngineCount: ");
        sb6.append(this.O);
        sb6.append("\n");
        if (this.O > 0) {
            sb6.append("| LiteAppId:");
            sb6.append(this.P.toString());
            sb6.append("\n");
        }
        return sb6.toString();
    }
}

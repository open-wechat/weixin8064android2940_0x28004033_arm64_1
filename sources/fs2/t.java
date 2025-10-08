package fs2;

import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class t {

    /* renamed from: r */
    public static final AtomicInteger f233108r = new AtomicInteger(0);

    /* renamed from: b */
    public int f233110b = 0;

    /* renamed from: c */
    public String f233111c = null;

    /* renamed from: d */
    public String f233112d = null;

    /* renamed from: e */
    public String f233113e = null;

    /* renamed from: f */
    public String f233114f = null;

    /* renamed from: g */
    public int[] f233115g = null;

    /* renamed from: h */
    public int[] f233116h = null;

    /* renamed from: i */
    public int f233117i = Integer.MAX_VALUE;

    /* renamed from: j */
    public HashSet f233118j = new HashSet();

    /* renamed from: k */
    public final HashSet f233119k = new HashSet();

    /* renamed from: l */
    public Comparator f233120l = null;

    /* renamed from: m */
    public es2.x f233121m = null;

    /* renamed from: n */
    public q3 f233122n = null;

    /* renamed from: o */
    public int f233123o = -1;

    /* renamed from: p */
    public boolean f233124p = false;

    /* renamed from: q */
    public final List f233125q = new ArrayList();

    /* renamed from: a */
    public final int f233109a = f233108r.incrementAndGet();

    public static t a(String str, int[] iArr, int[] iArr2, int i16, HashSet hashSet, Comparator comparator, es2.x xVar, q3 q3Var) {
        t tVar = new t();
        tVar.f233111c = str;
        tVar.f233112d = null;
        tVar.f233115g = iArr;
        tVar.f233116h = iArr2;
        tVar.f233117i = i16;
        tVar.f233118j = hashSet;
        tVar.f233120l = comparator;
        tVar.f233121m = xVar;
        tVar.f233122n = q3Var;
        return tVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && getClass() == obj.getClass() && this.f233109a == ((t) obj).f233109a;
    }

    public String toString() {
        return String.format("{id: %d, query: %s}", Integer.valueOf(this.f233109a), this.f233111c);
    }
}

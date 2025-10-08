package fs2;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes15.dex */
public abstract class c implements Comparable {

    /* renamed from: f, reason: collision with root package name */
    public boolean f233039f;

    /* renamed from: i, reason: collision with root package name */
    public List f233042i;

    /* renamed from: m, reason: collision with root package name */
    public Object f233043m;

    /* renamed from: h, reason: collision with root package name */
    public long f233041h = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f233037d = Integer.MAX_VALUE;

    /* renamed from: e, reason: collision with root package name */
    public boolean f233038e = false;

    /* renamed from: g, reason: collision with root package name */
    public long f233040g = 0;

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return this.f233037d - ((c) obj).f233037d;
    }

    public String getName() {
        return "";
    }

    public int getPriority() {
        return this.f233037d;
    }

    public final void h() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                i();
            } catch (Exception e16) {
                throw e16;
            }
        } finally {
            this.f233040g += System.currentTimeMillis() - jCurrentTimeMillis;
        }
    }

    public abstract boolean i();

    public String j() {
        return "";
    }

    public int k() {
        return -1;
    }

    public String l() {
        List list = this.f233042i;
        if (list == null) {
            return "";
        }
        if (((ArrayList) list).size() <= 1) {
            return "";
        }
        StringBuffer stringBuffer = new StringBuffer();
        for (int i16 = 1; i16 < ((ArrayList) this.f233042i).size(); i16++) {
            b bVar = (b) ((ArrayList) this.f233042i).get(i16 - 1);
            b bVar2 = (b) ((ArrayList) this.f233042i).get(i16);
            stringBuffer.append("{");
            stringBuffer.append(bVar2.f233035a);
            stringBuffer.append(":");
            stringBuffer.append(bVar2.f233036b - bVar.f233036b);
            stringBuffer.append("}");
        }
        return String.format("%s", stringBuffer.toString());
    }

    public boolean m() {
        return this.f233038e;
    }

    public void n() {
        this.f233038e = true;
    }

    public void o(String str) {
        if (this.f233042i == null) {
            this.f233042i = new ArrayList();
        }
        b bVar = new b(this);
        bVar.f233035a = str;
        bVar.f233036b = System.currentTimeMillis();
        this.f233042i.add(bVar);
    }
}

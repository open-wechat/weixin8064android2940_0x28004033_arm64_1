package b32;

import java.util.LinkedList;
import wq4.al2;

/* loaded from: classes9.dex */
public final class m1 {

    /* renamed from: a, reason: collision with root package name */
    public String f11576a;

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f11577b;

    /* renamed from: c, reason: collision with root package name */
    public String f11578c;

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f11579d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f11580e;

    /* renamed from: f, reason: collision with root package name */
    public al2 f11581f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f11582g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f11583h;

    public m1(String finderEntranceTipsId, LinkedList finderCtrlInfoList, String nearbyEntranceTipsId, LinkedList nearbyCtrlInfoList, LinkedList snsCtrlInfoList, int i16, kotlin.jvm.internal.i iVar) {
        finderEntranceTipsId = (i16 & 1) != 0 ? "" : finderEntranceTipsId;
        finderCtrlInfoList = (i16 & 2) != 0 ? new LinkedList() : finderCtrlInfoList;
        nearbyEntranceTipsId = (i16 & 4) != 0 ? "" : nearbyEntranceTipsId;
        nearbyCtrlInfoList = (i16 & 8) != 0 ? new LinkedList() : nearbyCtrlInfoList;
        snsCtrlInfoList = (i16 & 16) != 0 ? new LinkedList() : snsCtrlInfoList;
        kotlin.jvm.internal.o.g(finderEntranceTipsId, "finderEntranceTipsId");
        kotlin.jvm.internal.o.g(finderCtrlInfoList, "finderCtrlInfoList");
        kotlin.jvm.internal.o.g(nearbyEntranceTipsId, "nearbyEntranceTipsId");
        kotlin.jvm.internal.o.g(nearbyCtrlInfoList, "nearbyCtrlInfoList");
        kotlin.jvm.internal.o.g(snsCtrlInfoList, "snsCtrlInfoList");
        this.f11576a = finderEntranceTipsId;
        this.f11577b = finderCtrlInfoList;
        this.f11578c = nearbyEntranceTipsId;
        this.f11579d = nearbyCtrlInfoList;
        this.f11580e = snsCtrlInfoList;
    }

    public final al2 a() {
        return this.f11581f;
    }

    public final LinkedList b() {
        return this.f11577b;
    }

    public final String c() {
        return this.f11576a;
    }

    public final LinkedList d() {
        return this.f11579d;
    }

    public final String e() {
        return this.f11578c;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1)) {
            return false;
        }
        m1 m1Var = (m1) obj;
        return kotlin.jvm.internal.o.b(this.f11576a, m1Var.f11576a) && kotlin.jvm.internal.o.b(this.f11577b, m1Var.f11577b) && kotlin.jvm.internal.o.b(this.f11578c, m1Var.f11578c) && kotlin.jvm.internal.o.b(this.f11579d, m1Var.f11579d) && kotlin.jvm.internal.o.b(this.f11580e, m1Var.f11580e);
    }

    public final LinkedList f() {
        return this.f11580e;
    }

    public int hashCode() {
        return (((((((this.f11576a.hashCode() * 31) + this.f11577b.hashCode()) * 31) + this.f11578c.hashCode()) * 31) + this.f11579d.hashCode()) * 31) + this.f11580e.hashCode();
    }

    public String toString() {
        return "SyncArgs(finderEntranceTipsId=" + this.f11576a + ", finderCtrlInfoList=" + this.f11577b + ", nearbyEntranceTipsId=" + this.f11578c + ", nearbyCtrlInfoList=" + this.f11579d + ", snsCtrlInfoList=" + this.f11580e + ')';
    }
}

package dq;

import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class a implements k0 {

    /* renamed from: a, reason: collision with root package name */
    public final r f215306a;

    /* renamed from: b, reason: collision with root package name */
    public final i0 f215307b;

    /* renamed from: c, reason: collision with root package name */
    public final LinkedList f215308c;

    public a(r groupInfo) {
        kotlin.jvm.internal.o.g(groupInfo, "groupInfo");
        this.f215306a = groupInfo;
        this.f215307b = new i0(groupInfo);
        this.f215308c = new LinkedList();
    }

    @Override // dq.k0
    public final r P() {
        return this.f215306a;
    }

    @Override // dq.k0
    public List b() {
        return this.f215308c;
    }

    public boolean equals(Object obj) {
        return (obj instanceof a) && kotlin.jvm.internal.o.b(((a) obj).f215306a.c(), this.f215306a.c());
    }
}

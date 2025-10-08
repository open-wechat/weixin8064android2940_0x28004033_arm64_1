package jo1;

import java.util.UUID;

/* loaded from: classes10.dex */
public final class m implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public final UUID f281587d;

    /* renamed from: e, reason: collision with root package name */
    public int f281588e = 1;

    public m(UUID uuid) {
        this.f281587d = uuid;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return this.f281587d.compareTo((UUID) obj);
    }
}

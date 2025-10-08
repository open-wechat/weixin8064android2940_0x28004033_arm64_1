package ht2;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;

/* loaded from: classes10.dex */
public class b {

    /* renamed from: a */
    public final String f264803a;

    /* renamed from: b */
    public final List f264804b;

    /* renamed from: c */
    public final String f264805c;

    /* renamed from: d */
    public final boolean f264806d;

    /* renamed from: e */
    public final int f264807e;

    /* renamed from: f */
    public final g f264808f;

    public b(String name, List mediaList, String bucketId, boolean z16, int i16, int i17, i iVar) {
        mediaList = (i17 & 2) != 0 ? new ArrayList() : mediaList;
        bucketId = (i17 & 4) != 0 ? "" : bucketId;
        z16 = (i17 & 8) != 0 ? false : z16;
        i16 = (i17 & 16) != 0 ? -1 : i16;
        o.g(name, "name");
        o.g(mediaList, "mediaList");
        o.g(bucketId, "bucketId");
        this.f264803a = name;
        this.f264804b = mediaList;
        this.f264805c = bucketId;
        this.f264806d = z16;
        this.f264807e = i16;
        this.f264808f = h.a(new a(this));
    }

    public final long a() {
        return ((Number) ((n) this.f264808f).getValue()).longValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !o.b(getClass(), obj.getClass())) {
            return false;
        }
        b bVar = (b) obj;
        return a() == bVar.a() && o.b(this.f264803a, bVar.f264803a) && o.b(this.f264804b, bVar.f264804b);
    }
}

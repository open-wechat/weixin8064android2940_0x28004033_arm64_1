package x8;

import com.google.android.exoplayer2.Format;
import java.util.Collections;
import java.util.List;

/* loaded from: classes15.dex */
public final class b extends e {

    /* renamed from: c, reason: collision with root package name */
    public final List f421362c;

    /* renamed from: d, reason: collision with root package name */
    public final List f421363d;

    /* renamed from: e, reason: collision with root package name */
    public final List f421364e;

    /* renamed from: f, reason: collision with root package name */
    public final Format f421365f;

    /* renamed from: g, reason: collision with root package name */
    public final List f421366g;

    public b(String str, List list, List list2, List list3, List list4, Format format, List list5) {
        super(str, list);
        this.f421362c = Collections.unmodifiableList(list2);
        this.f421363d = Collections.unmodifiableList(list3);
        this.f421364e = Collections.unmodifiableList(list4);
        this.f421365f = format;
        this.f421366g = list5 != null ? Collections.unmodifiableList(list5) : null;
    }
}

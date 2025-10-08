package qd2;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import sf2.j5;

/* loaded from: classes3.dex */
public final class j0 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final String f335593d;

    /* renamed from: e, reason: collision with root package name */
    public final String f335594e;

    /* renamed from: f, reason: collision with root package name */
    public final String f335595f;

    public j0(String title, String desc, String subTitle, int i16, kotlin.jvm.internal.i iVar) {
        desc = (i16 & 2) != 0 ? "" : desc;
        subTitle = (i16 & 4) != 0 ? "" : subTitle;
        kotlin.jvm.internal.o.g(title, "title");
        kotlin.jvm.internal.o.g(desc, "desc");
        kotlin.jvm.internal.o.g(subTitle, "subTitle");
        this.f335593d = title;
        this.f335594e = desc;
        this.f335595f = subTitle;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return 0;
    }

    @Override // c75.c
    public long getItemId() {
        return 0L;
    }

    @Override // c75.c
    public int h() {
        return k0.class.hashCode();
    }
}

package j72;

import sf2.j5;
import wq4.o00;

/* loaded from: classes2.dex */
public final class d2 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final o00 f278147d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f278148e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f278149f;

    /* renamed from: g, reason: collision with root package name */
    public long f278150g;

    /* renamed from: h, reason: collision with root package name */
    public final String f278151h;

    public d2(o00 choice) {
        kotlin.jvm.internal.o.g(choice, "choice");
        this.f278147d = choice;
        this.f278148e = choice.getInteger(2) > 0;
        StringBuilder sb6 = new StringBuilder();
        String string = choice.getString(4);
        sb6.append(string == null ? "" : string);
        sb6.append(". ");
        String string2 = choice.getString(1);
        sb6.append(string2 != null ? string2 : "");
        this.f278151h = sb6.toString();
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return -1;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f278147d.getInteger(0);
    }

    @Override // c75.c
    public int h() {
        return d2.class.hashCode();
    }
}

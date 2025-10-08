package wk5;

import java.util.Iterator;

/* loaded from: classes10.dex */
public final class e implements vk5.l {

    /* renamed from: a */
    public final CharSequence f393269a;

    /* renamed from: b */
    public final int f393270b;

    /* renamed from: c */
    public final int f393271c;

    /* renamed from: d */
    public final di5.p f393272d;

    public e(CharSequence input, int i16, int i17, di5.p getNextMatch) {
        kotlin.jvm.internal.o.g(input, "input");
        kotlin.jvm.internal.o.g(getNextMatch, "getNextMatch");
        this.f393269a = input;
        this.f393270b = i16;
        this.f393271c = i17;
        this.f393272d = getNextMatch;
    }

    @Override // vk5.l
    public Iterator iterator() {
        return new d(this);
    }
}

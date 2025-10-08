package nj2;

import android.text.TextUtils;
import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import kotlin.jvm.internal.o;
import sf2.j5;
import wq4.e54;

/* loaded from: classes2.dex */
public final class e implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final e54 f311863d;

    public e(e54 item) {
        o.g(item, "item");
        this.f311863d = item;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return !TextUtils.equals(((e) obj).f311863d.f397934d, this.f311863d.f397934d) ? 1 : 0;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return e.class.hashCode();
    }
}

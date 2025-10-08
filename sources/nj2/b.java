package nj2;

import android.text.TextUtils;
import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import kotlin.jvm.internal.o;
import sf2.j5;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class b implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final ss0 f311858d;

    public b(ss0 item) {
        o.g(item, "item");
        this.f311858d = item;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        o.g(obj, "obj");
        return !TextUtils.equals(((b) obj).f311858d.getString(14), this.f311858d.getString(14)) ? 1 : 0;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return b.class.hashCode();
    }
}

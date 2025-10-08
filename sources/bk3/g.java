package bk3;

import com.tencent.mm.plugin.finder.feed.model.internal.r0;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;

/* loaded from: classes12.dex */
public class g implements c75.c, r0 {

    /* renamed from: d, reason: collision with root package name */
    public final AudioCacheInfo f16837d;

    /* renamed from: e, reason: collision with root package name */
    public u f16838e;

    /* renamed from: f, reason: collision with root package name */
    public f f16839f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f16840g;

    /* renamed from: h, reason: collision with root package name */
    public y f16841h;

    public g(AudioCacheInfo item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f16837d = item;
        this.f16838e = v.f16859a;
        this.f16839f = f.f16834d;
        this.f16841h = y.f16862d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((g) obj).f16837d.f146496e == this.f16837d.f146496e ? 0 : 1;
    }

    @Override // c75.c
    public long getItemId() {
        return hashCode();
    }

    @Override // c75.c
    public int h() {
        return 1;
    }
}

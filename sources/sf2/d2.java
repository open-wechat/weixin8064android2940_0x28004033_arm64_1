package sf2;

import com.tencent.rtmp.TXLiveConstants;

/* loaded from: classes.dex */
public final class d2 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final long f355310d;

    public d2(long j16) {
        this.f355310d = j16;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof d2) && ((d2) obj).f355310d == this.f355310d) ? 0 : -1;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f355310d;
    }

    @Override // c75.c
    public int h() {
        return TXLiveConstants.PLAY_EVT_STREAM_SWITCH_SUCC;
    }

    public String toString() {
        return "ItemId=" + this.f355310d + ",ItemType=2015";
    }
}

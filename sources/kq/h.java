package kq;

import bq.y;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;

/* loaded from: classes10.dex */
public final class h extends pj0.d {

    /* renamed from: f, reason: collision with root package name */
    public final EmojiInfo f293516f;

    /* renamed from: g, reason: collision with root package name */
    public final String f293517g;

    /* renamed from: h, reason: collision with root package name */
    public final long f293518h;

    /* renamed from: i, reason: collision with root package name */
    public long f293519i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f293520m;

    public h(EmojiInfo emojiInfo) {
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        this.f293516f = emojiInfo;
        this.f293517g = "MicroMsg.EmojiCaptureUploadTask";
        this.f293518h = emojiInfo.field_captureEnterTime;
        this.f293520m = !x8.K0(emojiInfo.field_wxamMd5);
    }

    @Override // pj0.d
    public void a() {
        boolean z16 = x8.f182599a;
        new y(this.f293516f, new f(this, System.currentTimeMillis()));
    }

    @Override // pj0.d
    public String d() {
        return String.valueOf(this.f293518h);
    }
}

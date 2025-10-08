package hj3;

import android.graphics.Bitmap;

/* loaded from: classes10.dex */
public abstract class v1 {

    /* renamed from: a, reason: collision with root package name */
    public final gk3.b f262242a;

    /* renamed from: b, reason: collision with root package name */
    public final String f262243b;

    /* renamed from: c, reason: collision with root package name */
    public final int f262244c;

    /* renamed from: d, reason: collision with root package name */
    public final int f262245d;

    /* renamed from: e, reason: collision with root package name */
    public final int f262246e;

    /* renamed from: f, reason: collision with root package name */
    public int f262247f;

    /* renamed from: g, reason: collision with root package name */
    public Bitmap f262248g;

    /* renamed from: h, reason: collision with root package name */
    public float f262249h;

    /* renamed from: i, reason: collision with root package name */
    public int f262250i;

    /* renamed from: j, reason: collision with root package name */
    public int f262251j;

    /* renamed from: k, reason: collision with root package name */
    public int f262252k;

    /* renamed from: l, reason: collision with root package name */
    public float f262253l;

    /* renamed from: m, reason: collision with root package name */
    public float f262254m;

    /* renamed from: n, reason: collision with root package name */
    public float f262255n;

    public v1(String videoPath, gk3.b emojiFrameRetriever) {
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        kotlin.jvm.internal.o.g(emojiFrameRetriever, "emojiFrameRetriever");
        this.f262242a = emojiFrameRetriever;
        this.f262243b = "MicroMsg.MixFrameSyncMgr";
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(videoPath, true);
        if (bVarC != null) {
            int i16 = bVarC.f152634e;
            this.f262245d = i16;
            int i17 = bVarC.f152630a;
            this.f262246e = i17;
            this.f262253l = 1000.0f / i16;
            this.f262244c = (int) (i16 * (i17 / 1000.0d));
        } else {
            this.f262244c = 0;
            this.f262245d = 0;
            this.f262253l = 0.0f;
            this.f262246e = 0;
        }
        this.f262252k = this.f262245d;
        this.f262254m = this.f262253l;
        this.f262250i = this.f262244c;
        this.f262251j = 0;
    }
}

package lq;

import android.app.Activity;
import android.os.SystemClock;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import y45.c4;

/* loaded from: classes7.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final Activity f299211a;

    /* renamed from: b, reason: collision with root package name */
    public final String f299212b;

    /* renamed from: c, reason: collision with root package name */
    public final EmojiInfo f299213c;

    /* renamed from: d, reason: collision with root package name */
    public final String f299214d;

    /* renamed from: e, reason: collision with root package name */
    public long f299215e;

    /* renamed from: f, reason: collision with root package name */
    public c4 f299216f;

    /* renamed from: g, reason: collision with root package name */
    public final Runnable f299217g;

    /* renamed from: h, reason: collision with root package name */
    public du1.g f299218h;

    public n(Activity context, ViewGroup container, String str, EmojiInfo emojiInfo) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(emojiInfo, "emojiInfo");
        this.f299211a = context;
        this.f299212b = str;
        this.f299213c = emojiInfo;
        this.f299214d = "MicroMsg.EmojiCustomHelper";
        this.f299217g = new i(this);
    }

    public static final void a(n nVar, boolean z16) {
        ah0.v.B(nVar.f299217g);
        long j16 = nVar.f299215e;
        boolean z17 = x8.f182599a;
        ah0.v.T(700 - (SystemClock.elapsedRealtime() - j16), new m(nVar, z16));
    }
}

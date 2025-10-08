package hu0;

import android.os.SystemClock;
import com.tencent.mars.cdn.CdnLogic;

/* loaded from: classes7.dex */
public final class j1 {

    /* renamed from: a, reason: collision with root package name */
    public final i1 f264993a;

    /* renamed from: b, reason: collision with root package name */
    public final String f264994b;

    /* renamed from: c, reason: collision with root package name */
    public int f264995c;

    /* renamed from: d, reason: collision with root package name */
    public dm.l f264996d;

    /* renamed from: e, reason: collision with root package name */
    public dm.f f264997e;

    /* renamed from: f, reason: collision with root package name */
    public dm.g f264998f;

    /* renamed from: g, reason: collision with root package name */
    public CdnLogic.ApplyFileidResult f264999g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f265000h;

    public j1(i1 action, String mediaId) {
        kotlin.jvm.internal.o.g(action, "action");
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        this.f264993a = action;
        this.f264994b = mediaId;
        SystemClock.elapsedRealtime();
    }

    public String toString() {
        return "mediaId:" + this.f264994b + " action:" + this.f264993a + " ret:" + this.f264995c;
    }
}

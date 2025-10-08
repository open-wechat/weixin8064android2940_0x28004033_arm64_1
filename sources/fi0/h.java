package fi0;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public boolean f229442a;

    /* renamed from: b, reason: collision with root package name */
    public Intent f229443b;

    /* renamed from: c, reason: collision with root package name */
    public int f229444c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f229445d;

    /* renamed from: e, reason: collision with root package name */
    public Bitmap f229446e;

    /* renamed from: f, reason: collision with root package name */
    public long f229447f;

    /* renamed from: g, reason: collision with root package name */
    public SurfaceTexture f229448g;

    /* renamed from: h, reason: collision with root package name */
    public int f229449h;

    /* renamed from: i, reason: collision with root package name */
    public int f229450i;

    /* renamed from: j, reason: collision with root package name */
    public di5.r f229451j;

    /* renamed from: k, reason: collision with root package name */
    public final List f229452k;

    /* renamed from: l, reason: collision with root package name */
    public final List f229453l;

    /* renamed from: m, reason: collision with root package name */
    public final di5.a f229454m;

    /* renamed from: n, reason: collision with root package name */
    public di5.l f229455n;

    public h(boolean z16, Intent intent, int i16, boolean z17, Bitmap bitmap, long j16, SurfaceTexture surfaceTexture, int i17, int i18, di5.r rVar, List list, List list2, di5.a aVar, di5.l lVar, int i19, kotlin.jvm.internal.i iVar) {
        boolean z18 = (i19 & 1) != 0 ? false : z16;
        Intent intent2 = (i19 & 2) != 0 ? null : intent;
        int i26 = (i19 & 4) != 0 ? -1000 : i16;
        boolean z19 = (i19 & 8) != 0 ? true : z17;
        Bitmap bitmap2 = (i19 & 16) != 0 ? null : bitmap;
        long j17 = (i19 & 32) != 0 ? 0L : j16;
        SurfaceTexture surfaceTexture2 = (i19 & 64) != 0 ? null : surfaceTexture;
        int i27 = (i19 & 128) != 0 ? 0 : i17;
        int i28 = (i19 & 256) == 0 ? i18 : 0;
        di5.r rVar2 = (i19 & 512) == 0 ? rVar : null;
        List onInnerStartCallback = (i19 & 1024) != 0 ? new ArrayList() : list;
        List onInnerStopCallback = (i19 & 2048) != 0 ? new ArrayList() : list2;
        di5.a isAppForeground = (i19 & 4096) != 0 ? f.f229440d : aVar;
        di5.l invokeToStop = (i19 & 8192) != 0 ? g.f229441d : lVar;
        kotlin.jvm.internal.o.g(onInnerStartCallback, "onInnerStartCallback");
        kotlin.jvm.internal.o.g(onInnerStopCallback, "onInnerStopCallback");
        kotlin.jvm.internal.o.g(isAppForeground, "isAppForeground");
        kotlin.jvm.internal.o.g(invokeToStop, "invokeToStop");
        this.f229442a = z18;
        this.f229443b = intent2;
        this.f229444c = i26;
        this.f229445d = z19;
        this.f229446e = bitmap2;
        this.f229447f = j17;
        this.f229448g = surfaceTexture2;
        this.f229449h = i27;
        this.f229450i = i28;
        this.f229451j = rVar2;
        this.f229452k = onInnerStartCallback;
        this.f229453l = onInnerStopCallback;
        this.f229454m = isAppForeground;
        this.f229455n = invokeToStop;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f229442a == hVar.f229442a && kotlin.jvm.internal.o.b(this.f229443b, hVar.f229443b) && this.f229444c == hVar.f229444c && this.f229445d == hVar.f229445d && kotlin.jvm.internal.o.b(this.f229446e, hVar.f229446e) && this.f229447f == hVar.f229447f && kotlin.jvm.internal.o.b(this.f229448g, hVar.f229448g) && this.f229449h == hVar.f229449h && this.f229450i == hVar.f229450i && kotlin.jvm.internal.o.b(this.f229451j, hVar.f229451j) && kotlin.jvm.internal.o.b(this.f229452k, hVar.f229452k) && kotlin.jvm.internal.o.b(this.f229453l, hVar.f229453l) && kotlin.jvm.internal.o.b(this.f229454m, hVar.f229454m) && kotlin.jvm.internal.o.b(this.f229455n, hVar.f229455n);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.f229442a) * 31;
        Intent intent = this.f229443b;
        int iHashCode2 = (((((iHashCode + (intent == null ? 0 : intent.hashCode())) * 31) + Integer.hashCode(this.f229444c)) * 31) + Boolean.hashCode(this.f229445d)) * 31;
        Bitmap bitmap = this.f229446e;
        int iHashCode3 = (((iHashCode2 + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + Long.hashCode(this.f229447f)) * 31;
        SurfaceTexture surfaceTexture = this.f229448g;
        int iHashCode4 = (((((iHashCode3 + (surfaceTexture == null ? 0 : surfaceTexture.hashCode())) * 31) + Integer.hashCode(this.f229449h)) * 31) + Integer.hashCode(this.f229450i)) * 31;
        di5.r rVar = this.f229451j;
        return ((((((((iHashCode4 + (rVar != null ? rVar.hashCode() : 0)) * 31) + this.f229452k.hashCode()) * 31) + this.f229453l.hashCode()) * 31) + this.f229454m.hashCode()) * 31) + this.f229455n.hashCode();
    }

    public String toString() {
        return "RecordCommunication(isPermissionResultSuccess=" + this.f229442a + ", permissionResultIntent=" + this.f229443b + ", permissionResultCode=" + this.f229444c + ", isVerticalRecord=" + this.f229445d + ", coverBitmap=" + this.f229446e + ", coverBitmapUpdateTime=" + this.f229447f + ", surfaceTexture=" + this.f229448g + ", width=" + this.f229449h + ", height=" + this.f229450i + ", onAudioFrameAvailable=" + this.f229451j + ", onInnerStartCallback=" + this.f229452k + ", onInnerStopCallback=" + this.f229453l + ", isAppForeground=" + this.f229454m + ", invokeToStop=" + this.f229455n + ')';
    }
}

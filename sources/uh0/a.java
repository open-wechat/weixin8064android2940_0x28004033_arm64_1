package uh0;

import android.content.Context;
import android.graphics.Bitmap;
import com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f372955a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f372956b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f372957c;

    /* renamed from: d, reason: collision with root package name */
    public final int f372958d;

    /* renamed from: e, reason: collision with root package name */
    public final int f372959e;

    /* renamed from: f, reason: collision with root package name */
    public final Bitmap f372960f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f372961g;

    /* renamed from: h, reason: collision with root package name */
    public final MMVideoFrameLayout f372962h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f372963i;

    /* renamed from: j, reason: collision with root package name */
    public final Bitmap f372964j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f372965k;

    public a(Context context, boolean z16, boolean z17, int i16, int i17, Bitmap bitmap, boolean z18, MMVideoFrameLayout mMVideoFrameLayout, boolean z19, Bitmap bitmap2, boolean z26, int i18, i iVar) {
        boolean z27 = (i18 & 2) != 0 ? true : z16;
        boolean z28 = (i18 & 4) != 0 ? true : z17;
        int i19 = (i18 & 8) != 0 ? 2 : i16;
        int i26 = (i18 & 16) != 0 ? 12 : i17;
        Bitmap bitmap3 = (i18 & 32) != 0 ? null : bitmap;
        boolean z29 = (i18 & 64) != 0 ? false : z18;
        MMVideoFrameLayout mMVideoFrameLayout2 = (i18 & 128) != 0 ? null : mMVideoFrameLayout;
        boolean z36 = (i18 & 256) == 0 ? z19 : false;
        Bitmap bitmap4 = (i18 & 512) == 0 ? bitmap2 : null;
        boolean z37 = (i18 & 1024) == 0 ? z26 : true;
        o.g(context, "context");
        this.f372955a = context;
        this.f372956b = z27;
        this.f372957c = z28;
        this.f372958d = i19;
        this.f372959e = i26;
        this.f372960f = bitmap3;
        this.f372961g = z29;
        this.f372962h = mMVideoFrameLayout2;
        this.f372963i = z36;
        this.f372964j = bitmap4;
        this.f372965k = z37;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f372955a, aVar.f372955a) && this.f372956b == aVar.f372956b && this.f372957c == aVar.f372957c && this.f372958d == aVar.f372958d && this.f372959e == aVar.f372959e && o.b(this.f372960f, aVar.f372960f) && this.f372961g == aVar.f372961g && o.b(this.f372962h, aVar.f372962h) && this.f372963i == aVar.f372963i && o.b(this.f372964j, aVar.f372964j) && this.f372965k == aVar.f372965k;
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f372955a.hashCode() * 31) + Boolean.hashCode(this.f372956b)) * 31) + Boolean.hashCode(this.f372957c)) * 31) + Integer.hashCode(this.f372958d)) * 31) + Integer.hashCode(this.f372959e)) * 31;
        Bitmap bitmap = this.f372960f;
        int iHashCode2 = (((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + Boolean.hashCode(this.f372961g)) * 31;
        MMVideoFrameLayout mMVideoFrameLayout = this.f372962h;
        int iHashCode3 = (((iHashCode2 + (mMVideoFrameLayout == null ? 0 : mMVideoFrameLayout.hashCode())) * 31) + Boolean.hashCode(this.f372963i)) * 31;
        Bitmap bitmap2 = this.f372964j;
        return ((iHashCode3 + (bitmap2 != null ? bitmap2.hashCode() : 0)) * 31) + Boolean.hashCode(this.f372965k);
    }

    public String toString() {
        return "FloatModeDataParams(context=" + this.f372955a + ", forceMoveTask=" + this.f372956b + ", dontFinish=" + this.f372957c + ", generateType=" + this.f372958d + ", opType=" + this.f372959e + ", muteVideoImage=" + this.f372960f + ", isFluentFloatShow=" + this.f372961g + ", adVideoView=" + this.f372962h + ", isAnchorLandscapeMode=" + this.f372963i + ", floatAnimBitmap=" + this.f372964j + ", updateDrawSize=" + this.f372965k + ')';
    }
}

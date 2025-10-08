package pk0;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes8.dex */
public final class k0 {

    /* renamed from: a */
    public final int f327904a;

    /* renamed from: b */
    public String f327905b;

    /* renamed from: c */
    public int f327906c;

    /* renamed from: d */
    public int f327907d;

    /* renamed from: e */
    public int f327908e;

    /* renamed from: f */
    public int f327909f;

    /* renamed from: g */
    public View f327910g;

    /* renamed from: h */
    public c43.g f327911h;

    /* renamed from: i */
    public boolean f327912i;

    /* renamed from: j */
    public boolean f327913j;

    /* renamed from: k */
    public boolean f327914k;

    /* renamed from: l */
    public boolean f327915l;

    /* renamed from: m */
    public boolean f327916m;

    /* renamed from: n */
    public boolean f327917n;

    /* renamed from: o */
    public boolean f327918o;

    public k0(int i16, String str, int i17, int i18, int i19, int i26, View view, c43.g gVar, boolean z16, boolean z17, boolean z18, boolean z19, boolean z26, boolean z27, boolean z28, int i27, kotlin.jvm.internal.i iVar) {
        int i28 = (i27 & 1) != 0 ? 0 : i16;
        String frameSetId = (i27 & 2) != 0 ? "" : str;
        int i29 = (i27 & 4) != 0 ? 0 : i17;
        int i36 = (i27 & 8) != 0 ? 0 : i18;
        int i37 = (i27 & 16) != 0 ? 0 : i19;
        int i38 = (i27 & 32) != 0 ? 0 : i26;
        View view2 = (i27 & 64) != 0 ? null : view;
        c43.g gVar2 = (i27 & 128) == 0 ? gVar : null;
        boolean z29 = (i27 & 256) != 0 ? false : z16;
        boolean z36 = (i27 & 512) != 0 ? false : z17;
        boolean z37 = (i27 & 1024) != 0 ? false : z18;
        boolean z38 = (i27 & 2048) != 0 ? false : z19;
        boolean z39 = (i27 & 4096) != 0 ? false : z26;
        boolean z46 = (i27 & 8192) != 0 ? false : z27;
        boolean z47 = (i27 & 16384) != 0 ? false : z28;
        kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
        this.f327904a = i28;
        this.f327905b = frameSetId;
        this.f327906c = i29;
        this.f327907d = i36;
        this.f327908e = i37;
        this.f327909f = i38;
        this.f327910g = view2;
        this.f327911h = gVar2;
        this.f327912i = z29;
        this.f327913j = z36;
        this.f327914k = z37;
        this.f327915l = z38;
        this.f327916m = z39;
        this.f327917n = z46;
        this.f327918o = z47;
    }

    public final void a() {
        View view = this.f327910g;
        if (view == null || view.getLayoutParams() == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.width = this.f327908e;
        marginLayoutParams.height = this.f327909f;
        marginLayoutParams.topMargin = this.f327907d;
        marginLayoutParams.leftMargin = this.f327906c;
        view.setLayoutParams(marginLayoutParams);
    }

    public final String b() {
        String frameSetId = this.f327905b;
        kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
        return frameSetId + '-' + this.f327904a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k0)) {
            return false;
        }
        k0 k0Var = (k0) obj;
        return this.f327904a == k0Var.f327904a && kotlin.jvm.internal.o.b(this.f327905b, k0Var.f327905b) && this.f327906c == k0Var.f327906c && this.f327907d == k0Var.f327907d && this.f327908e == k0Var.f327908e && this.f327909f == k0Var.f327909f && kotlin.jvm.internal.o.b(this.f327910g, k0Var.f327910g) && kotlin.jvm.internal.o.b(this.f327911h, k0Var.f327911h) && this.f327912i == k0Var.f327912i && this.f327913j == k0Var.f327913j && this.f327914k == k0Var.f327914k && this.f327915l == k0Var.f327915l && this.f327916m == k0Var.f327916m && this.f327917n == k0Var.f327917n && this.f327918o == k0Var.f327918o;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Integer.hashCode(this.f327904a) * 31) + this.f327905b.hashCode()) * 31) + Integer.hashCode(this.f327906c)) * 31) + Integer.hashCode(this.f327907d)) * 31) + Integer.hashCode(this.f327908e)) * 31) + Integer.hashCode(this.f327909f)) * 31;
        View view = this.f327910g;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        c43.g gVar = this.f327911h;
        return ((((((((((((((iHashCode2 + (gVar != null ? gVar.hashCode() : 0)) * 31) + Boolean.hashCode(this.f327912i)) * 31) + Boolean.hashCode(this.f327913j)) * 31) + Boolean.hashCode(this.f327914k)) * 31) + Boolean.hashCode(this.f327915l)) * 31) + Boolean.hashCode(this.f327916m)) * 31) + Boolean.hashCode(this.f327917n)) * 31) + Boolean.hashCode(this.f327918o);
    }

    public String toString() {
        return "MagicSclCanvas(canvasId=" + this.f327904a + ", frameSetId=" + this.f327905b + ", left=" + this.f327906c + ", top=" + this.f327907d + ", width=" + this.f327908e + ", height=" + this.f327909f + ", canvasView=" + this.f327910g + ", externalView=" + this.f327911h + ", pendingFirstFrame=" + this.f327912i + ", pendingRedraw=" + this.f327913j + ", surfaceDestroyNeedRedraw=" + this.f327914k + ", firstFrameRendered=" + this.f327915l + ", surfaceAvailable=" + this.f327916m + ", created=" + this.f327917n + ", preCreated=" + this.f327918o + ')';
    }
}

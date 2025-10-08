package dz0;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.thumbplayer.render.MMSurfaceViewRender;
import com.tencent.mm.plugin.thumbplayer.render.MMTextureViewRender;

/* loaded from: classes4.dex */
public final class n8 implements d15.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f217294a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ pp2.k4 f217295b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f217296c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f217297d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f217298e;

    public n8(boolean z16, pp2.k4 k4Var, int i16, int i17, long j16) {
        this.f217294a = z16;
        this.f217295b = k4Var;
        this.f217296c = i16;
        this.f217297d = i17;
        this.f217298e = j16;
    }

    @Override // d15.i
    public void a(Context context, View view, FrameLayout parent, d15.v performer) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(performer, "performer");
        com.tencent.mm.sdk.platformtools.m2.j("FinderVideoSurfaceViewService", "onDetachPerformView feedId: ".concat(ah0.v.t(this.f217298e)), null);
        super.a(context, view, parent, performer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d15.i
    public View b(Context context, FrameLayout parent, d15.v performer) {
        MMTextureViewRender mMTextureViewRender;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(performer, "performer");
        boolean z16 = this.f217294a;
        int i16 = this.f217297d;
        int i17 = this.f217296c;
        if (z16) {
            MMSurfaceViewRender mMSurfaceViewRender = new MMSurfaceViewRender(context);
            mMSurfaceViewRender.a(i17, i16);
            mMSurfaceViewRender.setZOrderOnTop(true);
            mMSurfaceViewRender.setBackgroundColor(-16777216);
            mMTextureViewRender = mMSurfaceViewRender;
        } else {
            MMTextureViewRender mMTextureViewRender2 = new MMTextureViewRender(context);
            mMTextureViewRender2.a(i17, i16);
            mMTextureViewRender = mMTextureViewRender2;
        }
        mMTextureViewRender.setTagPrefix(this.f217295b.toString());
        return mMTextureViewRender;
    }
}

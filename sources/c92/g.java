package c92;

import android.graphics.Canvas;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import com.tencent.mm.plugin.finder.feed.cf;
import com.tencent.mm.plugin.finder.feed.j10;
import com.tencent.mm.plugin.finder.live.ktv.view.render.KtvRenderLayoutView;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import java.util.Map;
import kotlin.jvm.internal.o;
import q92.l;

/* loaded from: classes13.dex */
public final class g implements c, TextureView.SurfaceTextureListener {

    /* renamed from: d, reason: collision with root package name */
    public final p82.e f21039d;

    /* renamed from: e, reason: collision with root package name */
    public TextureView f21040e;

    /* renamed from: f, reason: collision with root package name */
    public b f21041f;

    public g(TextureView textureView, p82.e eVar) {
        this.f21039d = eVar;
        this.f21040e = textureView;
        if (textureView != null) {
            textureView.setOpaque(false);
        }
        if (textureView == null) {
            return;
        }
        textureView.setSurfaceTextureListener(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0055  */
    @Override // c92.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(c92.b r7) {
        /*
            r6 = this;
            r6.f21041f = r7
            p82.e r7 = r6.f21039d
            boolean r0 = r7 instanceof q92.l
            r1 = 0
            if (r0 == 0) goto Ld
            r0 = r7
            q92.l r0 = (q92.l) r0
            goto Le
        Ld:
            r0 = r1
        Le:
            r2 = 0
            if (r0 == 0) goto L22
            com.tencent.mm.plugin.finder.feed.j10 r0 = r0.f333921b
            if (r0 == 0) goto L22
            com.tencent.mm.plugin.finder.feed.cf r0 = (com.tencent.mm.plugin.finder.feed.cf) r0
            com.tencent.mm.plugin.finder.feed.jf r0 = r0.f100608a
            com.tencent.mm.plugin.finder.storage.FeedData r0 = r0.f101206h
            if (r0 == 0) goto L22
            long r2 = r0.getFeedId()
        L22:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "setCallback feedId:"
            r0.<init>(r4)
            r0.append(r2)
            java.lang.String r4 = " fromFeed:"
            r0.append(r4)
            if (r7 == 0) goto L3d
            boolean r4 = r7.h()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            goto L3e
        L3d:
            r4 = r1
        L3e:
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r4 = "KtvTextureViewRender"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r1)
            r0 = 0
            if (r7 == 0) goto L55
            boolean r7 = r7.h()
            r5 = 1
            if (r7 != r5) goto L55
            goto L56
        L55:
            r5 = r0
        L56:
            if (r5 != 0) goto Lb3
            k62.c r7 = k62.c.f286602a
            boolean r7 = r7.a(r2)
            java.util.Map r5 = k62.c.f286605d
            if (r7 != 0) goto L67
            r5.clear()
            r7 = r1
            goto L71
        L67:
            java.lang.Long r7 = java.lang.Long.valueOf(r2)
            java.lang.Object r7 = r5.remove(r7)
            android.graphics.SurfaceTexture r7 = (android.graphics.SurfaceTexture) r7
        L71:
            if (r7 == 0) goto Lb3
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "setSurfaceTexture surface="
            r2.<init>(r3)
            r2.append(r7)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r1)
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 26
            if (r2 < r3) goto L97
            boolean r2 = r7.isReleased()
            if (r2 == 0) goto L97
            java.lang.String r7 = "Cannot use released SurfaceTexture"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r7, r1)
            return
        L97:
            android.view.TextureView r1 = r6.f21040e
            if (r1 == 0) goto L9e
            r1.setSurfaceTexture(r7)
        L9e:
            android.view.TextureView r1 = r6.f21040e
            if (r1 == 0) goto La7
            int r1 = r1.getWidth()
            goto La8
        La7:
            r1 = r0
        La8:
            android.view.TextureView r2 = r6.f21040e
            if (r2 == 0) goto Lb0
            int r0 = r2.getHeight()
        Lb0:
            r6.onSurfaceTextureAvailable(r7, r1, r0)
        Lb3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c92.g.a(c92.b):void");
    }

    @Override // c92.c
    public Canvas lockCanvas() {
        TextureView textureView = this.f21040e;
        if (textureView != null) {
            return textureView.lockCanvas();
        }
        return null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surface, int i16, int i17) {
        o.g(surface, "surface");
        TextureView textureView = this.f21040e;
        if (textureView != null) {
            textureView.setOpaque(false);
        }
        b bVar = this.f21041f;
        if (bVar != null) {
            KtvRenderLayoutView ktvRenderLayoutView = (KtvRenderLayoutView) bVar;
            m2.j(ktvRenderLayoutView.f105791d, "onViewCreated", null);
            e92.e eVar = ktvRenderLayoutView.f105793f;
            if (eVar == null) {
                o.o("drawerLooper");
                throw null;
            }
            eVar.d();
        }
        String str = String.format("onSurfaceTextureAvailable width=%d,height=%d", Arrays.copyOf(new Object[]{Integer.valueOf(i16), Integer.valueOf(i17)}, 2));
        o.f(str, "format(...)");
        m2.j("KtvTextureViewRender", str, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        j10 j10Var;
        FeedData feedData;
        o.g(surface, "surface");
        p82.e eVar = this.f21039d;
        if (eVar != null && eVar.h()) {
            l lVar = eVar instanceof l ? (l) eVar : null;
            long feedId = 0;
            if (lVar != null && (j10Var = lVar.f333921b) != null && (feedData = ((cf) j10Var).f100608a.f101206h) != null) {
                feedId = feedData.getFeedId();
            }
            m2.j("KtvTextureViewRender", "onSurfaceTextureDestroyed feedId:" + feedId, null);
            k62.c cVar = k62.c.f286602a;
            m2.j("FinderLiveFeedDataCnl", "saveKTVSurfaceTexture feedId: " + feedId, null);
            Map ktvSurfaceTextureMap = k62.c.f286605d;
            o.f(ktvSurfaceTextureMap, "ktvSurfaceTextureMap");
            ktvSurfaceTextureMap.put(Long.valueOf(feedId), surface);
        }
        b bVar = this.f21041f;
        if (bVar != null) {
            KtvRenderLayoutView ktvRenderLayoutView = (KtvRenderLayoutView) bVar;
            e92.e eVar2 = ktvRenderLayoutView.f105793f;
            if (eVar2 == null) {
                o.o("drawerLooper");
                throw null;
            }
            eVar2.a();
            m2.j(ktvRenderLayoutView.f105791d, "onViewDestroyed", null);
        }
        return !(eVar != null ? eVar.h() : false);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i16, int i17) {
        o.g(surface, "surface");
        b bVar = this.f21041f;
        if (bVar != null) {
            m2.j(((KtvRenderLayoutView) bVar).f105791d, "onViewChanged", null);
        }
        String str = String.format("onSurfaceTextureSizeChanged width=%d,height=%d", Arrays.copyOf(new Object[]{Integer.valueOf(i16), Integer.valueOf(i17)}, 2));
        o.f(str, "format(...)");
        m2.j("KtvTextureViewRender", str, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        o.g(surface, "surface");
    }

    @Override // c92.c
    public void unlockCanvasAndPost(Canvas canvas) {
        TextureView textureView = this.f21040e;
        if (textureView != null) {
            o.d(canvas);
            textureView.unlockCanvasAndPost(canvas);
        }
    }
}

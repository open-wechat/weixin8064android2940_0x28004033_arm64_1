package com.tencent.mm.plugin.thumbplayer.view.recycler;

import android.content.Context;
import android.util.AttributeSet;
import android.view.Surface;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.thumbplayer.view.MMThumbPlayerTextureView;
import com.tencent.mm.sdk.platformtools.m2;
import e74.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import y64.v;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u00013B\u001b\b\u0016\u0012\u0006\u0010+\u001a\u00020*\u0012\b\u0010-\u001a\u0004\u0018\u00010,\u00a2\u0006\u0004\b.\u0010/B#\b\u0016\u0012\u0006\u0010+\u001a\u00020*\u0012\b\u0010-\u001a\u0004\u0018\u00010,\u0012\u0006\u00101\u001a\u000200\u00a2\u0006\u0004\b.\u00102J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0007H\u0016R\u0017\u0010\u0011\u001a\u00020\f8\u0006\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0019\u001a\u0004\u0018\u00010\u00128\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010!\u001a\u0004\u0018\u00010\u001a8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R$\u0010)\u001a\u0004\u0018\u00010\"8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(\u00a8\u00064"}, d2 = {"Lcom/tencent/mm/plugin/thumbplayer/view/recycler/MMRecyclerVideoLayout;", "Landroid/widget/FrameLayout;", "Le74/a;", "Lr64/a;", "mediaInfo", "Loh5/f0;", "setMediaInfo", "", "isMute", "setMute", "isLoop", "setLoop", "", "d", "Ljava/lang/String;", "getTAG", "()Ljava/lang/String;", "TAG", "Ly64/v;", "e", "Ly64/v;", "getPlayer$plugin_thumbplayer_release", "()Ly64/v;", "setPlayer$plugin_thumbplayer_release", "(Ly64/v;)V", "player", "Lcom/tencent/mm/plugin/thumbplayer/view/MMThumbPlayerTextureView;", "f", "Lcom/tencent/mm/plugin/thumbplayer/view/MMThumbPlayerTextureView;", "getTextureView$plugin_thumbplayer_release", "()Lcom/tencent/mm/plugin/thumbplayer/view/MMThumbPlayerTextureView;", "setTextureView$plugin_thumbplayer_release", "(Lcom/tencent/mm/plugin/thumbplayer/view/MMThumbPlayerTextureView;)V", "textureView", "Landroid/view/Surface;", "g", "Landroid/view/Surface;", "getSurface$plugin_thumbplayer_release", "()Landroid/view/Surface;", "setSurface$plugin_thumbplayer_release", "(Landroid/view/Surface;)V", "surface", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "e74/c", "plugin-thumbplayer_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public class MMRecyclerVideoLayout extends FrameLayout implements a {

    /* renamed from: d, reason: from kotlin metadata */
    public final String TAG;

    /* renamed from: e, reason: from kotlin metadata */
    public v player;

    /* renamed from: f, reason: from kotlin metadata */
    public MMThumbPlayerTextureView textureView;

    /* renamed from: g, reason: from kotlin metadata */
    public Surface surface;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMRecyclerVideoLayout(Context context) {
        super(context);
        o.g(context, "context");
        this.TAG = "MicroMsg.TP.MMRecyclerVideoLayout@" + hashCode();
    }

    public void a() {
        Context context = getContext();
        o.f(context, "getContext(...)");
        this.player = new v(context);
        MMThumbPlayerTextureView mMThumbPlayerTextureView = new MMThumbPlayerTextureView(getContext());
        this.textureView = mMThumbPlayerTextureView;
        mMThumbPlayerTextureView.setAlpha(1.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b() {
        /*
            Method dump skipped, instructions count: 214
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.thumbplayer.view.recycler.MMRecyclerVideoLayout.b():void");
    }

    /* renamed from: getPlayer$plugin_thumbplayer_release, reason: from getter */
    public final v getPlayer() {
        return this.player;
    }

    /* renamed from: getSurface$plugin_thumbplayer_release, reason: from getter */
    public final Surface getSurface() {
        return this.surface;
    }

    public final String getTAG() {
        return this.TAG;
    }

    /* renamed from: getTextureView$plugin_thumbplayer_release, reason: from getter */
    public final MMThumbPlayerTextureView getTextureView() {
        return this.textureView;
    }

    @Override // e74.a
    public void setLoop(boolean z16) {
        v vVar = this.player;
        if (vVar != null) {
            vVar.A(z16);
        }
    }

    @Override // e74.a
    public void setMediaInfo(r64.a mediaInfo) {
        o.g(mediaInfo, "mediaInfo");
        m2.j(this.TAG, "setMediaInfo:" + mediaInfo, null);
        v vVar = this.player;
        if (vVar != null) {
            vVar.B(mediaInfo);
        }
    }

    @Override // e74.a
    public void setMute(boolean z16) {
        v vVar = this.player;
        if (vVar != null) {
            vVar.C(z16);
        }
    }

    public final void setPlayer$plugin_thumbplayer_release(v vVar) {
        this.player = vVar;
    }

    public final void setSurface$plugin_thumbplayer_release(Surface surface) {
        this.surface = surface;
    }

    public final void setTextureView$plugin_thumbplayer_release(MMThumbPlayerTextureView mMThumbPlayerTextureView) {
        this.textureView = mMThumbPlayerTextureView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMRecyclerVideoLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.TAG = "MicroMsg.TP.MMRecyclerVideoLayout@" + hashCode();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MMRecyclerVideoLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.TAG = "MicroMsg.TP.MMRecyclerVideoLayout@" + hashCode();
    }
}

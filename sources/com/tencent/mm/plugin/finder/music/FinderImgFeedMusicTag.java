package com.tencent.mm.plugin.finder.music;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import d05.u;
import di5.a;
import di5.l;
import dz0.w6;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import o32.g;
import oh5.n;
import tf2.v;
import tf2.w;
import tf2.x;
import tf2.y;
import tf2.z;
import uf2.d;
import uf2.h;
import vp2.b;
import wq4.bb2;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0006\u0010F\u001a\u00020E\u0012\b\u0010H\u001a\u0004\u0018\u00010G\u00a2\u0006\u0004\bI\u0010JB#\b\u0016\u0012\u0006\u0010F\u001a\u00020E\u0012\b\u0010H\u001a\u0004\u0018\u00010G\u0012\u0006\u0010L\u001a\u00020K\u00a2\u0006\u0004\bI\u0010MR$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\u0011\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u001c\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u001a\u0010\u0016\"\u0004\b\u001b\u0010\u0018R\"\u0010\u001e\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001d\u0010\u0014\u001a\u0004\b\u001e\u0010\u0016\"\u0004\b\u001f\u0010\u0018R$\u0010'\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010+\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b(\u0010\u0014\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018R$\u00103\u001a\u0004\u0018\u00010,8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R.\u0010<\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u000205048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R(\u0010D\u001a\b\u0012\u0004\u0012\u0002050=8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C\u00a8\u0006N"}, d2 = {"Lcom/tencent/mm/plugin/finder/music/FinderImgFeedMusicTag;", "Landroid/widget/FrameLayout;", "Lwq4/bb2;", "d", "Lwq4/bb2;", "getMusicInfo", "()Lwq4/bb2;", "setMusicInfo", "(Lwq4/bb2;)V", "musicInfo", "Luf2/h;", "e", "Luf2/h;", "getPlayer", "()Luf2/h;", "setPlayer", "(Luf2/h;)V", "player", "", "f", "Z", "isMusicFocused", "()Z", "setMusicFocused", "(Z)V", "g", "getShouldMusicResume", "setShouldMusicResume", "shouldMusicResume", "h", "isMusicPauseManually", "setMusicPauseManually", "Landroid/animation/ObjectAnimator;", "i", "Landroid/animation/ObjectAnimator;", "getRotate", "()Landroid/animation/ObjectAnimator;", "setRotate", "(Landroid/animation/ObjectAnimator;)V", FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, "m", "getShouldImgLoop", "setShouldImgLoop", "shouldImgLoop", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "n", "Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "getMusicIcon", "()Lcom/tencent/mm/ui/widget/imageview/WeImageView;", "setMusicIcon", "(Lcom/tencent/mm/ui/widget/imageview/WeImageView;)V", "musicIcon", "Lkotlin/Function1;", "Loh5/f0;", "o", "Ldi5/l;", "getOnPlayCallback", "()Ldi5/l;", "setOnPlayCallback", "(Ldi5/l;)V", "onPlayCallback", "Lkotlin/Function0;", "p", "Ldi5/a;", "getOnHeadsetStateChangePauseMusicTag", "()Ldi5/a;", "setOnHeadsetStateChangePauseMusicTag", "(Ldi5/a;)V", "onHeadsetStateChangePauseMusicTag", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderImgFeedMusicTag extends FrameLayout {

    /* renamed from: r, reason: collision with root package name */
    public static final /* synthetic */ int f114515r = 0;

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public bb2 musicInfo;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public h player;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public boolean isMusicFocused;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public boolean shouldMusicResume;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public boolean isMusicPauseManually;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public ObjectAnimator rotate;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public boolean shouldImgLoop;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public WeImageView musicIcon;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public l onPlayCallback;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public a onHeadsetStateChangePauseMusicTag;

    /* renamed from: q, reason: collision with root package name */
    public final b f114526q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderImgFeedMusicTag(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        o.g(context, "context");
        this.onPlayCallback = z.f364241d;
        this.onHeadsetStateChangePauseMusicTag = y.f364240d;
        this.f114526q = new x(this);
        c(context);
    }

    public static final void b(bb2 bb2Var, FinderImgFeedMusicTag finderImgFeedMusicTag, bb2 musicInfo) {
        m2.j("FinderImgFeedMusicTag", "[bindMusicInfo] musicInfo:" + bb2Var.getString(2) + ",viewID:" + finderImgFeedMusicTag, null);
        finderImgFeedMusicTag.musicInfo = bb2Var;
        if (finderImgFeedMusicTag.player != null) {
            StringBuilder sb6 = new StringBuilder("[bindMusicInfo] this.player is not null and isPlaying = ");
            h hVar = finderImgFeedMusicTag.player;
            sb6.append(hVar != null ? Boolean.valueOf(hVar.isPlaying()) : null);
            m2.j("FinderImgFeedMusicTag", sb6.toString(), null);
            h hVar2 = finderImgFeedMusicTag.player;
            if (hVar2 != null) {
                hVar2.release();
            }
            Context context = finderImgFeedMusicTag.getContext();
            o.f(context, "getContext(...)");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((v) zVar.a((AppCompatActivity) context).a(v.class)).C3(finderImgFeedMusicTag);
        }
        Context context2 = finderImgFeedMusicTag.getContext();
        o.f(context2, "getContext(...)");
        o.g(musicInfo, "musicInfo");
        a20 a20Var = a20.f118939a;
        finderImgFeedMusicTag.player = ((Boolean) ((g) ((n) a20.f119191qc).getValue()).p()).booleanValue() ? new uf2.g(context2, musicInfo) : new d(context2, musicInfo);
        Context context3 = finderImgFeedMusicTag.getContext();
        o.f(context3, "getContext(...)");
        d05.z zVar2 = d05.z.f207384a;
        if (!(context3 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        v vVar = (v) zVar2.a((AppCompatActivity) context3).a(v.class);
        h hVar3 = finderImgFeedMusicTag.player;
        o.d(hVar3);
        vVar.getClass();
        HashMap map = vVar.f364236d;
        if (map.containsKey(finderImgFeedMusicTag)) {
            vVar.C3(finderImgFeedMusicTag);
            map.put(finderImgFeedMusicTag, hVar3);
            m2.j("FinderImgFeedMusicPlayer", finderImgFeedMusicTag.getId() + " attach, already exist", null);
            return;
        }
        map.put(finderImgFeedMusicTag, hVar3);
        m2.j("FinderImgFeedMusicPlayer", finderImgFeedMusicTag.getId() + " attach, player size:" + map.size(), null);
    }

    public final void a(bb2 bb2Var) {
        if (bb2Var != null) {
            bb2 bb2Var2 = this.musicInfo;
            if (bb2Var2 == null) {
                b(bb2Var, this, bb2Var);
                return;
            }
            o.d(bb2Var2);
            boolean z16 = false;
            if (o.b(bb2Var2.getString(0), bb2Var.getString(0))) {
                h hVar = this.player;
                if (hVar != null && hVar.isPlaying()) {
                    z16 = true;
                }
                if (z16) {
                    StringBuilder sb6 = new StringBuilder("[bindMusicInfo] already bind and playing,musicName = ");
                    bb2 bb2Var3 = this.musicInfo;
                    sb6.append(bb2Var3 != null ? bb2Var3.getString(2) : null);
                    m2.j("FinderImgFeedMusicTag", sb6.toString(), null);
                    return;
                }
            }
            g();
            b(bb2Var, this, bb2Var);
        }
    }

    public final void c(Context context) {
        View viewInflate = ad.b(context).inflate(R.layout.aea, (ViewGroup) null);
        o.e(viewInflate, "null cannot be cast to non-null type com.tencent.mm.ui.widget.imageview.WeImageView");
        WeImageView weImageView = (WeImageView) viewInflate;
        this.musicIcon = weImageView;
        addView(weImageView);
        WeImageView weImageView2 = this.musicIcon;
        ViewGroup.LayoutParams layoutParams = weImageView2 != null ? weImageView2.getLayoutParams() : null;
        o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        WeImageView weImageView3 = this.musicIcon;
        if (weImageView3 != null) {
            weImageView3.setImageDrawable(gk.e(context, R.raw.finder_bgm_gif_first_page, is4.a.d(context, R.color.FG_2)));
        }
        post(new w(this, context));
    }

    public final void d(boolean z16) {
        h hVar;
        if (this.musicInfo == null || (hVar = this.player) == null) {
            return;
        }
        if (hVar != null) {
            hVar.pause();
        }
        if (!z16) {
            f();
        }
        this.onPlayCallback.invoke(Boolean.FALSE);
    }

    public final void e() {
        h hVar;
        Window window;
        if (this.musicInfo == null || (hVar = this.player) == null) {
            StringBuilder sb6 = new StringBuilder("[playMusic] musicInfo = ");
            bb2 bb2Var = this.musicInfo;
            sb6.append(bb2Var != null ? bb2Var.getString(2) : null);
            sb6.append(",player = ");
            sb6.append(this.player);
            sb6.append(",viewID:");
            sb6.append(this);
            m2.j("FinderImgFeedMusicTag", sb6.toString(), null);
            return;
        }
        this.isMusicFocused = true;
        this.shouldMusicResume = true;
        if (hVar != null && hVar.isPlaying()) {
            m2.j("FinderImgFeedMusicTag", "music playing", null);
            return;
        }
        if (this.isMusicPauseManually) {
            m2.j("FinderImgFeedMusicTag", "music pause Manually, dont play", null);
            return;
        }
        if (this.musicInfo != null) {
            StringBuilder sb7 = new StringBuilder("[playMusic] play success musicInfo:");
            bb2 bb2Var2 = this.musicInfo;
            sb7.append(bb2Var2 != null ? bb2Var2.getString(2) : null);
            sb7.append(",viewID:");
            sb7.append(this);
            m2.j("FinderImgFeedMusicTag", sb7.toString(), null);
            h hVar2 = this.player;
            if (hVar2 != null) {
                hVar2.play();
            }
            Context context = getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null && (window = activity.getWindow()) != null) {
                m2.j("FinderImgFeedMusicTag", "keepScreenOn", null);
                window.addFlags(128);
            }
            this.onPlayCallback.invoke(Boolean.TRUE);
        }
    }

    public final void f() {
        Window window;
        Context context = getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        m2.j("FinderImgFeedMusicTag", "releaseScreenOn", null);
        window.clearFlags(128);
    }

    public final void g() {
        ObjectAnimator objectAnimator = this.rotate;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        clearAnimation();
        this.isMusicFocused = false;
        this.shouldMusicResume = false;
        this.isMusicPauseManually = false;
        h hVar = this.player;
        if (hVar != null) {
            hVar.release();
        }
        this.musicInfo = null;
        Context context = getContext();
        o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((v) zVar.a((AppCompatActivity) context).a(v.class)).C3(this);
    }

    public final WeImageView getMusicIcon() {
        return this.musicIcon;
    }

    public final bb2 getMusicInfo() {
        return this.musicInfo;
    }

    public final a getOnHeadsetStateChangePauseMusicTag() {
        return this.onHeadsetStateChangePauseMusicTag;
    }

    public final l getOnPlayCallback() {
        return this.onPlayCallback;
    }

    public final h getPlayer() {
        return this.player;
    }

    public final ObjectAnimator getRotate() {
        return this.rotate;
    }

    public final boolean getShouldImgLoop() {
        return this.shouldImgLoop;
    }

    public final boolean getShouldMusicResume() {
        return this.shouldMusicResume;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        FinderVideoRecycler finderVideoRecycler = (FinderVideoRecycler) u.f207372a.e(w6.class).a(FinderVideoRecycler.class);
        b listener = this.f114526q;
        finderVideoRecycler.getClass();
        o.g(listener, "listener");
        finderVideoRecycler.f125674s.add(listener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        d(true);
        FinderVideoRecycler finderVideoRecycler = (FinderVideoRecycler) u.f207372a.e(w6.class).a(FinderVideoRecycler.class);
        b listener = this.f114526q;
        finderVideoRecycler.getClass();
        o.g(listener, "listener");
        finderVideoRecycler.f125674s.remove(listener);
    }

    public final void setMusicFocused(boolean z16) {
        this.isMusicFocused = z16;
    }

    public final void setMusicIcon(WeImageView weImageView) {
        this.musicIcon = weImageView;
    }

    public final void setMusicInfo(bb2 bb2Var) {
        this.musicInfo = bb2Var;
    }

    public final void setMusicPauseManually(boolean z16) {
        this.isMusicPauseManually = z16;
    }

    public final void setOnHeadsetStateChangePauseMusicTag(a aVar) {
        o.g(aVar, "<set-?>");
        this.onHeadsetStateChangePauseMusicTag = aVar;
    }

    public final void setOnPlayCallback(l lVar) {
        o.g(lVar, "<set-?>");
        this.onPlayCallback = lVar;
    }

    public final void setPlayer(h hVar) {
        this.player = hVar;
    }

    public final void setRotate(ObjectAnimator objectAnimator) {
        this.rotate = objectAnimator;
    }

    public final void setShouldImgLoop(boolean z16) {
        this.shouldImgLoop = z16;
    }

    public final void setShouldMusicResume(boolean z16) {
        this.shouldMusicResume = z16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderImgFeedMusicTag(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.onPlayCallback = z.f364241d;
        this.onHeadsetStateChangePauseMusicTag = y.f364240d;
        this.f114526q = new x(this);
        c(context);
    }
}

package xm2;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout;
import wq4.q04;

/* loaded from: classes10.dex */
public final class p4 implements l9 {

    /* renamed from: a, reason: collision with root package name */
    public final MMTPEffectVideoLayout f425115a;

    public p4(Context context, q04 media) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(media, "media");
        MMTPEffectVideoLayout mMTPEffectVideoLayout = new MMTPEffectVideoLayout(context);
        this.f425115a = mMTPEffectVideoLayout;
        oe2.p4 p4Var = new oe2.p4(media, f40.f119633t, "xV10", 0, 0, null, false, null, 248, null);
        r64.a aVar = new r64.a(p4Var.m(), p4Var.getPath(), p4Var.getUrl() + '/' + p4Var.i(), (int) media.getFloat(4), (int) media.getFloat(5));
        aVar.f342868d = media.getString(17);
        mMTPEffectVideoLayout.f();
        mMTPEffectVideoLayout.setMediaInfo(aVar);
        y64.b player = mMTPEffectVideoLayout.getPlayer();
        if (player != null) {
            ((y64.v) player).f432468k = true;
        }
        y64.b player2 = mMTPEffectVideoLayout.getPlayer();
        if (player2 != null) {
            ((y64.v) player2).C(true);
        }
        y64.b player3 = mMTPEffectVideoLayout.getPlayer();
        if (player3 != null) {
            ((y64.v) player3).O();
        }
    }

    @Override // xm2.l9
    public void a(di5.a onReady, di5.a onDestroy, di5.l onSeekFrame) {
        kotlin.jvm.internal.o.g(onReady, "onReady");
        kotlin.jvm.internal.o.g(onDestroy, "onDestroy");
        kotlin.jvm.internal.o.g(onSeekFrame, "onSeekFrame");
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.f425115a;
        mMTPEffectVideoLayout.setOnFirstFrameAvailable(new n4(this, onReady));
        mMTPEffectVideoLayout.setOnFrameAvailable(new o4(this, onSeekFrame));
    }

    @Override // xm2.l9
    public void destroy() {
        MMTPEffectVideoLayout mMTPEffectVideoLayout = this.f425115a;
        y64.b player = mMTPEffectVideoLayout.getPlayer();
        if (player != null) {
            ((y64.v) player).P();
        }
        y64.b player2 = mMTPEffectVideoLayout.getPlayer();
        if (player2 != null) {
            player2.recycle();
        }
        mMTPEffectVideoLayout.g();
    }

    @Override // xm2.l9
    public Bitmap getBitmap() {
        return this.f425115a.getBitmap();
    }

    @Override // xm2.l9
    public long getCurrentPositionMs() {
        y64.b player = this.f425115a.getPlayer();
        if (player != null) {
            return ((y64.v) player).o();
        }
        return 0L;
    }

    @Override // xm2.l9
    public View getView() {
        return this.f425115a;
    }

    @Override // xm2.l9
    public void resume() {
        y64.b player = this.f425115a.getPlayer();
        if (player != null) {
            ((y64.v) player).O();
        }
    }

    @Override // xm2.l9
    public void seekTo(long j16) {
        y64.b player = this.f425115a.getPlayer();
        if (player != null) {
            y64.b.g(player, (int) j16, true, null, 4, null);
        }
    }
}

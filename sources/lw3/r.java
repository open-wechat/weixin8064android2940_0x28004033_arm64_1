package lw3;

import android.content.Context;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout;
import com.tencent.mm.vfs.w6;
import ui3.z;
import y64.v;

/* loaded from: classes10.dex */
public final class r extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f301219f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f301220g;

    /* renamed from: h, reason: collision with root package name */
    public RecordConfigProvider f301221h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(z status) {
        super(status, null);
        kotlin.jvm.internal.o.g(status, "status");
        this.f301219f = oh5.h.a(new o(this));
        this.f301220g = oh5.h.a(new n(this));
    }

    public final MMTPEffectVideoLayout A() {
        SnsMethodCalculate.markStartTimeMs("getEffectView", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
        MMTPEffectVideoLayout mMTPEffectVideoLayout = (MMTPEffectVideoLayout) ((oh5.n) this.f301219f).getValue();
        SnsMethodCalculate.markEndTimeMs("getEffectView", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
        return mMTPEffectVideoLayout;
    }

    @Override // ki3.r2
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
        y64.b player = A().getPlayer();
        if (player != null) {
            y64.b.h(player, false, false, 3, null);
        }
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
    }

    @Override // ki3.r2
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
        y64.b player = A().getPlayer();
        if (player != null) {
            ((v) player).O();
        }
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
    }

    @Override // ki3.r2
    public void release() {
        SnsMethodCalculate.markStartTimeMs("release", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
        y64.b player = A().getPlayer();
        if (player != null) {
            ((v) player).P();
        }
        y64.b player2 = A().getPlayer();
        if (player2 != null) {
            player2.recycle();
        }
        A().g();
        SnsMethodCalculate.markEndTimeMs("release", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        r64.a aVar;
        SnsMethodCalculate.markStartTimeMs("initLogic", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        this.f301221h = configProvider;
        String str = w6.k(configProvider.A) ? configProvider.A : configProvider.D;
        kotlin.jvm.internal.o.d(str);
        SnsMethodCalculate.markStartTimeMs("prepareAndPlayVideo", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
        vc5.g.c("MicroMsg.SnsCoverEffectPreviewPlugin", "prepareAndPlayVideo path:".concat(str));
        A().f();
        SnsMethodCalculate.markStartTimeMs("getLocalTPMediaInfo", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str, true);
        if (bVarC == null) {
            aVar = new r64.a("", "", str, 0, 0);
            SnsMethodCalculate.markEndTimeMs("getLocalTPMediaInfo", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
        } else {
            r64.a aVar2 = new r64.a("", str, "", bVarC.f152632c, bVarC.f152633d);
            aVar2.f342869e = true;
            aVar2.f342875k = bVarC.f152643n;
            SnsMethodCalculate.markEndTimeMs("getLocalTPMediaInfo", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
            aVar = aVar2;
        }
        A().setMediaInfo(aVar);
        y64.b player = A().getPlayer();
        if (player != null) {
            ((v) player).f432468k = true;
        }
        y64.b player2 = A().getPlayer();
        if (player2 != null) {
            ((v) player2).A(true);
        }
        y64.b player3 = A().getPlayer();
        if (player3 != null) {
            ((v) player3).O();
        }
        A().getEffectRenderReport().f316977b = 1;
        int i16 = aVar.f342886v;
        if (i16 > 0 || aVar.f342887w > 0) {
            int i17 = aVar.f342875k;
            if (((i17 == 90 || i17 == 270) ? (i16 * 1.0f) / aVar.f342887w : (aVar.f342887w * 1.0f) / i16) < 1.7777778f) {
                A().getEffectManager().d();
            }
            A().setOnFirstFrameAvailable(new p(str, this));
            SnsMethodCalculate.markEndTimeMs("prepareAndPlayVideo", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
        } else {
            SnsMethodCalculate.markEndTimeMs("prepareAndPlayVideo", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
        }
        SnsMethodCalculate.markEndTimeMs("initLogic", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
    }

    public final Context z() {
        SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
        Context context = (Context) ((oh5.n) this.f301220g).getValue();
        SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.cover.edit.plugin.SnsCoverEffectPreviewPlugin");
        return context;
    }
}

package ez3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.z;
import iw1.d0;

/* loaded from: classes4.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i f224703d = new i();

    public i() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$config$2");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$config$2");
        String str = z.f182616a;
        SnsMethodCalculate.markStartTimeMs("getReleaseConfig", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig$Companion");
        r rVar = new r(true, pg.a.d(d0.clicfg_timeline_unread_jump_min_interval_android, 3600L), pg.a.d(d0.clicfg_timeline_unread_jump_max_interval_android, 86400L), pg.a.d(d0.clicfg_timeline_unread_jump_min_feeds_android, 5L), pg.a.d(d0.clicfg_timeline_unread_jump_min_skip_feeds_android, 10L), pg.a.d(d0.clicfg_timeline_unread_jump_not_ws_percent_android, 0L), pg.a.d(d0.clicfg_timeline_unread_jump_read_continuous_feeds_android, 2L), pg.a.a(d0.clicfg_timeline_unread_jump_indicator_index_offset_android, 1), pg.a.d(d0.clicfg_timeline_unread_jump_indicator_expose_interval_android, 14400L));
        SnsMethodCalculate.markEndTimeMs("getReleaseConfig", "com.tencent.mm.plugin.sns.ui.improve.component.unread.SnsUnReadConfig$Companion");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$config$2");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.improve.component.unread.ImproveUnreadUIC$config$2");
        return rVar;
    }
}

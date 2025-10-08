package x52;

import com.tencent.tavkit.component.TAVExporter;
import com.tencent.tavkit.component.TAVPlayer;
import com.tencent.wxmm.v2helper;

/* loaded from: classes6.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final o1 f420612d = new o1();

    public o1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        r32.a aVar = new r32.a(-1, "\u76f4\u64ad\u91c7\u96c6debug\u5206\u8fa8\u7387", null);
        o32.g.d(aVar, iw1.d0.clicfg_live_anchor_debug_camera_resolution, false, 2, null);
        aVar.a("LIVE_ANCHOR_DEBUG_CAMERA_RESOLUTION", ph5.c0.i(-1, Integer.valueOf(v2helper.VOIP_ENC_HEIGHT_LV1), Integer.valueOf(TAVPlayer.VIDEO_PLAYER_WIDTH), Integer.valueOf(TAVExporter.VIDEO_EXPORT_WIDTH), 1080), ph5.c0.i("\u4e0d\u914d\u7f6e", "360", "540", "720", "1080"));
        aVar.f316321p = "T5";
        return aVar;
    }
}

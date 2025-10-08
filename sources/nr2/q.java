package nr2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.ITPPlayerListener;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import java.util.HashMap;

/* loaded from: classes14.dex */
public final class q implements ITPPlayerListener.IOnErrorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f313484d;

    public q(v vVar) {
        this.f313484d = vVar;
    }

    @Override // com.tencent.thumbplayer.api.ITPPlayerListener.IOnErrorListener
    public final void onError(ITPPlayer iTPPlayer, int i16, int i17, long j16, long j17) {
        m2.e(this.f313484d.f313509a, "tplayer log " + iTPPlayer + " error " + i16 + ' ' + i17, null);
        t0 t0Var = this.f313484d.f313513e;
        if (t0Var != null) {
            j0 j0Var = (j0) t0Var;
            if (j0Var.f313464a.f313466d.f313493i != null) {
                HashMap map = new HashMap();
                map.put(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, Integer.valueOf(i17));
                map.put("errorType", Integer.valueOf(i16));
                map.put(OpenSDKTool4Assistant.EXTRA_ERROR_MSG, "\u89c6\u9891\u52a0\u8f7d\u5931\u8d25\uff0c\u8bf7\u91cd\u8bd5");
                map.put("errorActionDesc", "\u91cd\u8bd5");
                ((rd5.t0) rd5.t0.f344539d).B(new i0(j0Var, i17, "\u89c6\u9891\u52a0\u8f7d\u5931\u8d25\uff0c\u8bf7\u91cd\u8bd5", map));
            }
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1414, 1);
    }
}

package vi0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oh5.o f382069d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f382070e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(oh5.o oVar, kotlin.jvm.internal.c0 c0Var) {
        super(1);
        this.f382069d = oVar;
        this.f382070e = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject nameAndHash = (JSONObject) obj;
        kotlin.jvm.internal.o.g(nameAndHash, "nameAndHash");
        String str = ((String) this.f382069d.f319917f) + '/' + nameAndHash.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
        if (!w6.k(str)) {
            this.f382070e.f292771d = false;
            m2.e("LiveCore.LiveFilterUtil", "#checkAndMakeToReady childFile:" + str + " is not exist", null);
        }
        return oh5.f0.f319900a;
    }
}

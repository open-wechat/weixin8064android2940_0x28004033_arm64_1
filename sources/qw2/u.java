package qw2;

import android.content.Intent;
import android.view.Display;
import android.view.WindowManager;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.gamelive.GameLiveAppbrandProcessService$EnterFinderLiveRequest;
import com.tencent.mm.plugin.gamelive.GameLiveAppbrandProcessService$EnterFinderLiveResult;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import dz0.na;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import qb2.nc;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014J\"\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016R\u0014\u0010\u000f\u001a\u00020\f8\u0002X\u0082D\u00a2\u0006\u0006\n\u0004\b\r\u0010\u000e\u00a8\u0006\u0012"}, d2 = {"Lqw2/u;", "Lcom/tencent/mm/plugin/appbrand/ipc/v;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "request", "Loh5/f0;", "handleRequest", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "mmOnActivityResult", "", "d", "Ljava/lang/String;", "TAG", "<init>", "()V", "plugin-gamelive_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class u extends com.tencent.mm.plugin.appbrand.ipc.v {

    /* renamed from: d, reason: from kotlin metadata */
    private final String TAG = "MicroMsg.GameLive.EnterFinderLiveTask";

    @Override // com.tencent.mm.plugin.appbrand.ipc.v
    public void handleRequest(AppBrandProxyUIProcessTask$ProcessRequest appBrandProxyUIProcessTask$ProcessRequest) {
        FinderObject finderObject;
        Display defaultDisplay;
        if (!(appBrandProxyUIProcessTask$ProcessRequest instanceof GameLiveAppbrandProcessService$EnterFinderLiveRequest)) {
            m2.s(this.TAG, "handleRequest#EnterFinderTask, request is not EnterFinderRequest", null);
            return;
        }
        String str = this.TAG;
        StringBuilder sb6 = new StringBuilder("handleRequest appid ");
        GameLiveAppbrandProcessService$EnterFinderLiveRequest gameLiveAppbrandProcessService$EnterFinderLiveRequest = (GameLiveAppbrandProcessService$EnterFinderLiveRequest) appBrandProxyUIProcessTask$ProcessRequest;
        sb6.append(gameLiveAppbrandProcessService$EnterFinderLiveRequest.getAppid());
        m2.j(str, sb6.toString(), null);
        int action = gameLiveAppbrandProcessService$EnterFinderLiveRequest.getAction();
        v[] vVarArr = v.f340648d;
        if (action == 0) {
            if (((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Xd()) {
                m2.j(this.TAG, "try to startGame,but isAnchorLiving,finishProcess with error", null);
                finishProcess(new GameLiveAppbrandProcessService$EnterFinderLiveResult(1));
                return;
            } else {
                if (((j20.u) bv4.n0.c(j20.u.class)).f276173f) {
                    m2.j(this.TAG, "try to startGame, but in crash state, decide to recover", null);
                    ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Ca(getActivityContext(), new s(this, appBrandProxyUIProcessTask$ProcessRequest));
                    return;
                }
                m2.j(this.TAG, "startGame", null);
                g1 g1Var = (g1) bv4.n0.c(g1.class);
                MMActivity activityContext = getActivityContext();
                kotlin.jvm.internal.o.f(activityContext, "getActivityContext(...)");
                g1Var.ya(activityContext, gameLiveAppbrandProcessService$EnterFinderLiveRequest.getAppid(), gameLiveAppbrandProcessService$EnterFinderLiveRequest.getVersionType(), true, gameLiveAppbrandProcessService$EnterFinderLiveRequest.getCom.tencent.kinda.framework.widget.tools.ConstantsKinda.INTENT_LITEAPP_PATH java.lang.String(), gameLiveAppbrandProcessService$EnterFinderLiveRequest.getReportInfo(), gameLiveAppbrandProcessService$EnterFinderLiveRequest.getEntranceType(), gameLiveAppbrandProcessService$EnterFinderLiveRequest.getEntranceId());
                finishProcess(new GameLiveAppbrandProcessService$EnterFinderLiveResult(0));
                return;
            }
        }
        v[] vVarArr2 = v.f340648d;
        if (action == 1) {
            s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
            MMActivity activityContext2 = getActivityContext();
            kotlin.jvm.internal.o.f(activityContext2, "getActivityContext(...)");
            ((v4) x0Var).getClass();
            na naVar = (na) bv4.n0.c(na.class);
            Intent intent = new Intent();
            WindowManager windowManager = activityContext2.getWindowManager();
            Integer numValueOf = (windowManager == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null) ? null : Integer.valueOf(defaultDisplay.getRotation());
            if (numValueOf != null && numValueOf.intValue() == 1) {
                intent.putExtra("LANDSCAPE_TYPE", 1);
            } else if (numValueOf != null && numValueOf.intValue() == 3) {
                intent.putExtra("LANDSCAPE_TYPE", 2);
            } else {
                intent.putExtra("LANDSCAPE_TYPE", 0);
            }
            ((com.tencent.mm.plugin.finder.assist.j0) naVar).getClass();
            m2.j("Finder.ActivityRouter", "enterFinderLiveCountDownUI", null);
            intent.setClass(activityContext2, (Class) ((oh5.n) zp2.v0.f446743x).getValue());
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activityContext2, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLiveCountDownUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activityContext2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activityContext2, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterFinderLiveCountDownUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            finishProcess(new GameLiveAppbrandProcessService$EnterFinderLiveResult(0));
            return;
        }
        v[] vVarArr3 = v.f340648d;
        if (action == 2) {
            s00.x0 x0Var2 = (s00.x0) bv4.n0.c(s00.x0.class);
            MMActivity activityContext3 = getActivityContext();
            kotlin.jvm.internal.o.f(activityContext3, "getActivityContext(...)");
            ((v4) x0Var2).getClass();
            zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
            if (v0Var != null && (finderObject = v0Var.f444180m) != null) {
                bv4.m mVarC = bv4.n0.c(na.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                na.c4((na) mVarC, activityContext3, new sf2.f1(FinderItem.Companion.a(finderObject, 16384)), null, 0, 0, 28, null);
            }
            finishProcess(new GameLiveAppbrandProcessService$EnterFinderLiveResult(0));
            return;
        }
        v[] vVarArr4 = v.f340648d;
        if (action == 3) {
            getActivityContext().registerMMOnFragmentActivityResult(this);
            s00.x0 x0Var3 = (s00.x0) bv4.n0.c(s00.x0.class);
            MMActivity activityContext4 = getActivityContext();
            kotlin.jvm.internal.o.f(activityContext4, "getActivityContext(...)");
            t tVar = new t(this);
            ((v4) x0Var3).getClass();
            nc.f334681a.g0(activityContext4, null, tVar);
            return;
        }
        v[] vVarArr5 = v.f340648d;
        if (action == 4) {
            ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).ya(getActivityContext(), true, gameLiveAppbrandProcessService$EnterFinderLiveRequest.getParam() == 1);
            ((j20.u) bv4.n0.c(j20.u.class)).ma();
            finishProcess(new GameLiveAppbrandProcessService$EnterFinderLiveResult(0));
        } else {
            v[] vVarArr6 = v.f340648d;
            if (action == 5) {
                ((v4) ((s00.x0) bv4.n0.c(s00.x0.class))).ya(getActivityContext(), false, false);
                finishProcess(new GameLiveAppbrandProcessService$EnterFinderLiveResult(0));
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.v, com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        super.mmOnActivityResult(i16, i17, intent);
        finishProcess(new GameLiveAppbrandProcessService$EnterFinderLiveResult(0));
    }
}

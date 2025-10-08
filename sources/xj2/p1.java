package xj2;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveLayoutManager;
import com.tencent.mm.plugin.finder.replay.FinderLiveReplayPluginLayout;
import com.tencent.mm.plugin.finder.replay.FinderLiveReplayViewCallback;
import org.json.JSONException;
import pp2.f5;

/* loaded from: classes3.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveReplayViewCallback f424213d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(FinderLiveReplayViewCallback finderLiveReplayViewCallback) {
        super(4);
        this.f424213d = finderLiveReplayViewCallback;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) throws JSONException, Resources.NotFoundException {
        String str;
        long jB3;
        oh5.f0 f0Var;
        xd2.m mVarA;
        xd2.m mVarA2;
        dk2.j jVar;
        dk2.j jVar2;
        dk2.j jVar3;
        int iIntValue = ((Number) obj).intValue();
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        kotlin.jvm.internal.o.g((View) obj2, "<anonymous parameter 1>");
        FinderLiveReplayViewCallback finderLiveReplayViewCallback = this.f424213d;
        FinderLiveLayoutManager finderLiveLayoutManager = finderLiveReplayViewCallback.f117988i;
        View viewFindViewByPosition = finderLiveLayoutManager != null ? finderLiveLayoutManager.findViewByPosition(iIntValue) : null;
        StringBuilder sb6 = new StringBuilder("selectItemView onItemSelected pos:");
        sb6.append(iIntValue);
        sb6.append(",itemView is null:");
        boolean zBooleanValue2 = false;
        sb6.append(viewFindViewByPosition == null);
        sb6.append(",reSelect:");
        sb6.append(zBooleanValue);
        sb6.append('!');
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayViewCallback", sb6.toString(), null);
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (viewFindViewByPosition != null) {
            FinderLiveReplayPluginLayout finderLiveReplayPluginLayout = (FinderLiveReplayPluginLayout) viewFindViewByPosition.findViewById(R.id.fk9);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayViewCallback", "updateLayoutManager:" + iIntValue + ", pluginLayout:" + finderLiveReplayPluginLayout.hashCode() + ",reStart:" + zBooleanValue + '!', null);
            v1 v1Var = finderLiveReplayViewCallback.f117990n;
            v1Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayViewCallback", "before update plugins,pos:" + v1Var.f424243b + ' ' + v1Var.f424242a + ' ' + finderLiveReplayPluginLayout, null);
            FinderLiveReplayPluginLayout finderLiveReplayPluginLayout2 = v1Var.f424242a;
            StringBuilder sb7 = new StringBuilder("replay_step100:deactivate plugin pos:");
            sb7.append(v1Var.f424243b);
            sb7.append('(');
            sb7.append(finderLiveReplayPluginLayout2 != null ? finderLiveReplayPluginLayout2.hashCode() : 0);
            sb7.append(")!");
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayViewCallback", sb7.toString(), null);
            dk2.e eVar = (dk2.e) d05.u.f207372a.e(f5.class).a(dk2.e.class);
            if (finderLiveReplayPluginLayout2 == null || (jVar3 = (dk2.j) finderLiveReplayPluginLayout2.business(dk2.j.class)) == null) {
                str = ")!";
                jB3 = 0;
            } else {
                str = ")!";
                jB3 = jVar3.B3();
            }
            eVar.A3(jB3, (finderLiveReplayPluginLayout2 == null || (jVar2 = (dk2.j) finderLiveReplayPluginLayout2.business(dk2.j.class)) == null) ? 0 : jVar2.f212128q);
            if (finderLiveReplayPluginLayout2 != null) {
                finderLiveReplayPluginLayout2.q();
                finderLiveReplayPluginLayout2.unMount();
            }
            u0 u0Var = k1.f424159r;
            u0Var.a().l(8, (finderLiveReplayPluginLayout2 == null || (jVar = (dk2.j) finderLiveReplayPluginLayout2.business(dk2.j.class)) == null) ? 0L : jVar.B3(), false);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayViewCallback", "after deactivate plugin!", null);
            v1Var.f424242a = finderLiveReplayPluginLayout;
            v1Var.f424243b = iIntValue;
            ak2.c cVar = u0Var.a().f424163b;
            if (cVar != null) {
                cVar.b(iIntValue);
            }
            if (((zd2.x0) finderLiveReplayPluginLayout.getBuContext().a(zd2.x0.class)).f444317q.getLong(0) == 0) {
                ak2.c cVar2 = u0Var.a().f424163b;
                if (cVar2 != null && (mVarA2 = cVar2.a()) != null) {
                    n1.f424198a.c(mVarA2, 2);
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayViewCallback", "replay_step2-2-1#:recoverFromLiveConfig!", null);
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayViewCallback", "replay_step2-2:activate liveId:" + ((dk2.j) finderLiveReplayPluginLayout.business(dk2.j.class)).B3() + ", plugin pos:" + v1Var.f424243b + '(' + finderLiveReplayPluginLayout.hashCode() + str, null);
            u0Var.a().o(finderLiveReplayPluginLayout.getBuContext(), new ak2.a());
            Context context = finderLiveReplayPluginLayout.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                boolean booleanExtra = activity.getIntent().getBooleanExtra("KEY_PARAMS_IS_LIVING", false);
                int intExtra = activity.getIntent().getIntExtra("KEY_PARAMS_START_OFFSET", 0);
                String stringExtra = activity.getIntent().getStringExtra("KEY_PARAMS_REPLAY_SONG_ID");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                String stringExtra2 = activity.getIntent().getStringExtra("KEY_PARAMS_REPLAY_SONG_NAME");
                String str2 = stringExtra2 != null ? stringExtra2 : "";
                dk2.j jVar4 = (dk2.j) u0Var.a().e(dk2.j.class);
                if (jVar4 != null) {
                    jVar4.f212135x = booleanExtra;
                }
                dk2.d dVar = (dk2.d) u0Var.a().e(dk2.d.class);
                if (dVar != null) {
                    dVar.D3(intExtra);
                }
                dk2.j jVar5 = (dk2.j) u0Var.a().e(dk2.j.class);
                if (jVar5 != null) {
                    jVar5.f212136y = stringExtra;
                }
                dk2.j jVar6 = (dk2.j) u0Var.a().e(dk2.j.class);
                if (jVar6 != null) {
                    jVar6.f212137z = str2;
                }
            }
            int i16 = ((dk2.j) finderLiveReplayPluginLayout.getBuContext().a(dk2.j.class)).f212135x ? 4 : 1;
            k1 k1VarA = u0Var.a();
            b liveMsgOffsetProcess = (b) ((oh5.n) new h(u0Var.a(), new ak2.f(i16)).f424138c).getValue();
            kotlin.jvm.internal.o.g(liveMsgOffsetProcess, "liveMsgOffsetProcess");
            k1VarA.f424177p = liveMsgOffsetProcess;
            ak2.c cVar3 = u0Var.a().f424163b;
            if (cVar3 == null || (mVarA = cVar3.a()) == null) {
                f0Var = null;
            } else {
                ak2.c cVar4 = u0Var.a().f424163b;
                if (cVar4 != null) {
                    long jB32 = ((dk2.j) finderLiveReplayPluginLayout.business(dk2.j.class)).B3();
                    oh5.l lVar = cVar4.f4089d;
                    if (lVar != null && ((Number) lVar.f319907d).longValue() == jB32) {
                        zBooleanValue2 = ((Boolean) lVar.f319908e).booleanValue();
                    }
                }
                finderLiveReplayPluginLayout.activate(mVarA, zBooleanValue2, zBooleanValue);
                f0Var = f0Var2;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderLiveReplayViewCallback", "replay_step2-2-1#:FinderLiveData is null!", null);
            }
            finderLiveReplayPluginLayout.mount();
            u0Var.a().p(finderLiveReplayPluginLayout, xb5.o.f422299h);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayViewCallback", "after activate plugin!", null);
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReplayViewCallback", "after update plugins,pos:" + v1Var.f424243b, null);
        }
        return f0Var2;
    }
}

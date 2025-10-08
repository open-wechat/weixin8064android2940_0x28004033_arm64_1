package w72;

import android.content.Intent;
import android.view.View;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import java.util.HashMap;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.flow.i2;
import org.json.JSONException;
import pp2.qa;
import s72.v3;
import wq4.i42;
import wq4.jp1;
import wq4.mo;
import wq4.n95;
import yc2.h0;
import yc2.q1;

/* loaded from: classes2.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ t f389577d;

    /* renamed from: e */
    public final /* synthetic */ n95 f389578e;

    public s(t tVar, n95 n95Var) {
        this.f389577d = tVar;
        this.f389578e = n95Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        String string;
        View view2;
        FinderItem feedObject;
        jp1 liveInfo;
        i2 i2Var;
        i42 i42Var;
        mo moVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/exp/LiveExpTwentyFiveItem$onPollingResult$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        t tVar = this.f389577d;
        v3 v3Var = (v3) tVar.f389527a.a(v3.class);
        FinderJumpInfo finderJumpInfo = (v3Var == null || (i2Var = v3Var.f353422i) == null || (i42Var = (i42) ((g3) i2Var).getValue()) == null || (moVar = (mo) i42Var.getCustom(2)) == null) ? null : (FinderJumpInfo) moVar.getCustom(0);
        if (finderJumpInfo != null) {
            intent.putExtra("KEY_PARAMS_DO_ACTION", 19);
            intent.putExtra("KEY_PARAMS_AUTO_OPEN_JUMP_INFO", finderJumpInfo.getData());
        }
        tVar.getClass();
        HashMap map = new HashMap();
        BaseFinderFeed baseFinderFeed = tVar.f389527a.f369889h;
        if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (string = Long.valueOf(liveInfo.getLong(0)).toString()) == null) {
            string = "";
        }
        map.put("liveid", string);
        map.put("guide_bar_type", "4");
        String string2 = this.f389578e.getString(1);
        map.put("guide_bar_txt", string2 != null ? string2 : "");
        bv4.m mVarC = n0.c(h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.j5((qa) mVarC, q1.J2, map, null, null, null, null, false, 124, null);
        u42.g gVar = tVar.f389527a;
        s0 s0Var = gVar.f369890i;
        if (s0Var == null || (view2 = s0Var.itemView) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/live/exp/LiveExpTwentyFiveItem$onPollingResult$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        v42.g gVar2 = (v42.g) gVar.b(v42.g.class);
        if (gVar2 != null) {
            ((v32.o) gVar2).M3(view2, intent);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/exp/LiveExpTwentyFiveItem$onPollingResult$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

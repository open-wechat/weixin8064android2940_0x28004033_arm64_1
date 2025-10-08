package x94;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.HaoKanActionEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import com.tencent.mm.sdk.platformtools.m2;
import dl.hh;
import org.json.JSONException;
import org.json.JSONObject;
import tw4.u7;
import wq4.ba6;
import wq4.ca6;
import wq4.ma6;

/* loaded from: classes14.dex */
public class p implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStoryBaseVideoUI f421734d;

    public p(TopStoryBaseVideoUI topStoryBaseVideoUI) {
        this.f421734d = topStoryBaseVideoUI;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) throws JSONException {
        String str2;
        k94.j jVar = (k94.j) n1Var;
        ba6 ba6Var = (ba6) jVar.f287868e.f66620a.f66594a;
        View viewI = null;
        TopStoryBaseVideoUI topStoryBaseVideoUI = this.f421734d;
        ma6 ma6Var = jVar.f287870g;
        if (i16 == 0 && i17 == 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("docId", ba6Var.f395397d);
                jSONObject.put("opType", "LIKE");
                jSONObject.put("isLike", ba6Var.f395399f == 4);
            } catch (JSONException unused) {
            }
            if (ma6Var != null) {
                boolean z16 = ba6Var.f395399f == 4;
                ma6Var.R = z16;
                m2.j("MicroMsg.TopStory.TopStoryBaseVideoUI", "setCmtListener onSceneEnd succ, thumb: %s count: %s", Boolean.valueOf(z16), Integer.valueOf(ma6Var.X));
                if (ba6Var.f395399f == 4) {
                    m mVarA = topStoryBaseVideoUI.y0().A(ma6Var);
                    ma6 ma6Var2 = topStoryBaseVideoUI.K.f421714d;
                    if (ma6Var2 != null && (str2 = ma6Var2.f404806h) != null && str2.equals(ma6Var.f404806h) && ((mVarA instanceof z94.d0) || (mVarA instanceof y94.d0))) {
                        viewI = mVarA.i();
                    }
                    if (viewI != null) {
                        topStoryBaseVideoUI.W6(ma6Var, viewI, true);
                        if (mVarA instanceof y94.d0) {
                            mVarA.h().getControlBar().A();
                        }
                    }
                } else {
                    if (((ca6) jVar.f287868e.f66621b.f66604a).f396287e) {
                        tw4.e1.r(topStoryBaseVideoUI, topStoryBaseVideoUI.getString(R.string.f49140k11), "");
                    } else {
                        u7.makeText(topStoryBaseVideoUI.getContext(), R.string.f49141k12, 0).show();
                    }
                    topStoryBaseVideoUI.W6(ma6Var, null, false);
                }
            }
            HaoKanActionEvent haoKanActionEvent = new HaoKanActionEvent();
            String string = jSONObject.toString();
            hh hhVar = haoKanActionEvent.f51778g;
            hhVar.f213034a = string;
            hhVar.f213035b = "";
            haoKanActionEvent.e();
        } else {
            m2.s("MicroMsg.TopStory.TopStoryBaseVideoUI", "NetSceneTopStorySetComment response, errType:%s, errCode:%s, errMsg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            u7.makeText(topStoryBaseVideoUI.getContext(), topStoryBaseVideoUI.getString(R.string.k0_), 0).show();
            if (ma6Var != null) {
                ma6Var.R = !ma6Var.R;
                m2.j("MicroMsg.TopStory.TopStoryBaseVideoUI", "setCmtListener onSceneEnd error, thumb:" + ma6Var.R, null);
            }
        }
        topStoryBaseVideoUI.runOnUiThread(new o(this, jVar));
    }
}

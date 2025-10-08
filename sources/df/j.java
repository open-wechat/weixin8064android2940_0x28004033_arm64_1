package df;

import af.m0;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ITXLivePlayListener;
import com.tencent.rtmp.TXLiveConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class j implements ITXLivePlayListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f210883d;

    public j(b bVar) {
        this.f210883d = bVar;
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onNetStatus(Bundle bundle) throws JSONException {
        b bVar = this.f210883d;
        ef.b bVar2 = bVar.f210835n;
        if (bVar2 != null) {
            int i16 = bVar.f298014d;
            m81.k kVar = (m81.k) bVar2;
            kVar.getClass();
            m81.j jVar = new m81.j(null);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viewId", i16);
                JSONObject jSONObject2 = new JSONObject();
                if (bundle != null) {
                    for (String str : bundle.keySet()) {
                        jSONObject2.put(str, bundle.get(str));
                    }
                }
                jSONObject.put("info", jSONObject2);
                kVar.a(jVar, jSONObject);
            } catch (JSONException e16) {
                m2.e("MicroMsg.SameLayer.AppBrandLivePlayerEventHandler", "onXWebLivePlayerNetStatus fail", e16);
            }
        }
    }

    @Override // com.tencent.rtmp.ITXLivePlayListener
    public void onPlayEvent(int i16, Bundle bundle) throws JSONException {
        if (2006 == i16 || -2301 == i16) {
            this.f210883d.L(new Runnable() { // from class: df.j$$a
                @Override // java.lang.Runnable
                public final void run() {
                    a aVar = this.f210884d.f210883d.f210833i;
                    if (aVar != null) {
                        aVar.r("stop", null);
                    }
                }
            });
        }
        b bVar = this.f210883d;
        ef.b bVar2 = bVar.f210835n;
        if (bVar2 != null) {
            int i17 = bVar.f298014d;
            m81.k kVar = (m81.k) bVar2;
            kVar.getClass();
            m81.i iVar = new m81.i(null);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viewId", i17);
                jSONObject.put("errCode", i16);
                jSONObject.put("errMsg", bundle == null ? "" : bundle.getString(TXLiveConstants.EVT_DESCRIPTION));
                kVar.a(iVar, jSONObject);
            } catch (JSONException e16) {
                m2.e("MicroMsg.SameLayer.AppBrandLivePlayerEventHandler", "onXWebLivePlayerEvent fail", e16);
            }
        }
        b bVar3 = this.f210883d;
        ef.a aVar = bVar3.f210836o;
        if (aVar != null) {
            ((m81.e) aVar).b(bVar3.f298014d, i16, bundle);
        }
        if (i16 == -2301) {
            b bVar4 = this.f210883d;
            m0 m0Var = bVar4.L;
            if (m0Var != null) {
                m0Var.onStop();
            } else {
                bVar4.M = 6;
            }
            m2.j(this.f210883d.w(), "onStop, abandonFocus", null);
            this.f210883d.f210847z.a();
            return;
        }
        if (i16 != 2003) {
            if (i16 == 2006) {
                b bVar5 = this.f210883d;
                m0 m0Var2 = bVar5.L;
                if (m0Var2 != null) {
                    m0Var2.f();
                } else {
                    bVar5.M = 7;
                }
                m2.j(this.f210883d.w(), "onPlayEnd, abandonFocus", null);
                this.f210883d.f210847z.a();
                return;
            }
            if (i16 != 2007) {
                return;
            }
            b bVar6 = this.f210883d;
            m0 m0Var3 = bVar6.L;
            if (m0Var3 != null) {
                m0Var3.i();
                return;
            } else {
                bVar6.M = 0;
                return;
            }
        }
        b bVar7 = this.f210883d;
        m0 m0Var4 = bVar7.L;
        if (m0Var4 != null) {
            m0Var4.l();
            b bVar8 = this.f210883d;
            bVar8.L.d(bVar8.N);
        } else {
            bVar7.M = bVar7.N ? 2 : 3;
        }
        this.f210883d.w();
        boolean z16 = this.f210883d.F;
        b bVar9 = this.f210883d;
        boolean z17 = bVar9.E;
        if (bVar9.F) {
            return;
        }
        b bVar10 = this.f210883d;
        if (bVar10.E || bVar10.y()) {
            return;
        }
        m2.j(this.f210883d.w(), "onPlayEvent play, requestFocus", null);
        if (this.f210883d.f210847z.requestFocus()) {
            return;
        }
        m2.j(this.f210883d.w(), "onPlayEvent play, can not play", null);
        b.r(this.f210883d);
    }
}

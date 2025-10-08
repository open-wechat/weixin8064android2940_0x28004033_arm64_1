package ov2;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.live.TXLivePluginDef;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.luggage.api.GameAtSomeoneConfig;
import com.tencent.mm.plugin.game.luggage.ui.circle.AtSomeoneView;
import com.tencent.mm.sdk.platformtools.z9;
import java.util.ArrayList;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class d implements me1.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f322618a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GameAtSomeoneConfig f322619b;

    public d(kotlin.jvm.internal.h0 h0Var, GameAtSomeoneConfig gameAtSomeoneConfig) {
        this.f322618a = h0Var;
        this.f322619b = gameAtSomeoneConfig;
    }

    @Override // me1.n
    public void a(RecyclerView recyclerView, View view, int i16, long j16) throws JSONException {
        xt2.f fVar;
        ImageView imageView = view != null ? (ImageView) view.findViewById(R.id.a5w) : null;
        if (imageView == null || (fVar = (xt2.f) ((LinkedList) ((AtSomeoneView) this.f322618a.f292782d).getmAdapter().f322655e).get(i16)) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        lf0.g gVar = new lf0.g();
        gVar.h("userName", fVar.f427619d);
        gVar.h("nickName", fVar.f427620e);
        jSONObject.put("gamecenterIdentifier", this.f322619b.f131104i);
        jSONObject.put("userData", gVar.toString());
        ArrayList arrayList = (ArrayList) f.f322625b;
        if (arrayList.contains(fVar.f427619d)) {
            arrayList.remove(fVar.f427619d);
            imageView.setVisibility(8);
            jSONObject.put("action", "del");
        } else {
            String username = fVar.f427619d;
            kotlin.jvm.internal.o.f(username, "username");
            arrayList.add(username);
            imageView.setVisibility(0);
            jSONObject.put("action", "add");
        }
        if (!f.f322627d) {
            bv2.j jVar = bv2.i.f18240a;
            GameAtSomeoneConfig gameAtSomeoneConfig = f.f322628e;
            if (gameAtSomeoneConfig != null) {
                jVar.b(gameAtSomeoneConfig.f131104i, jSONObject);
                return;
            } else {
                kotlin.jvm.internal.o.o("atSomeoneConfig");
                throw null;
            }
        }
        String str = z9.f182651c;
        Bundle bundle = new Bundle();
        GameAtSomeoneConfig gameAtSomeoneConfig2 = f.f322628e;
        if (gameAtSomeoneConfig2 == null) {
            kotlin.jvm.internal.o.o("atSomeoneConfig");
            throw null;
        }
        bundle.putString(TXLivePluginDef.ParamKey.CALL_MANAGER_ID_KEY, gameAtSomeoneConfig2.f131104i);
        bundle.putString("jsonData", jSONObject.toString());
        com.tencent.mm.ipcinvoker.d0.d(str, bundle, b.class, null);
    }
}

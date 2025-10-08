package sk0;

import android.content.Context;
import android.view.View;
import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.sdk.platformtools.a3;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import l23.s;
import nk0.x;
import oh5.f0;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class b extends q implements l {

    /* renamed from: d */
    public final /* synthetic */ l f356929d;

    /* renamed from: e */
    public final /* synthetic */ d f356930e;

    /* renamed from: f */
    public final /* synthetic */ JSONObject f356931f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(l lVar, d dVar, JSONObject jSONObject) {
        super(1);
        this.f356929d = lVar;
        this.f356930e = dVar;
        this.f356931f = jSONObject;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Context contextB;
        View view = (View) obj;
        l lVar = this.f356929d;
        if (view != null) {
            lVar.invoke(view);
        } else {
            d dVar = this.f356930e;
            s sVar = (s) dVar.f295323a;
            if (sVar == null || (contextB = sVar.B()) == null) {
                contextB = a3.f181960a;
            }
            Context context = contextB;
            o.d(context);
            MagicSclViewContainer magicSclViewContainer = new MagicSclViewContainer(context, null, 0, 6, null);
            JSONObject jSONObject = this.f356931f;
            int iU = dVar.u(jSONObject);
            magicSclViewContainer.f64675p = iU;
            x xVar = magicSclViewContainer.frameSet;
            if (xVar != null) {
                xVar.f312509p = iU;
            }
            String strOptString = jSONObject.optString("frameSetName");
            o.f(strOptString, "optString(...)");
            magicSclViewContainer.d(strOptString);
            lVar.invoke(magicSclViewContainer);
        }
        return f0.f319900a;
    }
}

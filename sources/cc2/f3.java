package cc2;

import android.view.View;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.fz1;

/* loaded from: classes.dex */
public final class f3 implements pp2.l9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fz1 f22238a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h3 f22239b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ View f22240c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fz1 f22241d;

    public f3(fz1 fz1Var, h3 h3Var, View view, fz1 fz1Var2) {
        this.f22238a = fz1Var;
        this.f22239b = h3Var;
        this.f22240c = view;
        this.f22241d = fz1Var2;
    }

    @Override // pp2.l9
    public boolean a(long j16, long j17, String str, Object obj, int i16) {
        Object objM311constructorimpl;
        com.tencent.mm.sdk.platformtools.m2.j("AnchorRecommendOption", "onDispatch: actionName=" + str + ", data=" + obj, null);
        if (kotlin.jvm.internal.o.b(str, "submitPickCity") && (obj instanceof JSONObject)) {
            fz1 fz1Var = this.f22238a;
            h3 h3Var = this.f22239b;
            View view = this.f22240c;
            fz1 fz1Var2 = this.f22241d;
            try {
                Result.Companion companion = Result.INSTANCE;
                JSONArray jSONArrayOptJSONArray = ((JSONObject) obj).optJSONArray("areas");
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                if (jSONArrayOptJSONArray != null) {
                    JSONArray jSONArray = jSONArrayOptJSONArray.length() > 0 ? jSONArrayOptJSONArray : null;
                    if (jSONArray != null) {
                        int length = jSONArray.length();
                        for (int i17 = 0; i17 < length; i17++) {
                            JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i17);
                            if (jSONObjectOptJSONObject != null) {
                                String string = jSONObjectOptJSONObject.getString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                                if (string == null) {
                                    string = "";
                                }
                                int iOptInt = jSONObjectOptJSONObject.optInt("adcode", 0);
                                arrayList.add(string);
                                arrayList2.add(Integer.valueOf(iOptInt));
                            }
                        }
                    }
                }
                ah0.v.V(new e3(fz1Var, arrayList, arrayList2, ((JSONObject) obj).optInt("cityCount", 0), h3Var, view, fz1Var2));
                objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
            if (thM314exceptionOrNullimpl != null) {
                com.tencent.mm.sdk.platformtools.m2.n("AnchorRecommendOption", thM314exceptionOrNullimpl, "onDispatch: parse json error", new Object[0]);
            }
        }
        return false;
    }
}

package v41;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.ay4;

/* loaded from: classes.dex */
public final class w implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ y f378280a;

    /* renamed from: b */
    public final /* synthetic */ kotlinx.coroutines.q f378281b;

    public w(y yVar, kotlinx.coroutines.q qVar) {
        this.f378280a = yVar;
        this.f378281b = qVar;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) {
        m2.j("Luggage.JsApiSelectGroupMembers", "requestCode:" + i16 + " resultCode: " + i17, null);
        if (i16 != this.f378280a.f378291g) {
            return false;
        }
        f51.d dVar = f51.f.f225949d;
        kotlinx.coroutines.q qVar = this.f378281b;
        if (i17 == -1) {
            if (intent == null) {
                m2.s("Luggage.JsApiSelectGroupMembers", "data is null, error", null);
                c cVar = new c(dVar);
                Result.Companion companion = Result.INSTANCE;
                qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(cVar)));
                return true;
            }
            try {
                ay4 ay4Var = new ay4();
                byte[] byteArrayExtra = intent.getByteArrayExtra("KSelectUserList");
                if (byteArrayExtra != null) {
                    ay4Var.parseFrom(byteArrayExtra);
                }
                JSONObject json = ay4Var.toJSON();
                JSONArray jSONArrayOptJSONArray = json.optJSONArray("dataList");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                LinkedList linkedList = new LinkedList();
                int length = jSONArrayOptJSONArray.length();
                for (int i18 = 0; i18 < length; i18++) {
                    linkedList.add(jSONArrayOptJSONArray.getJSONObject(i18).getString("userName"));
                }
                ((kotlinx.coroutines.r) qVar).r(linkedList, null);
                m2.j("Luggage.JsApiSelectGroupMembers", "contactListJson: " + json + " userNameList:" + linkedList.size(), null);
            } catch (Exception e16) {
                m2.s("Luggage.JsApiSelectGroupMembers", "selectGroupMembers fail e:" + e16, null);
                c cVar2 = new c(dVar);
                Result.Companion companion2 = Result.INSTANCE;
                qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(cVar2)));
            } catch (Throwable th6) {
                m2.s("Luggage.JsApiSelectGroupMembers", "selectGroupMembers fail e:" + th6, null);
                c cVar3 = new c(dVar);
                Result.Companion companion3 = Result.INSTANCE;
                qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(cVar3)));
            }
        } else if (i17 == 0 || i17 == 1) {
            c cVar4 = new c(f51.f.f225947b);
            Result.Companion companion4 = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(cVar4)));
        } else {
            c cVar5 = new c(dVar);
            Result.Companion companion5 = Result.INSTANCE;
            qVar.resumeWith(Result.m311constructorimpl(ResultKt.createFailure(cVar5)));
        }
        return true;
    }
}

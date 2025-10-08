package vt4;

import bv4.n0;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.emotion.EmojiInfo;
import dq.z0;
import java.util.ArrayList;
import mh4.k1;
import org.json.JSONArray;
import org.json.JSONObject;
import sb0.a3;
import tb0.a1;

/* loaded from: classes10.dex */
public final class f implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f386148d;

    public f(g gVar) {
        this.f386148d = gVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public final void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        g gVar = this.f386148d;
        ((a3) ((a1) n0.c(a1.class))).getClass();
        if ((n1Var instanceof k1) && i16 == 0 && i17 == 0) {
            ((a3) ((a1) n0.c(a1.class))).getClass();
            String str2 = ((k1) n1Var).f305190o.f406011d;
            boolean z16 = x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            ArrayList arrayList = new ArrayList();
            boolean zOptBoolean = false;
            try {
                JSONObject jSONObject = new JSONObject(str2);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("items");
                if (jSONArrayOptJSONArray == null) {
                    jSONArrayOptJSONArray = new JSONArray();
                }
                zOptBoolean = jSONObject.optBoolean("continueFlag", false);
                arrayList.addAll(g.b(gVar, jSONArrayOptJSONArray));
            } catch (Exception unused) {
            }
            m2.j("MicroMsg.SimilarEmoji", "get response success: " + arrayList.size(), null);
            a aVar = gVar.f386151f;
            aVar.getClass();
            ArrayList arrayList2 = aVar.f255292e;
            if (arrayList2.size() > 0 && ((dq.u0) ph5.n0.g0(arrayList2)).f215402a == 104) {
                arrayList2.remove(ph5.n0.g0(arrayList2));
            }
            arrayList2.addAll(arrayList);
            a aVar2 = gVar.f386151f;
            if (!zOptBoolean) {
                new EmojiInfo();
                aVar2.getClass();
                aVar2.v(aVar2.getItemCount(), new z0(101));
            }
            aVar2.notifyDataSetChanged();
        }
    }
}

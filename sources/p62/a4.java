package p62;

import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class a4 {

    /* renamed from: a */
    public static final a4 f324613a = new a4();

    public final void a(boolean z16, int i16, String songId) {
        kotlin.jvm.internal.o.g(songId, "songId");
        ArrayList arrayList = new ArrayList();
        arrayList.add(songId);
        b(z16, i16, arrayList);
    }

    public final void b(boolean z16, int i16, ArrayList songIdList) {
        kotlin.jvm.internal.o.g(songIdList, "songIdList");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", i16);
        jSONObject.put("music_id", songIdList);
        if (z16) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.C, jSONObject.toString(), null, 4, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC2;
            yc2.a1 a1Var = yc2.a1.f433727e;
            pp2.qa.wf(qaVar, 21L, jSONObject.toString(), null, 4, null);
        }
    }
}

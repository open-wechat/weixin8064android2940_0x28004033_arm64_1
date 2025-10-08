package com.tencent.mm.feature.finder.live;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import dz0.pa;
import dz0.w6;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.jp1;

/* loaded from: classes9.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v4 f63169d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderObject f63170e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f63171f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f63172g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Context f63173h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(v4 v4Var, FinderObject finderObject, int i16, String str, Context context) {
        super(0);
        this.f63169d = v4Var;
        this.f63170e = finderObject;
        this.f63171f = i16;
        this.f63172g = str;
        this.f63173h = context;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        FinderObjectDesc objectDesc;
        String description;
        String objectNonceId;
        String username;
        jp1 liveInfo;
        FinderObject finderObject = this.f63170e;
        jp1 liveInfo2 = finderObject != null ? finderObject.getLiveInfo() : null;
        v4 v4Var = this.f63169d;
        v4Var.cf(liveInfo2, false);
        String str = this.f63172g;
        int i16 = j42.k.h(str) ? 4 : 15;
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String str2 = "";
        String strR = wk5.i0.r(string, "-", "", false);
        StringBuilder sb6 = new StringBuilder();
        int i17 = this.f63171f;
        sb6.append(i17);
        sb6.append('-');
        sb6.append(i16);
        sb6.append("-65-");
        sb6.append(strR);
        String string2 = sb6.toString();
        ((yc2.h0) bv4.n0.c(yc2.h0.class)).Fd(str);
        long id6 = finderObject != null ? finderObject.getId() : 0L;
        String pageType = String.valueOf(i17);
        int i18 = v4Var.Zd(finderObject != null ? finderObject.getLiveInfo() : null) ? 1 : 2;
        kotlin.jvm.internal.o.g(pageType, "pageType");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("object_id", ah0.v.t(id6));
        jSONObject.put("page_type", pageType);
        jSONObject.put("object_type", i18);
        jSONObject.put("page_sub_type", 0);
        qa qaVar = (qa) bv4.n0.c(qa.class);
        yc2.f3[] f3VarArr = yc2.f3.f433863d;
        String string3 = jSONObject.toString();
        kotlin.jvm.internal.o.f(string3, "toString(...)");
        ((yc2.h0) qaVar).sd("watch_live_record", string3);
        zb5.i0 i0Var = (zb5.i0) bv4.n0.c(zb5.i0.class);
        ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
        Intent intentB = v52.p3.f378610a.b(null, String.valueOf(i17), 0);
        Context context = this.f63173h;
        long id7 = finderObject != null ? finderObject.getId() : 0L;
        long j16 = (finderObject == null || (liveInfo = finderObject.getLiveInfo()) == null) ? 0L : liveInfo.getLong(0);
        String str3 = (finderObject == null || (username = finderObject.getUsername()) == null) ? "" : username;
        String str4 = (finderObject == null || (objectNonceId = finderObject.getObjectNonceId()) == null) ? "" : objectNonceId;
        pa paVar = (pa) bv4.n0.c(pa.class);
        if (finderObject != null && (objectDesc = finderObject.getObjectDesc()) != null && (description = objectDesc.getDescription()) != null) {
            str2 = description;
        }
        ((v52.y4) i0Var).aa(intentB, context, id7, j16, str3, str4, ((dz0.d2) paVar).lc(str2), string2, ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Te());
        return oh5.f0.f319900a;
    }
}

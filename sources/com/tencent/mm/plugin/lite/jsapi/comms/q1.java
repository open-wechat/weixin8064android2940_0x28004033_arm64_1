package com.tencent.mm.plugin.lite.jsapi.comms;

import java.util.List;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final class q1 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f135149d;

    /* renamed from: e */
    public int f135150e;

    /* renamed from: f */
    public int f135151f;

    /* renamed from: g */
    public final /* synthetic */ JSONArray f135152g;

    /* renamed from: h */
    public final /* synthetic */ Integer f135153h;

    /* renamed from: i */
    public final /* synthetic */ r1 f135154i;

    /* renamed from: m */
    public final /* synthetic */ int f135155m;

    /* renamed from: n */
    public final /* synthetic */ List f135156n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(JSONArray jSONArray, Integer num, r1 r1Var, int i16, List list, Continuation continuation) {
        super(2, continuation);
        this.f135152g = jSONArray;
        this.f135153h = num;
        this.f135154i = r1Var;
        this.f135155m = i16;
        this.f135156n = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q1(this.f135152g, this.f135153h, this.f135154i, this.f135155m, this.f135156n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x00e1 A[Catch: Exception -> 0x009d, TRY_LEAVE, TryCatch #0 {Exception -> 0x009d, blocks: (B:113:0x00de, B:79:0x0037, B:81:0x003e, B:83:0x0047, B:85:0x004d, B:87:0x0056, B:89:0x005c, B:93:0x0069, B:99:0x007a, B:104:0x009f, B:106:0x00b2, B:108:0x00b8, B:110:0x00c2, B:109:0x00bd, B:114:0x00e1), top: B:121:0x00de }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0037 A[Catch: Exception -> 0x009d, TRY_ENTER, TryCatch #0 {Exception -> 0x009d, blocks: (B:113:0x00de, B:79:0x0037, B:81:0x003e, B:83:0x0047, B:85:0x004d, B:87:0x0056, B:89:0x005c, B:93:0x0069, B:99:0x007a, B:104:0x009f, B:106:0x00b2, B:108:0x00b8, B:110:0x00c2, B:109:0x00bd, B:114:0x00e1), top: B:121:0x00de }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x009a -> B:121:0x00de). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:111:0x00db -> B:121:0x00de). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:92:0x0067 -> B:121:0x00de). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:97:0x0076 -> B:121:0x00de). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.lite.jsapi.comms.q1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

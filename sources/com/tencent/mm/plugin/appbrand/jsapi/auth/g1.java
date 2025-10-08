package com.tencent.mm.plugin.appbrand.jsapi.auth;

import java.util.List;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class g1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f75079d;

    /* renamed from: e, reason: collision with root package name */
    public Object f75080e;

    /* renamed from: f, reason: collision with root package name */
    public Object f75081f;

    /* renamed from: g, reason: collision with root package name */
    public Object f75082g;

    /* renamed from: h, reason: collision with root package name */
    public Object f75083h;

    /* renamed from: i, reason: collision with root package name */
    public Object f75084i;

    /* renamed from: m, reason: collision with root package name */
    public Object f75085m;

    /* renamed from: n, reason: collision with root package name */
    public Object f75086n;

    /* renamed from: o, reason: collision with root package name */
    public int f75087o;

    /* renamed from: p, reason: collision with root package name */
    public int f75088p;

    /* renamed from: q, reason: collision with root package name */
    public int f75089q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f75090r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ int f75091s;

    /* renamed from: t, reason: collision with root package name */
    public final /* synthetic */ o1 f75092t;

    /* renamed from: u, reason: collision with root package name */
    public final /* synthetic */ JSONObject f75093u;

    /* renamed from: v, reason: collision with root package name */
    public final /* synthetic */ o f75094v;

    /* renamed from: w, reason: collision with root package name */
    public final /* synthetic */ List f75095w;

    /* renamed from: x, reason: collision with root package name */
    public final /* synthetic */ JSONObject f75096x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(com.tencent.mm.plugin.appbrand.y yVar, int i16, o1 o1Var, JSONObject jSONObject, o oVar, List list, JSONObject jSONObject2, Continuation continuation) {
        super(2, continuation);
        this.f75090r = yVar;
        this.f75091s = i16;
        this.f75092t = o1Var;
        this.f75093u = jSONObject;
        this.f75094v = oVar;
        this.f75095w = list;
        this.f75096x = jSONObject2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g1(this.f75090r, this.f75091s, this.f75092t, this.f75093u, this.f75094v, this.f75095w, this.f75096x, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0332 A[Catch: all -> 0x0411, p -> 0x0418, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x0411, blocks: (B:116:0x0312, B:125:0x0332, B:127:0x0338, B:99:0x0264, B:106:0x0290, B:108:0x02d3), top: B:315:0x0264 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0461 A[Catch: all -> 0x04d4, TryCatch #13 {all -> 0x04d4, blocks: (B:187:0x0438, B:189:0x0461, B:191:0x0467, B:193:0x0472, B:195:0x0478, B:199:0x0482, B:201:0x049b, B:204:0x04a2, B:200:0x048f, B:205:0x04af, B:154:0x03b0, B:156:0x03b4, B:158:0x03ba, B:164:0x03c8, B:166:0x03e1, B:169:0x03e9, B:165:0x03d5, B:170:0x03fc, B:148:0x0399), top: B:304:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x04c1  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x05f2 A[Catch: all -> 0x0687, TryCatch #5 {all -> 0x0687, blocks: (B:209:0x04cb, B:221:0x04e1, B:223:0x04e7, B:227:0x04fc, B:229:0x0508, B:232:0x0512, B:234:0x0518, B:238:0x0522, B:240:0x053b, B:243:0x0542, B:239:0x052f, B:244:0x0550, B:246:0x0554, B:247:0x0564, B:230:0x050e, B:269:0x05c9, B:271:0x05f2, B:273:0x05f8, B:275:0x060b, B:278:0x0615, B:280:0x061b, B:284:0x0625, B:286:0x063e, B:289:0x0645, B:285:0x0632, B:290:0x064e, B:292:0x0652, B:293:0x0662, B:276:0x0611, B:294:0x0672), top: B:304:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0672 A[Catch: all -> 0x0687, TRY_LEAVE, TryCatch #5 {all -> 0x0687, blocks: (B:209:0x04cb, B:221:0x04e1, B:223:0x04e7, B:227:0x04fc, B:229:0x0508, B:232:0x0512, B:234:0x0518, B:238:0x0522, B:240:0x053b, B:243:0x0542, B:239:0x052f, B:244:0x0550, B:246:0x0554, B:247:0x0564, B:230:0x050e, B:269:0x05c9, B:271:0x05f2, B:273:0x05f8, B:275:0x060b, B:278:0x0615, B:280:0x061b, B:284:0x0625, B:286:0x063e, B:289:0x0645, B:285:0x0632, B:290:0x064e, B:292:0x0652, B:293:0x0662, B:276:0x0611, B:294:0x0672), top: B:304:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0683  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0318 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0264 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x023a A[Catch: all -> 0x05bb, TRY_LEAVE, TryCatch #19 {all -> 0x05bb, blocks: (B:15:0x0051, B:137:0x0366, B:20:0x007b, B:118:0x0318, B:129:0x033c, B:131:0x0344, B:133:0x0348, B:25:0x00b4, B:101:0x0279, B:110:0x02f9, B:26:0x00c7, B:73:0x01e2, B:80:0x01fb, B:82:0x0201, B:90:0x0215, B:89:0x0211, B:92:0x0228, B:93:0x023a, B:29:0x00e6, B:49:0x017a, B:50:0x017c, B:52:0x0180, B:56:0x0191, B:58:0x0199, B:60:0x019d, B:66:0x01aa, B:70:0x01c7, B:32:0x00f8, B:34:0x0101, B:36:0x0105, B:38:0x0109, B:40:0x0143, B:41:0x0147, B:43:0x014e, B:44:0x0151, B:46:0x0174), top: B:304:0x002f }] */
    /* JADX WARN: Type inference failed for: r0v7, types: [wq4.ds3] */
    /* JADX WARN: Type inference failed for: r10v0, types: [f51.d] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v14, types: [java.lang.Class, java.lang.Class<wq4.ds3>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v28 */
    /* JADX WARN: Type inference failed for: r10v32, types: [com.tencent.mm.plugin.appbrand.jsapi.auth.o1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r11v32 */
    /* JADX WARN: Type inference failed for: r11v40 */
    /* JADX WARN: Type inference failed for: r11v45 */
    /* JADX WARN: Type inference failed for: r11v47, types: [com.tencent.mm.plugin.appbrand.jsapi.auth.n0] */
    /* JADX WARN: Type inference failed for: r11v49 */
    /* JADX WARN: Type inference failed for: r11v57 */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v5, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v3, types: [kotlinx.coroutines.q, kotlinx.coroutines.r] */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v5, types: [com.tencent.mm.plugin.appbrand.jsapi.auth.o] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r4v22, types: [e65.q] */
    /* JADX WARN: Type inference failed for: r4v26, types: [wq4.ds3] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.tencent.mm.plugin.appbrand.jsapi.auth.r] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v9, types: [com.tencent.mm.plugin.appbrand.jsapi.auth.q, e65.e] */
    /* JADX WARN: Type inference failed for: r8v13, types: [com.tencent.mm.plugin.appbrand.y, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [com.tencent.mm.plugin.appbrand.jsapi.l] */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27 */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r40) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1678
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.auth.g1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

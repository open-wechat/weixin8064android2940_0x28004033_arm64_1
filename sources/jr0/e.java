package jr0;

import com.tencent.maas.camerafun.MJAIGCParams;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f282527d;

    /* renamed from: e */
    public int f282528e;

    /* renamed from: f */
    public long f282529f;

    /* renamed from: g */
    public Object f282530g;

    /* renamed from: h */
    public int f282531h;

    /* renamed from: i */
    public final /* synthetic */ z7 f282532i;

    /* renamed from: m */
    public final /* synthetic */ MJAIGCParams f282533m;

    /* renamed from: n */
    public final /* synthetic */ m f282534n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(z7 z7Var, MJAIGCParams mJAIGCParams, m mVar, Continuation continuation) {
        super(2, continuation);
        this.f282532i = z7Var;
        this.f282533m = mJAIGCParams;
        this.f282534n = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e(this.f282532i, this.f282533m, this.f282534n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:120|122|(1:223)|(1:(1:(5:126|217|(1:220)|221|222)(2:127|128))(3:129|130|131))(21:134|230|135|(2:137|138)(2:139|140)|234|141|142|236|143|144|224|145|226|146|(1:148)(1:149)|150|(1:152)(1:153)|154|(1:156)(1:157)|158|(1:160))|161|162|163|164|165|228|166|167|232|168|238|169|(1:171)(1:172)|173|221|222|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x01a2, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x01a3, code lost:
    
        r2 = r4;
        r8 = r13;
        r18 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x01a6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x01a8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x01a9, code lost:
    
        r6 = r15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0058: MOVE (r7 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY]), block:B:133:0x0050 */
    /* JADX WARN: Removed duplicated region for block: B:196:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02b2 A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r0v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v22 */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 709
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

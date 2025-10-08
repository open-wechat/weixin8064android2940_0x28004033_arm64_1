package l72;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class i extends vh5.l implements p {

    /* renamed from: d */
    public Object f296370d;

    /* renamed from: e */
    public Object f296371e;

    /* renamed from: f */
    public Object f296372f;

    /* renamed from: g */
    public Object f296373g;

    /* renamed from: h */
    public int f296374h;

    /* renamed from: i */
    public final /* synthetic */ k f296375i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(k kVar, Continuation continuation) {
        super(2, continuation);
        this.f296375i = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f296375i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:(1:186)|165|166|190|167|(1:169)(5:170|177|183|117|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x01c6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x01ca, code lost:
    
        r4 = r0;
        r0 = r11;
        r11 = r10;
        r10 = r9;
        r9 = r13;
     */
    /* JADX WARN: Path cross not found for [B:133:0x00f4, B:125:0x00e1], limit reached: 95 */
    /* JADX WARN: Path cross not found for [B:136:0x00fb, B:142:0x0111], limit reached: 95 */
    /* JADX WARN: Path cross not found for [B:142:0x0111, B:136:0x00fb], limit reached: 95 */
    /* JADX WARN: Removed duplicated region for block: B:119:0x00be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x01a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:177:0x01f9 -> B:183:0x021a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:181:0x0212 -> B:182:0x0213). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 561
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l72.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

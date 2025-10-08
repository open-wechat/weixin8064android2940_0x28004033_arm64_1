package av;

import android.content.Context;
import android.content.Intent;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class p1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f9459d;

    /* renamed from: e, reason: collision with root package name */
    public int f9460e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f9461f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Intent f9462g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a2 f9463h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f9464i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(long j16, Intent intent, a2 a2Var, Context context, Continuation continuation) {
        super(2, continuation);
        this.f9461f = j16;
        this.f9462g = intent;
        this.f9463h = a2Var;
        this.f9464i = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p1(this.f9461f, this.f9462g, this.f9463h, this.f9464i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0619  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x063e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x06d8  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x06ff  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0701  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x074b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x07ff  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0808  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x081a  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x089e  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x08df  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x08e1  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x08f5  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0940  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x097b  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0992  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x09ce  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x09d5  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0a44  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0b3c  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0b47  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0b82  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0b89  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0bb2  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0bc1  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0186 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0472  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0507  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0545  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0600 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0605  */
    /* JADX WARN: Type inference failed for: r0v67, types: [java.util.Map] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r56) throws java.lang.IllegalAccessException, java.lang.InstantiationException {
        /*
            Method dump skipped, instructions count: 3032
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: av.p1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

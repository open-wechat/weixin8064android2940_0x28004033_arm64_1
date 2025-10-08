package s72;

import android.view.View;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class w4 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f353440d;

    /* renamed from: e */
    public Object f353441e;

    /* renamed from: f */
    public Object f353442f;

    /* renamed from: g */
    public Object f353443g;

    /* renamed from: h */
    public int f353444h;

    /* renamed from: i */
    public int f353445i;

    /* renamed from: m */
    public final /* synthetic */ View f353446m;

    /* renamed from: n */
    public final /* synthetic */ x4 f353447n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w4(View view, x4 x4Var, Continuation continuation) {
        super(2, continuation);
        this.f353446m = view;
        this.f353447n = x4Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w4(this.f353446m, this.f353447n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:182:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x01b0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x034f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x036e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0390 A[RETURN] */
    /* JADX WARN: Type inference failed for: r13v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r2v18, types: [int] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 934
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.w4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

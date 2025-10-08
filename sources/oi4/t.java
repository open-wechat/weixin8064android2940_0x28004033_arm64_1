package oi4;

import com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI;
import java.io.UnsupportedEncodingException;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ String f320057d;

    /* renamed from: e */
    public final /* synthetic */ MMFTSImageRecognitionUI f320058e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(String str, MMFTSImageRecognitionUI mMFTSImageRecognitionUI, Continuation continuation) {
        super(2, continuation);
        this.f320057d = str;
        this.f320058e = mMFTSImageRecognitionUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f320057d, this.f320058e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws UnsupportedEncodingException {
        t tVar = (t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        tVar.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0017  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) throws java.io.UnsupportedEncodingException {
        /*
            r5 = this;
            uh5.a r0 = uh5.a.f373049d
            kotlin.ResultKt.throwOnFailure(r6)
            java.lang.String r6 = r5.f320057d
            r0 = 0
            if (r6 == 0) goto L17
            int r1 = r6.length()
            r2 = 1
            if (r1 <= 0) goto L13
            r1 = r2
            goto L14
        L13:
            r1 = r0
        L14:
            if (r1 != r2) goto L17
            goto L18
        L17:
            r2 = r0
        L18:
            r1 = 0
            com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI r3 = r5.f320058e
            if (r2 == 0) goto L7f
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "upload done url="
            r2.<init>(r4)
            r2.append(r6)
            java.lang.String r2 = r2.toString()
            java.lang.String r4 = "MicroMsg.MMFTSImageRecognitionUI"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r1)
            oh5.g r1 = r3.f171633r
            oh5.n r1 = (oh5.n) r1
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L42
            r0 = 3
        L42:
            java.lang.String r1 = "url"
            kotlin.jvm.internal.o.g(r6, r1)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            oh5.l r2 = new oh5.l
            java.lang.String r4 = "dataType"
            r2.<init>(r4, r0)
            oh5.l r0 = new oh5.l
            r0.<init>(r1, r6)
            oh5.l[] r6 = new oh5.l[]{r2, r0}
            java.util.Map r6 = ph5.c1.j(r6)
            org.json.JSONObject r6 = yh.l0.a(r6)
            java.lang.String r6 = java.lang.String.valueOf(r6)
            oh5.l r0 = new oh5.l
            java.lang.String r1 = "imageInfo"
            r0.<init>(r1, r6)
            java.util.Map r6 = ph5.b1.d(r0)
            org.json.JSONObject r6 = yh.l0.a(r6)
            java.lang.String r6 = java.lang.String.valueOf(r6)
            com.tencent.mm.plugin.websearch.ui.MMFTSImageRecognitionUI.N6(r3, r6)
            goto L92
        L7f:
            androidx.appcompat.app.AppCompatActivity r6 = r3.getContext()
            r2 = 2131768779(0x7f1035cb, float:1.9168814E38)
            java.lang.String r6 = r6.getString(r2)
            oi4.s r2 = new oi4.s
            r2.<init>(r3)
            tw4.e1.F(r3, r6, r1, r0, r2)
        L92:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oi4.t.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}

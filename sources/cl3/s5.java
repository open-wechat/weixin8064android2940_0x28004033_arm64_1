package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerUploadTestUI;
import com.tencent.mm.storage.i8;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.kc;

/* loaded from: classes7.dex */
public final class s5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f24954d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f24955e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f24956f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f24957g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f24958h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ RepairerUploadTestUI f24959i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(String str, long j16, String str2, String str3, RepairerUploadTestUI repairerUploadTestUI, Continuation continuation) {
        super(2, continuation);
        this.f24955e = str;
        this.f24956f = j16;
        this.f24957g = str2;
        this.f24958h = str3;
        this.f24959i = repairerUploadTestUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s5(this.f24955e, this.f24956f, this.f24957g, this.f24958h, this.f24959i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objP3;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f24954d;
        RepairerUploadTestUI repairerUploadTestUI = this.f24959i;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o30.r rVar = (o30.r) ((qr.x0) bv4.n0.c(qr.x0.class));
            String str = this.f24955e;
            long j16 = this.f24956f;
            l30.a aVarNa = rVar.Na(str, j16);
            String strB = hu0.x1.b("upimgjpg", kc.c(), str, j16 + "_0_0");
            i8 i8VarN = sn0.g0.U0.n(this.f24957g, j16);
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            com.tencent.mm.modelimage.e0 e0VarV2 = com.tencent.mm.modelimage.c2.ya().v2(i8VarN);
            String str2 = this.f24958h;
            String str3 = this.f24957g;
            String str4 = this.f24955e;
            kotlin.jvm.internal.o.d(strB);
            l30.g gVar = new l30.g(null, str2, str3, str4, strB, e0VarV2.f66883h, new d30.o0(), 1, null);
            gVar.f295495j = new WeakReference(aVarNa);
            repairerUploadTestUI.runOnUiThread(new p5(repairerUploadTestUI));
            qr.x0 x0Var = (qr.x0) bv4.n0.c(qr.x0.class);
            this.f24954d = 1;
            ((o30.r) x0Var).getClass();
            objP3 = y30.m.f428938f.a().P3(gVar, this);
            if (objP3 == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objP3 = obj;
        }
        l30.h hVar = (l30.h) objP3;
        if (hVar.f295498a == l30.i.f295503d) {
            repairerUploadTestUI.runOnUiThread(new q5(repairerUploadTestUI));
            try {
                String str5 = String.format("msg_img_upload_xml_" + kc.c() + ".txt", Arrays.copyOf(new Object[0], 0));
                kotlin.jvm.internal.o.f(str5, "format(...)");
                qr.b1 b1Var = (qr.b1) bv4.n0.c(qr.b1.class);
                byte[] bytes = hVar.f295499b.toXml().getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                ((l80.h) b1Var).Fa(str5, bytes, true);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n(repairerUploadTestUI.e, e16, "record_attach_upload_xml", new Object[0]);
            }
        } else {
            repairerUploadTestUI.runOnUiThread(new r5(repairerUploadTestUI));
        }
        return oh5.f0.f319900a;
    }
}

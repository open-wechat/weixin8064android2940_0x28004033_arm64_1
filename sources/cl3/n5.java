package cl3;

import com.tencent.mm.plugin.repairer.ui.RepairerUploadTestUI;
import java.util.Arrays;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.kc;

/* loaded from: classes7.dex */
public final class n5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f24901d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f24902e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f24903f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RepairerUploadTestUI f24904g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n5(long j16, String str, RepairerUploadTestUI repairerUploadTestUI, Continuation continuation) {
        super(2, continuation);
        this.f24902e = j16;
        this.f24903f = str;
        this.f24904g = repairerUploadTestUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n5(this.f24902e, this.f24903f, this.f24904g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f24901d;
        RepairerUploadTestUI repairerUploadTestUI = this.f24904g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c80.b bVar = new c80.b();
            bVar.f20634b = 0L;
            bVar.f20635c = this.f24902e;
            bVar.f20636d = "ForwardUsername";
            bVar.f20638f = "ForwardUsername";
            String str = this.f24903f;
            kotlin.jvm.internal.o.g(str, "<set-?>");
            bVar.f20637e = str;
            bVar.f20640h = false;
            ((mh3.z) ((a80.k) bv4.n0.c(a80.k.class))).getClass();
            bVar.f20639g = new oh3.g0();
            repairerUploadTestUI.runOnUiThread(new k5(repairerUploadTestUI));
            a80.k kVar = (a80.k) bv4.n0.c(a80.k.class);
            this.f24901d = 1;
            obj = ((mh3.z) kVar).Pa(bVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        c80.c cVar = (c80.c) obj;
        repairerUploadTestUI.runOnUiThread(new l5(repairerUploadTestUI));
        if (cVar.f20642a == c80.d.f20644d) {
            try {
                String str2 = String.format("record_attach_upload_xml_" + kc.c() + ".txt", Arrays.copyOf(new Object[0], 0));
                kotlin.jvm.internal.o.f(str2, "format(...)");
                qr.b1 b1Var = (qr.b1) bv4.n0.c(qr.b1.class);
                byte[] bytes = cVar.f20643b.getBytes(wk5.c.f393260a);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                ((l80.h) b1Var).Fa(str2, bytes, true);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n(repairerUploadTestUI.e, e16, "record_attach_upload_xml", new Object[0]);
            }
        } else {
            repairerUploadTestUI.runOnUiThread(new m5(repairerUploadTestUI));
        }
        return oh5.f0.f319900a;
    }
}

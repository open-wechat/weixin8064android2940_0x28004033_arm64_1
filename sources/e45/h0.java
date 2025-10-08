package e45;

import b45.u5;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.chatting.dc;
import com.tencent.wework.api.IWWAPI;
import java.nio.charset.Charset;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.kc;
import p53.s1;
import wq4.uv2;

/* loaded from: classes7.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f218523d;

    /* renamed from: e */
    public final /* synthetic */ String f218524e;

    /* renamed from: f */
    public final /* synthetic */ boolean f218525f;

    /* renamed from: g */
    public final /* synthetic */ long f218526g;

    /* renamed from: h */
    public final /* synthetic */ String f218527h;

    /* renamed from: i */
    public final /* synthetic */ n0 f218528i;

    /* renamed from: m */
    public final /* synthetic */ IWWAPI.WWAppType f218529m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(String str, boolean z16, long j16, String str2, n0 n0Var, IWWAPI.WWAppType wWAppType, Continuation continuation) {
        super(2, continuation);
        this.f218524e = str;
        this.f218525f = z16;
        this.f218526g = j16;
        this.f218527h = str2;
        this.f218528i = n0Var;
        this.f218529m = wWAppType;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f218524e, this.f218525f, this.f218526g, this.f218527h, this.f218528i, this.f218529m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f218523d;
        n0 n0Var = this.f218528i;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            c80.b bVar = new c80.b();
            String str = this.f218524e;
            kotlin.jvm.internal.o.g(str, "<set-?>");
            bVar.f20637e = str;
            boolean z16 = this.f218525f;
            bVar.f20640h = z16;
            if (!z16) {
                bVar.f20635c = this.f218526g;
                bVar.f20636d = this.f218527h;
            }
            ((mh3.z) ((a80.k) bv4.n0.c(a80.k.class))).getClass();
            bVar.f20639g = new oh3.g0();
            s65.a1.f(new e0(n0Var));
            a80.k kVar = (a80.k) bv4.n0.c(a80.k.class);
            this.f218523d = 1;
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
        s65.a1.f(new f0(n0Var));
        if (cVar.f20642a == c80.d.f20644d) {
            try {
                uv2 uv2Var = new uv2();
                uv2Var.f412001d = String.valueOf(kc.c());
                uv2Var.f412002e = 49;
                String str2 = cVar.f20643b;
                Charset charsetForName = Charset.forName(rv.f32703b);
                kotlin.jvm.internal.o.f(charsetForName, "forName(...)");
                byte[] bytes = str2.getBytes(charsetForName);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                uv2Var.f412003f = new com.tencent.mm.protobuf.g(bytes, 0, bytes.length);
                ArrayList arrayList = new ArrayList();
                arrayList.add(uv2Var);
                ((u5) s1.a()).aa(n0Var.getActivity(), dc.c(this.f218529m), arrayList, new g0(n0Var));
            } catch (Exception e16) {
                n0Var.K3();
                m2.n("MicroMsg.ForwardNoteToWeWorkUIC", e16, "record_attach_upload_xml", new Object[0]);
            }
        } else {
            n0Var.K3();
        }
        return oh5.f0.f319900a;
    }
}

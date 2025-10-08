package cl3;

import android.text.Editable;
import com.tencent.mm.plugin.repairer.ui.RepairerUploadTestUI;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.widget.MMEditText;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class w5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f24997d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMEditText f24998e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMEditText f24999f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ RepairerUploadTestUI f25000g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5(MMEditText mMEditText, MMEditText mMEditText2, RepairerUploadTestUI repairerUploadTestUI, Continuation continuation) {
        super(2, continuation);
        this.f24998e = mMEditText;
        this.f24999f = mMEditText2;
        this.f25000g = repairerUploadTestUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w5(this.f24998e, this.f24999f, this.f25000g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        String string;
        String strBa;
        Object objO3;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f24997d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MMEditText mMEditText = this.f24998e;
            Editable text = mMEditText.getText();
            long j16 = !(text == null || wk5.n0.K(text)) ? Long.parseLong(mMEditText.getText().toString()) : 0L;
            Editable text2 = this.f24999f.getText();
            if (text2 == null || (string = text2.toString()) == null) {
                string = "";
            }
            if (j16 != 0) {
                i8 i8VarN = sn0.g0.U0.n(string, j16);
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                com.tencent.mm.modelimage.e0 e0VarD2 = com.tencent.mm.modelimage.c2.ya().D2(i8VarN != null ? i8VarN.V0() : null, i8VarN != null ? i8VarN.getMsgId() : 0L);
                if (e0VarD2.j()) {
                    ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                    strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8VarN, v55.w.f378982g, com.tencent.mm.modelimage.c2.ya().i2(new Long(e0VarD2.f66894s)).f66880e, "", "");
                } else {
                    strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8VarN, v55.t.f378974a.d(false), e0VarD2.f66880e, "", "");
                }
                String str = strBa;
                String strS = nt0.w1.s();
                String str2 = strS == null ? "" : strS;
                String strV0 = i8VarN != null ? i8VarN.V0() : null;
                k30.g gVar = new k30.g(str, 1, str2, strV0 == null ? "" : strV0, new d30.o0());
                qr.x0 x0Var = (qr.x0) bv4.n0.c(qr.x0.class);
                this.f24997d = 1;
                ((o30.r) x0Var).getClass();
                objO3 = x30.r.f419768f.a().O3(gVar, this);
                if (objO3 == aVar) {
                    return aVar;
                }
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        objO3 = obj;
        k30.i iVar = ((k30.h) objO3).f285962a;
        k30.i iVar2 = k30.i.f285966d;
        RepairerUploadTestUI repairerUploadTestUI = this.f25000g;
        if (iVar == iVar2) {
            repairerUploadTestUI.runOnUiThread(new u5(repairerUploadTestUI));
        } else {
            repairerUploadTestUI.runOnUiThread(new v5(repairerUploadTestUI));
        }
        return oh5.f0.f319900a;
    }
}

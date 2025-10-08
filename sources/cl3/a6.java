package cl3;

import android.text.Editable;
import com.tencent.mm.plugin.repairer.ui.RepairerUploadTestUI;
import com.tencent.mm.ui.widget.MMEditText;
import java.lang.ref.WeakReference;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import nt0.u6;

/* loaded from: classes7.dex */
public final class a6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f24752d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMEditText f24753e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f24754f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f24755g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f24756h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ RepairerUploadTestUI f24757i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(MMEditText mMEditText, String str, String str2, String str3, RepairerUploadTestUI repairerUploadTestUI, Continuation continuation) {
        super(2, continuation);
        this.f24753e = mMEditText;
        this.f24754f = str;
        this.f24755g = str2;
        this.f24756h = str3;
        this.f24757i = repairerUploadTestUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a6(this.f24753e, this.f24754f, this.f24755g, this.f24756h, this.f24757i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        ym4.h hVar;
        bn4.b bVarM;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f24752d;
        RepairerUploadTestUI repairerUploadTestUI = this.f24757i;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            MMEditText mMEditText = this.f24753e;
            Editable text = mMEditText.getText();
            long j16 = !(text == null || wk5.n0.K(text)) ? Long.parseLong(mMEditText.getText().toString()) : 0L;
            u6 u6Var = new u6();
            u6Var.f314487b = j16;
            u6Var.f314488c = this.f24754f;
            qn4.c cVar = new qn4.c();
            cVar.fromXml(this.f24755g);
            if (gs.a.b(cVar) == null) {
                cVar.r(new bn4.b());
            }
            bn4.b bVarM2 = cVar.m();
            if ((bVarM2 != null ? (bn4.a) bVarM2.getCustom(bVarM2.f17155e + 8) : null) == null && (bVarM = cVar.m()) != null) {
                bVarM.set(bVarM.f17155e + 8, new bn4.a());
            }
            ys.l lVar = new ys.l();
            lVar.f439039a = u6Var;
            bn4.b bVarM3 = cVar.m();
            if (bVarM3 != null && (hVar = (ym4.h) bVarM3.getCustom(bVarM3.f17155e + 22)) != null) {
                lVar.f439042d = hVar.k();
                lVar.f439041c = hVar.m();
                lVar.f439040b = hVar.o();
            }
            String strS = nt0.w1.s();
            if (strS == null) {
                strS = "";
            }
            ys.p pVar = new ys.p(strS, this.f24756h, cVar, new WeakReference(repairerUploadTestUI.g), lVar);
            hs.y yVar = (hs.y) bv4.n0.c(hs.y.class);
            this.f24752d = 1;
            ((gs.e) yVar).getClass();
            gs.e eVar = (gs.e) bv4.n0.c(gs.e.class);
            kotlin.jvm.internal.o.d(eVar);
            if (!ug0.g.class.isAssignableFrom(ys.o.class)) {
                throw new IllegalArgumentException(gs.e.class.getName().concat(" must extends FeatureServiceComponent"));
            }
            androidx.lifecycle.c1 c1VarA = new androidx.lifecycle.j1(eVar.getViewModel(), new ug0.e(eVar)).a(ys.o.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            obj = ((ys.o) ((ug0.g) c1VarA)).I3(pVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ys.q qVar = (ys.q) obj;
        com.tencent.mm.sdk.platformtools.m2.j(repairerUploadTestUI.e, "send app msg result:" + qVar.f439060a, null);
        if (qVar.f439060a == ys.r.f439061d) {
            repairerUploadTestUI.runOnUiThread(new y5(repairerUploadTestUI));
        } else {
            repairerUploadTestUI.runOnUiThread(new z5(repairerUploadTestUI));
        }
        return oh5.f0.f319900a;
    }
}

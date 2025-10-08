package kb2;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import tw4.u7;

/* loaded from: classes.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f288115d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s f288116e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(m82.h hVar, Continuation continuation, s sVar) {
        super(2, continuation);
        this.f288115d = hVar;
        this.f288116e = sVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l(this.f288115d, continuation, this.f288116e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        l lVar = (l) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        lVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ch0.j jVar = ((m82.a) ((m82.b) this.f288115d).f303333b).f303331a;
        if (jVar != null) {
            StringBuilder sb6 = new StringBuilder("requestApplyMicIntercom fail code: ");
            int i16 = jVar.f23798f;
            sb6.append(i16);
            sb6.append(" msg: ");
            String string = jVar.f23799g;
            sb6.append(string);
            m2.j("FinderLiveMicIntercomBo", sb6.toString(), null);
            s sVar = this.f288116e;
            Context context = sVar.f3734d.getContext();
            switch (i16) {
                case -200018:
                    if (x8.K0(string)) {
                        string = context.getResources().getString(R.string.dvb);
                    }
                    r1 r1Var = new r1(context);
                    r1Var.n(context.getResources().getString(R.string.f46425vi));
                    r1Var.g(string);
                    r1Var.o();
                    break;
                case -200017:
                case -200010:
                    if (x8.K0(string)) {
                        string = sVar.f3734d.getContext().getResources().getString(R.string.dve);
                    }
                    r1 r1Var2 = new r1(sVar.f3734d.getContext());
                    r1Var2.n(sVar.f3734d.getContext().getResources().getString(R.string.f46425vi));
                    r1Var2.g(string);
                    r1Var2.o();
                    break;
                case -200009:
                    if (x8.K0(string)) {
                        string = context.getResources().getString(R.string.dvc);
                    }
                    r1 r1Var3 = new r1(context);
                    r1Var3.n(context.getResources().getString(R.string.f46425vi));
                    r1Var3.g(string);
                    r1Var3.o();
                    break;
                default:
                    if (!(string == null || string.length() == 0)) {
                        u7.g(sVar.f3734d.getContext(), string);
                        break;
                    } else {
                        u7.g(sVar.f3734d.getContext(), "\u64cd\u4f5c\u5931\u8d25: " + i16);
                        break;
                    }
                    break;
            }
        }
        return f0.f319900a;
    }
}

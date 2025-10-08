package va2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import ph5.n0;
import tw4.u7;

/* loaded from: classes3.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f380546d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p f380547e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f380548f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(m82.h hVar, Continuation continuation, p pVar, int i16) {
        super(2, continuation);
        this.f380546d = hVar;
        this.f380547e = pVar;
        this.f380548f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f380546d, continuation, this.f380547e, this.f380548f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        c cVar = (c) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        cVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f380546d).f303333b;
        p pVar = this.f380547e;
        ArrayList arrayList = pVar.f380602h;
        int i16 = this.f380548f;
        ga2.i iVar = (ga2.i) n0.Y(arrayList, i16);
        if (iVar != null) {
            iVar.f236970d = ga2.h.f236966d;
        }
        pVar.f380603i.notifyItemChanged(i16);
        ch0.j jVar = aVar2.f303331a;
        String string = jVar != null ? jVar.f23799g : null;
        m2.j("FinderLiveInviteVisitorMicWidget", "invite fail errorCode: " + (jVar != null ? jVar.f23798f : 0) + " errType: " + (jVar != null ? jVar.f23797e : 0) + " msg: " + string, null);
        if (string == null || string.length() == 0) {
            string = pVar.f380595a.getContext().getResources().getString(R.string.dq_);
        }
        u7.m(pVar.f380595a.getContext(), string);
        return oh5.f0.f319900a;
    }
}

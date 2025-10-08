package t54;

import android.text.Spannable;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;
import q90.t4;
import r90.p4;

/* loaded from: classes9.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f361656d;

    /* renamed from: e */
    public final /* synthetic */ TextView f361657e;

    /* renamed from: f */
    public final /* synthetic */ v f361658f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(TextView textView, v vVar, Continuation continuation) {
        super(2, continuation);
        this.f361657e = textView;
        this.f361658f = vVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f361657e, this.f361658f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f361656d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            p64.f fVarA = p64.i.a();
            TextView textView = this.f361657e;
            v vVar = this.f361658f;
            CharSequence charSequenceN = fVarA.N(textView, vVar.f361650a, textView.getText(), is4.a.b(a3.f181960a, 20), vVar.f361660e, vVar.f361661f);
            if (charSequenceN != null) {
                TextView textView2 = this.f361657e;
                if (!kotlin.jvm.internal.o.b(textView2.getText(), charSequenceN)) {
                    if (charSequenceN instanceof Spannable) {
                        p4 p4Var = (p4) n0.c(p4.class);
                        String userName = vVar.f361659d;
                        ((t4) p4Var).getClass();
                        SnsMethodCalculate.markStartTimeMs("cacheSnsNickSpan", "com.tencent.mm.feature.sns.SnsFeatureService");
                        kotlin.jvm.internal.o.g(userName, "userName");
                        HashMap map = d04.h.f207351a;
                        SnsMethodCalculate.markStartTimeMs("put", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineSpanPool");
                        d04.h.f207351a.put(userName.concat("-1"), (Spannable) charSequenceN);
                        SnsMethodCalculate.markEndTimeMs("put", "com.tencent.mm.plugin.sns.ui.item.improve.recycle.TimelineSpanPool");
                        SnsMethodCalculate.markEndTimeMs("cacheSnsNickSpan", "com.tencent.mm.feature.sns.SnsFeatureService");
                    }
                    o0 o0Var = p1.f293214a;
                    f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
                    t tVar = new t(textView2, vVar, charSequenceN, null);
                    this.f361656d = 1;
                    if (kotlinx.coroutines.l.g(f3Var, tVar, this) == aVar) {
                        return aVar;
                    }
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}

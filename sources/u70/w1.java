package u70;

import android.text.Editable;
import android.widget.EditText;
import com.tencent.mm.ui.base.FlowLayout;
import java.io.IOException;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;

/* loaded from: classes.dex */
public final class w1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f370676d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f370677e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ k2 f370678f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f370679g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FlowLayout f370680h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f370681i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.a f370682m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w1(di5.a aVar, k2 k2Var, String str, FlowLayout flowLayout, kotlin.jvm.internal.c0 c0Var, di5.a aVar2, Continuation continuation) {
        super(2, continuation);
        this.f370677e = aVar;
        this.f370678f = k2Var;
        this.f370679g = str;
        this.f370680h = flowLayout;
        this.f370681i = c0Var;
        this.f370682m = aVar2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w1(this.f370677e, this.f370678f, this.f370679g, this.f370680h, this.f370681i, this.f370682m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        String string;
        String string2;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f370676d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            di5.a aVar2 = this.f370677e;
            Editable text = ((EditText) aVar2.invoke()).getText();
            String str = "";
            if (text == null || (string = text.toString()) == null) {
                string = "";
            }
            if (!wk5.n0.K(string)) {
                str = string;
            } else {
                CharSequence hint = ((EditText) aVar2.invoke()).getHint();
                if (hint != null && (string2 = hint.toString()) != null) {
                    str = string2;
                }
            }
            this.f370676d = 1;
            obj = this.f370678f.F3(this.f370679g, str, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            ResultKt.throwOnFailure(obj);
        }
        List list = (List) obj;
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        v1 v1Var = new v1(this.f370680h, list, this.f370678f, this.f370681i, this.f370682m, this.f370679g, this.f370677e, null);
        this.f370676d = 2;
        if (kotlinx.coroutines.l.g(f3Var, v1Var, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}

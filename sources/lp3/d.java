package lp3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.e1;

/* loaded from: classes.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ AppCompatActivity f299084d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppCompatActivity appCompatActivity, Continuation continuation) {
        super(2, continuation);
        this.f299084d = appCompatActivity;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f299084d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        AppCompatActivity appCompatActivity = this.f299084d;
        return e1.P(appCompatActivity, "", appCompatActivity.getString(R.string.ggd), false, false, null);
    }
}

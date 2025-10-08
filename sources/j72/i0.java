package j72;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.ta4;
import wq4.wa4;
import wq4.ws1;

/* loaded from: classes3.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f278217d;

    /* renamed from: e, reason: collision with root package name */
    public int f278218e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ws1 f278219f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v0 f278220g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextView f278221h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f278222i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(ws1 ws1Var, v0 v0Var, TextView textView, View view, Continuation continuation) {
        super(2, continuation);
        this.f278219f = ws1Var;
        this.f278220g = v0Var;
        this.f278221h = textView;
        this.f278222i = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i0(this.f278219f, this.f278220g, this.f278221h, this.f278222i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object objF;
        ta4 ta4Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f278218e;
        ws1 ws1Var = this.f278219f;
        v0 v0Var = this.f278220g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            wa4 wa4Var = ws1Var.f413675h;
            ta4 ta4Var2 = wa4Var != null ? wa4Var.f413243i : null;
            this.f278217d = ta4Var2;
            this.f278218e = 1;
            objF = v0Var.f(ta4Var2, this);
            if (objF == aVar) {
                return aVar;
            }
            ta4Var = ta4Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ta4 ta4Var3 = (ta4) this.f278217d;
            ResultKt.throwOnFailure(obj);
            objF = obj;
            ta4Var = ta4Var3;
        }
        boolean zBooleanValue = ((Boolean) objF).booleanValue();
        TextView textView = this.f278221h;
        if (zBooleanValue) {
            if (textView != null) {
                textView.setText(v0Var.f278366a.getContext().getString(R.string.d66));
            }
        } else if (textView != null) {
            textView.setText(v0Var.f278366a.getContext().getString(R.string.m5j));
        }
        t tVar = t.f278342a;
        String str = ws1Var.f413671d;
        if (str == null) {
            str = "";
        }
        tVar.e(str, 26, (28 & 4) != 0 ? null : null, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : null);
        if (textView != null) {
            textView.setOnClickListener(new h0(this.f278219f, this.f278220g, zBooleanValue, ta4Var, this.f278222i));
        }
        return oh5.f0.f319900a;
    }
}

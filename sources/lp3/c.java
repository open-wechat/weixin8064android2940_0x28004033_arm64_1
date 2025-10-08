package lp3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.dialog.k3;
import com.tencent.mm.ui.widget.dialog.o3;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f299075d;

    /* renamed from: e */
    public final /* synthetic */ r3 f299076e;

    /* renamed from: f */
    public final /* synthetic */ AppCompatActivity f299077f;

    /* renamed from: g */
    public final /* synthetic */ String f299078g;

    /* renamed from: h */
    public final /* synthetic */ i90.b f299079h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(r3 r3Var, AppCompatActivity appCompatActivity, String str, i90.b bVar, Continuation continuation) {
        super(2, continuation);
        this.f299076e = r3Var;
        this.f299077f = appCompatActivity;
        this.f299078g = str;
        this.f299079h = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f299076e, this.f299077f, this.f299078g, this.f299079h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Object objM311constructorimpl;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f299075d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f299076e.dismiss();
            this.f299075d = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            AppCompatActivity appCompatActivity = this.f299077f;
            k3 k3Var = new k3(appCompatActivity);
            View viewInflate = LayoutInflater.from(appCompatActivity).inflate(R.layout.dy8, (ViewGroup) null);
            i90.b bVar = this.f299079h;
            di5.l lVar = bVar.f268497e;
            WeImageView weImageView = (WeImageView) viewInflate.findViewById(R.id.a9m);
            kotlin.jvm.internal.o.f(weImageView, "getAvatar(...)");
            lVar.invoke(weImageView);
            TextView textView = (TextView) viewInflate.findViewById(R.id.k3f);
            textView.setText(bVar.f268494b);
            if (textView == null) {
                textView = (TextView) viewInflate.findViewById(R.id.k3f);
            }
            kotlin.jvm.internal.o.f(textView, "getName(...)");
            sj.b(textView);
            ((TextView) viewInflate.findViewById(R.id.cu2)).setText(bVar.f268496d);
            TextView textView2 = (TextView) viewInflate.findViewById(R.id.obc);
            textView2.setText(bVar.f268495c);
            if (textView2 == null) {
                textView2 = (TextView) viewInflate.findViewById(R.id.obc);
            }
            kotlin.jvm.internal.o.f(textView2, "getTitle(...)");
            sj.b(textView2);
            TextView textView3 = (TextView) viewInflate.findViewById(R.id.tmb);
            kotlin.jvm.internal.o.f(textView3, "getPhoneNum(...)");
            sj.b(textView3);
            if (textView3 == null) {
                textView3 = (TextView) viewInflate.findViewById(R.id.tmb);
            }
            String str = this.f299078g;
            kotlin.jvm.internal.o.g(str, "<this>");
            try {
                Result.Companion companion = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(wk5.n0.X(str, 3, 7, "****").toString());
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            String str2 = (String) (Result.m317isFailureimpl(objM311constructorimpl) ? null : objM311constructorimpl);
            if (str2 != null) {
                str = str2;
            }
            textView3.setText(str);
            TextView textView4 = (TextView) viewInflate.findViewById(R.id.tk9);
            kotlin.jvm.internal.o.f(textView4, "getNotAllowedTips(...)");
            sj.b(textView4);
            LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.tmc);
            kotlin.jvm.internal.o.f(linearLayout, "getPhoneNumLayout(...)");
            if (textView4 == null) {
                textView4 = (TextView) viewInflate.findViewById(R.id.tk9);
            }
            kotlin.jvm.internal.o.f(textView4, "getNotAllowedTips(...)");
            k3Var.f198504b.f198385d = viewInflate;
            o3 o3VarA = k3Var.a();
            o3VarA.f198538g.setBackgroundResource(R.drawable.b8m);
            linearLayout.setOnClickListener(new e(rVar, o3VarA));
            textView4.setOnClickListener(new f(rVar, o3VarA));
            o3VarA.A();
            obj = rVar.i();
            uh5.a aVar2 = uh5.a.f373049d;
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}

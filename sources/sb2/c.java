package sb2;

import android.view.ViewGroup;
import com.tencent.mm.plugin.finder.live.view.FinderLiveFoldTextView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f354437d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveFoldTextView f354438e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ CharSequence f354439f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354440g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.s f354441h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f354442i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f354443m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(FinderLiveFoldTextView finderLiveFoldTextView, CharSequence charSequence, kotlin.jvm.internal.h0 h0Var, di5.s sVar, int i16, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f354438e = finderLiveFoldTextView;
        this.f354439f = charSequence;
        this.f354440g = h0Var;
        this.f354441h = sVar;
        this.f354442i = i16;
        this.f354443m = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        c cVar = new c(this.f354438e, this.f354439f, this.f354440g, this.f354441h, this.f354442i, this.f354443m, continuation);
        cVar.f354437d = obj;
        return cVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean zH = kotlinx.coroutines.y0.h((kotlinx.coroutines.x0) this.f354437d);
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (!zH) {
            return f0Var;
        }
        FinderLiveFoldTextView finderLiveFoldTextView = this.f354438e;
        int lineCount = finderLiveFoldTextView.getLineCount();
        kotlin.jvm.internal.h0 h0Var = this.f354440g;
        if (lineCount <= 1 || !kotlin.jvm.internal.o.b(finderLiveFoldTextView.a(), this.f354439f)) {
            Object obj2 = h0Var.f292782d;
            ((ViewGroup) obj2).setPadding(0, ((ViewGroup) obj2).getPaddingTop(), ((ViewGroup) h0Var.f292782d).getPaddingRight(), ((ViewGroup) h0Var.f292782d).getPaddingBottom());
        } else {
            Object obj3 = h0Var.f292782d;
            ((ViewGroup) obj3).setPadding(0, ((ViewGroup) obj3).getPaddingTop(), 0, ((ViewGroup) h0Var.f292782d).getPaddingBottom());
            finderLiveFoldTextView.setSpacingAdd(5);
            di5.s sVar = this.f354441h;
            FinderLiveFoldTextView finderLiveFoldTextView2 = this.f354438e;
            sVar.v(finderLiveFoldTextView2, this.f354439f, new Integer(finderLiveFoldTextView2.getLineCount()), new Integer(this.f354442i), Boolean.valueOf(this.f354443m));
        }
        return f0Var;
    }
}

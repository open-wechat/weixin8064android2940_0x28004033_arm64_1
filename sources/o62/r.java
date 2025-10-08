package o62;

import android.content.res.AssetManager;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.d8;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import s65.i2;
import s65.k2;
import s65.x5;
import x52.nl;

/* loaded from: classes3.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f316854d;

    /* renamed from: e, reason: collision with root package name */
    public Object f316855e;

    /* renamed from: f, reason: collision with root package name */
    public Object f316856f;

    /* renamed from: g, reason: collision with root package name */
    public int f316857g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ View f316858h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ WeImageView f316859i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ MMPAGView f316860m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ TextView f316861n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ di5.a f316862o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(View view, WeImageView weImageView, MMPAGView mMPAGView, TextView textView, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f316858h = view;
        this.f316859i = weImageView;
        this.f316860m = mMPAGView;
        this.f316861n = textView;
        this.f316862o = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f316858h, this.f316859i, this.f316860m, this.f316861n, this.f316862o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        int i16;
        uh5.a aVar = uh5.a.f373049d;
        int i17 = this.f316857g;
        MMPAGView mMPAGView = this.f316860m;
        WeImageView weImageView = this.f316859i;
        TextView textView = this.f316861n;
        if (i17 == 0) {
            ResultKt.throwOnFailure(obj);
            View view = this.f316858h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/comment/BoxCommentHelper$showLikeAnimAndPostLike$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/comment/BoxCommentHelper$showLikeAnimAndPostLike$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            weImageView.setVisibility(8);
            mMPAGView.setVisibility(0);
            textView.setTextColor(textView.getContext().getResources().getColor(R.color.f35880oc));
            int iA = d8.a(textView.getText().toString());
            weImageView.setIconColor(textView.getContext().getResources().getColor(R.color.f35880oc));
            this.f316855e = mMPAGView;
            this.f316856f = textView;
            this.f316854d = iA;
            this.f316857g = 1;
            th5.n nVar = new th5.n(uh5.f.b(this));
            mMPAGView.n();
            k2 k2Var = k2.f352543a;
            i2[] i2VarArr = i2.f352507d;
            mMPAGView.o(nl.f420402a.a(x5.f352700u));
            AssetManager assets = textView.getContext().getAssets();
            kotlin.jvm.internal.o.f(assets, "getAssets(...)");
            mMPAGView.k(assets, "finder_live_comment_like.pag");
            mMPAGView.setRepeatCount(1);
            mMPAGView.a(new g(nVar));
            mMPAGView.setScaleMode(1);
            mMPAGView.g();
            if (nVar.a() == aVar) {
                return aVar;
            }
            i16 = iA;
        } else {
            if (i17 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i16 = this.f316854d;
            ResultKt.throwOnFailure(obj);
        }
        weImageView.setVisibility(0);
        textView.setText(String.valueOf(i16 + 1));
        textView.setVisibility(0);
        mMPAGView.setVisibility(8);
        this.f316862o.invoke();
        return f0.f319900a;
    }
}

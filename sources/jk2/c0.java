package jk2;

import android.animation.ObjectAnimator;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.regex.Pattern;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import org.libpag.PAGView;
import pp2.v5;

/* loaded from: classes2.dex */
public final class c0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oh5.o f280530d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m0 f280531e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f280532f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f280533g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f280534h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f280535i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f280536m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ v5 f280537n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(oh5.o oVar, m0 m0Var, LinearLayout linearLayout, String str, ViewGroup viewGroup, kotlin.jvm.internal.c0 c0Var, kotlin.jvm.internal.c0 c0Var2, v5 v5Var, Continuation continuation) {
        super(2, continuation);
        this.f280530d = oVar;
        this.f280531e = m0Var;
        this.f280532f = linearLayout;
        this.f280533g = str;
        this.f280534h = viewGroup;
        this.f280535i = c0Var;
        this.f280536m = c0Var2;
        this.f280537n = v5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c0(this.f280530d, this.f280531e, this.f280532f, this.f280533g, this.f280534h, this.f280535i, this.f280536m, this.f280537n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        c0 c0Var = (c0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        TextView textView;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        oh5.o oVar = this.f280530d;
        if (((Boolean) oVar.f319915d).booleanValue()) {
            String str = (String) oVar.f319916e;
            Pattern pattern = m0.f280589g;
            m0 m0Var = this.f280531e;
            m0Var.getClass();
            LinearLayout linearLayout = this.f280532f;
            PAGView pAGView = new PAGView(linearLayout.getContext());
            int dimension = (int) linearLayout.getContext().getResources().getDimension(R.dimen.by);
            pAGView.setRepeatCount(1);
            pAGView.setProgress(0.0d);
            pAGView.setPath(str);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimension, dimension);
            layoutParams.gravity = 17;
            pAGView.setLayoutParams(layoutParams);
            linearLayout.addView(pAGView);
            m0Var.getClass();
            String str2 = this.f280533g;
            if (str2 == null || str2.length() == 0) {
                textView = null;
            } else {
                textView = new TextView(linearLayout.getContext());
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                marginLayoutParams.topMargin = linearLayout.getContext().getResources().getDimensionPixelOffset(R.dimen.f36490c9);
                textView.setGravity(17);
                textView.setLayoutParams(marginLayoutParams);
                textView.setShadowLayer(20.0f, 0.0f, 12.0f, linearLayout.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_3));
                textView.setText(str2);
                textView.setTextSize(1, 17.0f);
                textView.setTextColor(linearLayout.getContext().getResources().getColor(R.color.f35393an));
                textView.setLineSpacing(textView.getContext().getResources().getDimension(R.dimen.f36464bn), 1.0f);
                linearLayout.addView(textView);
            }
            kotlin.jvm.internal.c0 c0Var = this.f280535i;
            kotlin.jvm.internal.c0 c0Var2 = this.f280536m;
            ViewGroup viewGroup = this.f280534h;
            a0 a0Var = new a0(c0Var, linearLayout, c0Var2, viewGroup);
            m0Var.getClass();
            pAGView.addListener(new f0(a0Var));
            pAGView.play();
            if (textView != null) {
                FinderObject finderObject = this.f280537n.f329607h;
                boolean z16 = finderObject != null && FinderItem.Companion.e(finderObject);
                b0 b0Var = new b0(c0Var2, linearLayout, c0Var, viewGroup);
                m0Var.getClass();
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat.addListener(new h0(m0Var, z16, b0Var));
                objectAnimatorOfFloat.start();
            }
            viewGroup.addView(linearLayout);
        }
        return oh5.f0.f319900a;
    }
}

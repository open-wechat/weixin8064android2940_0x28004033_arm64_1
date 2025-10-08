package s72;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.AnimationSet;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.FinderTagFlowLayout;
import com.tencent.mm.ui.ad;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.al2;
import wq4.bs0;
import wq4.xh5;

/* loaded from: classes2.dex */
public final class z6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f353524d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6(z7 z7Var, Continuation continuation) {
        super(2, continuation);
        this.f353524d = z7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z6(this.f353524d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        z6 z6Var = (z6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        z6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        View view;
        Context context;
        LinkedList<xh5> list;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        z7 z7Var = this.f353524d;
        c75.s0 s0Var = z7Var.f369882d.f369890i;
        if (s0Var == null || (context = s0Var.f20431e) == null) {
            view = null;
        } else {
            View viewInflate = ad.b(context).inflate(R.layout.f45047dh2, (ViewGroup) null);
            FinderTagFlowLayout finderTagFlowLayout = (FinderTagFlowLayout) viewInflate.findViewById(R.id.qdo);
            bs0 bs0Var = z7Var.f353528h;
            if (bs0Var != null && (list = bs0Var.getList(3)) != null) {
                for (xh5 xh5Var : list) {
                    TextView textView = new TextView(context);
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    layoutParams.setMargins(layoutParams.leftMargin, z7Var.Q3(), z7Var.Q3() * 2, layoutParams.bottomMargin);
                    textView.setLayoutParams(layoutParams);
                    oh5.g gVar = z7Var.f353529i;
                    textView.setPadding(((Number) ((oh5.n) gVar).getValue()).intValue(), z7Var.Q3(), ((Number) ((oh5.n) gVar).getValue()).intValue(), z7Var.Q3());
                    textView.setMinWidth(((Number) ((oh5.n) z7Var.f353530m).getValue()).intValue());
                    textView.setMinHeight(((Number) ((oh5.n) z7Var.f353533p).getValue()).intValue());
                    textView.setGravity(17);
                    textView.setBackground(context.getResources().getDrawable(R.drawable.c48));
                    textView.setTextSize(14.0f);
                    textView.setTextColor(Color.parseColor("#99FFFFFF"));
                    String string = xh5Var.getString(1);
                    if (string == null) {
                        string = "";
                    }
                    textView.setText(string);
                    textView.setOnClickListener(new i7(z7Var, xh5Var, context));
                    finderTagFlowLayout.addView(textView);
                }
            }
            view = viewInflate;
        }
        if (view != null) {
            AnimationSet animationSet = new AnimationSet(false);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(1000L);
            animationSet.addAnimation(alphaAnimation);
            AnimationSet animationSet2 = new AnimationSet(false);
            AlphaAnimation alphaAnimation2 = new AlphaAnimation(1.0f, 0.0f);
            alphaAnimation2.setDuration(1000L);
            animationSet2.addAnimation(alphaAnimation2);
            f4 f4Var = new f4(view, animationSet, animationSet2, z7Var.f353535r, new y6(z7Var));
            o4 o4Var = (o4) z7Var.A3(o4.class);
            if (o4Var != null) {
                o4Var.S3(f4Var);
            }
            z7Var.f353536s = true;
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.w4((qa) mVarC, yc2.r1.f434480z2, ph5.c1.k(new oh5.l("liveId", z7.N3(z7Var)), new oh5.l("feedId", z7.M3(z7Var)), new oh5.l("panel_sence", "1")), null, null, null, null, false, 124, null);
            v42.e eVar = (v42.e) z7Var.B3(v42.e.class);
            al2 al2VarQ3 = eVar != null ? ((v32.l) eVar).Q3() : null;
            BaseFinderFeed baseFinderFeed = z7Var.f369882d.f369889h;
            if (baseFinderFeed != null) {
                com.tencent.mm.plugin.finder.assist.u3 u3Var = com.tencent.mm.plugin.finder.assist.u3.f97096a;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("feedActionType", 87);
                jSONObject.put("feedActionSubType", 401);
                jSONObject.put("value", 1);
                String string2 = jSONObject.toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                u3Var.a(al2VarQ3, baseFinderFeed, string2);
            }
        }
        return oh5.f0.f319900a;
    }
}

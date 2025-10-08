package wc2;

import android.graphics.Color;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import cc2.i9;
import cc2.p8;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import md2.t4;
import org.json.JSONException;
import wq4.q02;
import y62.xu;
import zd2.q5;

/* loaded from: classes.dex */
public final class m extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f390494d;

    public m(n nVar) {
        this.f390494d = nVar;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) throws JSONException {
        xu xuVar;
        p8 p8Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/quota/widget/FinderLiveRestrictConsumeDialogWidget$setConsumeManagerText$firstClickSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        n nVar = this.f390494d;
        nVar.a();
        uc2.r rVar = (uc2.r) nVar.f390495h;
        q02 q02Var = ((q5) rVar.P0(q5.class)).f444024i;
        m2.j("FinderLiveRestrictConsumePlugin", "showConsumeManagerWidget restrictConsumeDialogData: " + q02Var, null);
        if (q02Var != null && (xuVar = (xu) rVar.T0(xu.class)) != null && (p8Var = xuVar.f432198q) != null) {
            i9.a(p8Var, false, null, 3, null);
        }
        uc2.s.f372115a.a(t4.f304208i, nVar.f390501q);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/quota/widget/FinderLiveRestrictConsumeDialogWidget$setConsumeManagerText$firstClickSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(Color.parseColor("#576B95"));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}

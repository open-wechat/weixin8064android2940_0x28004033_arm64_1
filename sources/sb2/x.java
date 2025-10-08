package sb2;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class x extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f354602d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f354603e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f354604f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f354605g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f354606h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f354607i;

    public x(f0 f0Var, String str, String str2, int i16, kotlin.jvm.internal.h0 h0Var, Context context) {
        this.f354602d = f0Var;
        this.f354603e = str;
        this.f354604f = str2;
        this.f354605g = i16;
        this.f354606h = h0Var;
        this.f354607i = context;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemComboLiveReward$onBindComboLiveRewardMsg$2", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        v vVar = f0.f354480l;
        f0 f0Var = this.f354602d;
        vVar.a(f0Var.f342825a.p(), this.f354603e, this.f354604f, this.f354605g);
        f0Var.f342825a.c((String) this.f354606h.f292782d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemComboLiveReward$onBindComboLiveRewardMsg$2", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f354607i.getResources().getColor(R.color.f35882oe));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}

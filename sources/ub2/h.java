package ub2;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import kotlin.jvm.internal.h0;
import org.json.JSONException;
import qb2.nc;
import sb2.f0;
import sb2.v;
import zd2.e6;

/* loaded from: classes3.dex */
public final class h extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ String f371833d;

    /* renamed from: e */
    public final /* synthetic */ String f371834e;

    /* renamed from: f */
    public final /* synthetic */ int f371835f;

    /* renamed from: g */
    public final /* synthetic */ tb2.e f371836g;

    /* renamed from: h */
    public final /* synthetic */ h0 f371837h;

    public h(String str, String str2, int i16, tb2.e eVar, h0 h0Var) {
        this.f371833d = str;
        this.f371834e = str2;
        this.f371835f = i16;
        this.f371836g = eVar;
        this.f371837h = h0Var;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/model/danmakuitem/DanmakuItemGift$fillItem$userMessage$1$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        v vVar = f0.f354480l;
        nc ncVar = nc.f334681a;
        vVar.a(nc.f334689e, this.f371833d, this.f371834e, this.f371835f);
        ((e6) this.f371836g.a(e6.class)).f443753h.postValue(this.f371837h.f292782d);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/model/danmakuitem/DanmakuItemGift$fillItem$userMessage$1$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(a3.f181960a.getResources().getColor(R.color.oe));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}

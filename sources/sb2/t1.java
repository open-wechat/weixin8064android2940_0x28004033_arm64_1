package sb2;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import qb2.fd;
import qb2.j8;
import wq4.qd1;

/* loaded from: classes3.dex */
public final class t1 extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ fd f354594d;

    /* renamed from: e */
    public final /* synthetic */ u1 f354595e;

    /* renamed from: f */
    public final /* synthetic */ Context f354596f;

    public t1(fd fdVar, u1 u1Var, Context context) {
        this.f354594d = fdVar;
        this.f354595e = u1Var;
        this.f354596f = context;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemRecvRedPacket$onBindRecvLuckyMoneyMsg$2", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        fd fdVar = this.f354594d;
        if (fdVar instanceof j8) {
            Object objB = fdVar.B();
            kotlin.jvm.internal.o.e(objB, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveAppMsgRecvRedPacketInfo");
            String string = ((qd1) objB).getString(0);
            if (string != null) {
                this.f354595e.p(this.f354596f, string);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemRecvRedPacket$onBindRecvLuckyMoneyMsg$2", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f354596f.getResources().getColor(R.color.od));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}

package sb2;

import android.content.Context;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import qb2.fd;
import qb2.k8;
import wq4.vd1;

/* loaded from: classes3.dex */
public final class b2 extends ClickableSpan {

    /* renamed from: d */
    public final /* synthetic */ fd f354434d;

    /* renamed from: e */
    public final /* synthetic */ c2 f354435e;

    /* renamed from: f */
    public final /* synthetic */ Context f354436f;

    public b2(fd fdVar, c2 c2Var, Context context) {
        this.f354434d = fdVar;
        this.f354435e = c2Var;
        this.f354436f = context;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemSendRedPacket$onBindSendLuckyMoneyMsg$2", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        fd fdVar = this.f354434d;
        if (fdVar instanceof k8) {
            Object objB = fdVar.B();
            kotlin.jvm.internal.o.e(objB, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderLiveAppMsgSendRedPacketInfo");
            String string = ((vd1) objB).getString(0);
            if (string != null) {
                this.f354435e.p(this.f354436f, string);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/model/commentitem/CommentItemSendRedPacket$onBindSendLuckyMoneyMsg$2", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f354436f.getResources().getColor(R.color.od));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}

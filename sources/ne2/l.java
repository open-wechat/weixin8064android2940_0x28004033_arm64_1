package ne2;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import b32.a1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.ArrayList;
import pp2.f5;
import pp2.m9;
import wq4.yw3;

/* loaded from: classes.dex */
public final class l extends ClickableSpan {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f310765d;

    public l(p pVar) {
        this.f310765d = pVar;
    }

    @Override // android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/wish/widget/WishEditPanelWidget$initGiftWallRuleSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
        finderJumpInfo.setJumpinfo_type(6);
        yw3 yw3Var = new yw3();
        yw3Var.set(0, "wxalite4c34c60b4fcf3afbbef39b252ee3a7de");
        yw3Var.set(1, "pages/gift-wall-instructions");
        yw3Var.set(6, 2);
        yw3Var.set(7, Boolean.FALSE);
        finderJumpInfo.setLite_app_info(yw3Var);
        ((f5) n0.c(f5.class)).getClass();
        m9.e(a1.f11528a, this.f310765d.f111732d, finderJumpInfo, null, null, false, 28, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/wish/widget/WishEditPanelWidget$initGiftWallRuleSpan$1", "android/text/style/ClickableSpan", "onClick", "(Landroid/view/View;)V");
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint ds5) {
        kotlin.jvm.internal.o.g(ds5, "ds");
        ds5.setColor(this.f310765d.f111732d.getResources().getColor(R.color.f36137vo));
        ds5.setUnderlineText(false);
        ds5.clearShadowLayer();
    }
}

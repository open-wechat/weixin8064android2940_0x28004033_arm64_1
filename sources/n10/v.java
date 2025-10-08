package n10;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.chatting.RepaireConfigVoiceInputForward;
import com.tencent.mm.repairer.config.chatting.RepairerConfigVoiceInput;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageButton;
import e55.c1;
import e55.z0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import vr.d2;

/* loaded from: classes3.dex */
public final class v implements k55.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i0 f308147a;

    public v(i0 i0Var) {
        this.f308147a = i0Var;
    }

    @Override // k55.u
    public void a(View v16, k55.t item, String curSelect) {
        c1 c1Var;
        kotlin.jvm.internal.o.g(v16, "v");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(curSelect, "curSelect");
        int i16 = item.f286518b;
        boolean z16 = i16 == 6;
        i0 i0Var = this.f308147a;
        if (z16) {
            i0Var.L3().e().append("\n");
        }
        if ((i16 == 7) && (c1Var = (c1) ((oh5.n) i0Var.f308117e).getValue()) != null) {
            ViewParent parent = c1Var.e().getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                if (viewGroup.indexOfChild(c1Var.e()) != viewGroup.getChildCount() - 1) {
                    viewGroup.removeView(c1Var.e());
                    viewGroup.addView(c1Var.e());
                }
            }
            d55.g gVar = c1Var.f218720b;
            View viewK = gVar.k();
            kotlin.jvm.internal.o.f(viewK, "wrapView(...)");
            int[] iArr = new int[2];
            viewK.getLocationOnScreen(iArr);
            e55.g0 g0Var = new e55.g0(viewK.getMeasuredWidth(), viewK.getMeasuredHeight(), iArr);
            c1Var.f218724f = true;
            View viewE = c1Var.e();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(viewE, arrayList.toArray(), "com/tencent/mm/ui/widget/cedit/edit/FullScreenEditHelperHalfScreen", "openFullScreenEdt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewE.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewE, "com/tencent/mm/ui/widget/cedit/edit/FullScreenEditHelperHalfScreen", "openFullScreenEdt", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            Object value = ((oh5.n) c1Var.f218734p).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            ((WeImageButton) value).setVisibility(4);
            ViewGroup.LayoutParams layoutParams = c1Var.c().getLayoutParams();
            layoutParams.width = -1;
            c1Var.c().setLayoutParams(layoutParams);
            c1Var.f(c1Var.c());
            gVar.setMaxHeight(Integer.MAX_VALUE);
            gVar.setImeOptions(6);
            gVar.setEnableSendBtn(false);
            gVar.setInputType(131073);
            int[] iArr2 = new int[2];
            ViewGroup viewGroup2 = c1Var.f218721c;
            viewGroup2.getLocationOnScreen(iArr2);
            int height = iArr2[1] + viewGroup2.getHeight();
            Activity activity = c1Var.f218719a;
            int iH = (height - (nk.h(activity) * 2)) + is4.a.f(activity, R.dimen.f36550dv);
            ViewGroup.LayoutParams layoutParams2 = c1Var.d().getLayoutParams();
            layoutParams2.height = iH;
            c1Var.d().setLayoutParams(layoutParams2);
            Object value2 = ((oh5.n) c1Var.f218733o).getValue();
            kotlin.jvm.internal.o.f(value2, "getValue(...)");
            gVar.getSizeAnimController().a(false);
            gVar.k().post(new z0(c1Var, g0Var));
        }
        if (i16 == 8) {
            iw0.i iVar = ((l50.m) ((d2) bv4.n0.c(d2.class))).f295824d;
            if (iVar != null) {
                iVar.h(2);
            }
            i0Var.L3().e().f();
        }
    }

    @Override // k55.u
    public void b(List items, int i16) {
        kotlin.jvm.internal.o.g(items, "items");
        i0 i0Var = this.f308147a;
        String string = i0Var.getContext().getString(R.string.nzp);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        items.add(new k55.t(string, 6));
        c1 c1Var = (c1) ((oh5.n) i0Var.f308117e).getValue();
        if (c1Var.f218724f && c1Var.e().getParent() != null) {
            return;
        }
        if (qy1.d.g().c(new RepairerConfigVoiceInput()) == 1 && qy1.d.g().c(new RepaireConfigVoiceInputForward()) == 1) {
            String string2 = i0Var.getContext().getString(R.string.nzq);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            items.add(new k55.t(string2, 8));
        }
        String string3 = i0Var.getContext().getString(R.string.gul);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        items.add(new k55.t(string3, 7));
    }
}

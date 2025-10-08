package c72;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.tencent.mm.ui.tools.z3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import kotlin.coroutines.Continuation;
import md2.k4;
import wq4.qe0;
import wq4.ux3;
import wq4.ve0;

/* loaded from: classes13.dex */
public final class y0 {

    /* renamed from: a, reason: collision with root package name */
    public final x f20193a;

    /* renamed from: b, reason: collision with root package name */
    public final String f20194b;

    /* renamed from: c, reason: collision with root package name */
    public final int f20195c;

    /* renamed from: d, reason: collision with root package name */
    public z3 f20196d;

    /* renamed from: e, reason: collision with root package name */
    public View f20197e;

    /* renamed from: f, reason: collision with root package name */
    public EditText f20198f;

    /* renamed from: g, reason: collision with root package name */
    public View f20199g;

    /* renamed from: h, reason: collision with root package name */
    public View f20200h;

    /* renamed from: i, reason: collision with root package name */
    public View f20201i;

    /* renamed from: j, reason: collision with root package name */
    public l0 f20202j;

    /* renamed from: k, reason: collision with root package name */
    public kotlinx.coroutines.q2 f20203k;

    public y0(x controller) {
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f20193a = controller;
        this.f20194b = controller.f20174m + "_Maas";
        this.f20195c = 8;
    }

    public static Object b(y0 y0Var, ux3 ux3Var, String str, Continuation continuation, int i16, Object obj) {
        LinkedList linkedList;
        ve0 ve0Var;
        if ((i16 & 2) != 0) {
            qe0 qe0Var = y0Var.f20193a.f20178q;
            str = (qe0Var == null || (linkedList = qe0Var.f408220d) == null || (ve0Var = (ve0) ph5.n0.X(linkedList)) == null) ? null : ve0Var.f412439n;
            if (str == null) {
                str = "";
            }
        }
        return y0Var.a(ux3Var, str, continuation);
    }

    public static final void e(EditText editText, y0 y0Var) {
        Editable text;
        if (((editText == null || (text = editText.getText()) == null) ? 0 : text.length()) <= 0) {
            View view = y0Var.f20199g;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerMaasWidget", "showCustomTextEditorInput$checkDeleteBtnVisibility", "(Landroid/widget/EditText;Lcom/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerMaasWidget;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerMaasWidget", "showCustomTextEditorInput$checkDeleteBtnVisibility", "(Landroid/widget/EditText;Lcom/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerMaasWidget;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = y0Var.f20199g;
        if (view2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerMaasWidget", "showCustomTextEditorInput$checkDeleteBtnVisibility", "(Landroid/widget/EditText;Lcom/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerMaasWidget;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerMaasWidget", "showCustomTextEditorInput$checkDeleteBtnVisibility", "(Landroid/widget/EditText;Lcom/tencent/mm/plugin/finder/live/controller/anchorsticker/LiveAnchorStickerMaasWidget;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x02af A[LOOP:0: B:55:0x0122->B:115:0x02af, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0363 A[Catch: Exception -> 0x036d, TRY_LEAVE, TryCatch #0 {Exception -> 0x036d, blocks: (B:141:0x035f, B:143:0x0363), top: B:165:0x035f }] */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02a4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x01bb A[EDGE_INSN: B:177:0x01bb->B:81:0x01bb BREAK  A[LOOP:1: B:68:0x015e->B:79:0x01ae], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01ae A[LOOP:1: B:68:0x015e->B:79:0x01ae, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(wq4.ux3 r29, java.lang.String r30, kotlin.coroutines.Continuation r31) {
        /*
            Method dump skipped, instructions count: 1040
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c72.y0.a(wq4.ux3, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void c(EditText editText) {
        Context context;
        InputMethodManager inputMethodManager = (InputMethodManager) ((editText == null || (context = editText.getContext()) == null) ? null : context.getSystemService("input_method"));
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(editText != null ? editText.getWindowToken() : null, 0);
        }
        View view = this.f20197e;
        if (view != null) {
            k4.f304092a.Q2(view);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(java.lang.String r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 235
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: c72.y0.d(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}

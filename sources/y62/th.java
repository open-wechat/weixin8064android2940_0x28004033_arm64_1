package y62;

import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.plugin.view.gift.FinderLiveCustomGiftTagView;
import com.tencent.mm.plugin.finder.reward.view.MagicRewardView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.a70;
import wq4.b70;
import wq4.d70;

/* loaded from: classes3.dex */
public final class th extends d72.b implements d72.e {
    public View A;
    public EditText B;
    public View C;
    public View D;
    public com.tencent.mm.ui.tools.z3 E;
    public final oh5.g F;
    public final oh5.g G;
    public ViewGroup H;
    public z52.h I;

    /* renamed from: J, reason: collision with root package name */
    public z52.h f431790J;
    public List K;

    /* renamed from: m, reason: collision with root package name */
    public final String f431791m;

    /* renamed from: n, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.o3 f431792n;

    /* renamed from: o, reason: collision with root package name */
    public View f431793o;

    /* renamed from: p, reason: collision with root package name */
    public ViewGroup f431794p;

    /* renamed from: q, reason: collision with root package name */
    public View f431795q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f431796r;

    /* renamed from: s, reason: collision with root package name */
    public MagicRewardView f431797s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f431798t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f431799u;

    /* renamed from: v, reason: collision with root package name */
    public ViewGroup f431800v;

    /* renamed from: w, reason: collision with root package name */
    public TextView f431801w;

    /* renamed from: x, reason: collision with root package name */
    public FinderLiveCustomGiftTagView f431802x;

    /* renamed from: y, reason: collision with root package name */
    public ViewPager f431803y;

    /* renamed from: z, reason: collision with root package name */
    public View f431804z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public th(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431791m = "LiveGiftCustomGiftController";
        this.F = oh5.h.a(qh.f431540d);
        this.G = oh5.h.a(rh.f431631d);
    }

    public static final void X3(EditText editText, th thVar) {
        Editable text;
        if (((editText == null || (text = editText.getText()) == null) ? 0 : text.length()) <= 0) {
            View view = thVar.C;
            if (view == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController", "showCustomTextEditorInput$checkDeleteBtnVisibility", "(Landroid/widget/EditText;Lcom/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController", "showCustomTextEditorInput$checkDeleteBtnVisibility", "(Landroid/widget/EditText;Lcom/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = thVar.C;
        if (view2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController", "showCustomTextEditorInput$checkDeleteBtnVisibility", "(Landroid/widget/EditText;Lcom/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController", "showCustomTextEditorInput$checkDeleteBtnVisibility", "(Landroid/widget/EditText;Lcom/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final boolean N3(String str, z52.h hVar, z52.h hVar2) {
        b70 b70VarJ0;
        LinkedList<a70> list;
        b70 b70VarJ02;
        LinkedList list2;
        Object next;
        if (hVar2 != null && (b70VarJ0 = hVar2.J0()) != null && (list = b70VarJ0.getList(0)) != null) {
            for (a70 a70Var : list) {
                if (hVar != null && (b70VarJ02 = hVar.J0()) != null && (list2 = b70VarJ02.getList(0)) != null) {
                    Iterator it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (kotlin.jvm.internal.o.b(((a70) next).getString(4), a70Var.getString(4))) {
                            break;
                        }
                    }
                    a70 a70Var2 = (a70) next;
                    if (a70Var2 != null && !kotlin.jvm.internal.o.b(a70Var2.getString(2), a70Var.getString(2))) {
                        com.tencent.mm.sdk.platformtools.m2.j(this.f431791m, str + " component " + a70Var.getString(0) + ' ' + a70Var.getString(4) + " change from $" + a70Var2.getString(2) + " to " + a70Var.getString(2) + '!', null);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final boolean O3(z52.h hVar, z52.h hVar2) {
        String string;
        b70 b70VarJ0;
        d70 d70Var;
        b70 b70VarJ02;
        String str = null;
        d70 d70Var2 = (hVar2 == null || (b70VarJ02 = hVar2.J0()) == null) ? null : (d70) b70VarJ02.getCustom(1);
        if (d70Var2 != null && d70Var2.getBoolean(0)) {
            if (d70Var2 == null || (string = d70Var2.getString(3)) == null) {
                string = "";
            }
            if (hVar != null && (b70VarJ0 = hVar.J0()) != null && (d70Var = (d70) b70VarJ0.getCustom(1)) != null) {
                String string2 = d70Var.getString(3);
                str = string2 == null ? "" : string2;
            }
            if (!kotlin.jvm.internal.o.b(string, str)) {
                return true;
            }
        }
        return false;
    }

    public final String P3(List list) {
        if (list == null || list.isEmpty()) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        int i16 = 0;
        for (Object obj : list) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            sb6.append(oa.b.INDEX + i16 + ',' + ah0.b0.g((a70) obj) + '\n');
            i16 = i17;
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.d(string);
        return string;
    }

    public final ArrayList Q3() {
        return (ArrayList) ((oh5.n) this.G).getValue();
    }

    public final void R3(EditText editText) {
        Context context;
        InputMethodManager inputMethodManager = (InputMethodManager) ((editText == null || (context = editText.getContext()) == null) ? null : context.getSystemService("input_method"));
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(editText != null ? editText.getWindowToken() : null, 0);
        }
        View view = this.f431795q;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController", "hideCustomTextEditorInput", "(Landroid/widget/EditText;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController", "hideCustomTextEditorInput", "(Landroid/widget/EditText;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view2 = this.f431804z;
        if (view2 == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController", "hideCustomTextEditorInput", "(Landroid/widget/EditText;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/controller/LiveGiftCustomGiftController", "hideCustomTextEditorInput", "(Landroid/widget/EditText;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void S3() {
        T3();
        this.I = null;
        this.f431790J = null;
        com.tencent.mm.ui.tools.z3 z3Var = this.E;
        if (z3Var != null) {
            z3Var.d();
        }
        this.E = null;
        this.K = null;
    }

    public final void T3() {
        MagicRewardView magicRewardView = this.f431797s;
        if (magicRewardView != null) {
            magicRewardView.h();
        }
        this.f431792n = null;
        this.f431793o = null;
        this.f431796r = null;
        this.f431797s = null;
        this.f431798t = null;
        this.f431799u = null;
        this.f431800v = null;
        this.f431801w = null;
        this.f431802x = null;
        this.f431803y = null;
        this.f431804z = null;
        this.A = null;
        this.B = null;
        this.C = null;
        this.D = null;
        ((kotlinx.coroutines.flow.g3) ((h62.t) business(h62.t.class)).f259305m).i(Boolean.FALSE);
        Q3().clear();
        od2.u2 u2Var = (od2.u2) ((oh5.n) this.F).getValue();
        StringBuilder sb6 = new StringBuilder("release:");
        ArrayList arrayList = u2Var.f318607e;
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j(u2Var.f318606d, sb6.toString(), null);
        if (arrayList.size() > 0) {
            arrayList.clear();
        }
    }

    public final void U3(String str) {
        z52.h hVar = this.f431790J;
        b70 b70VarJ0 = hVar != null ? hVar.J0() : null;
        float fA = z52.h.J1.a(str, b70VarJ0 != null ? b70VarJ0.getList(0) : null, b70VarJ0 != null ? (d70) b70VarJ0.getCustom(1) : null);
        z52.h hVar2 = this.f431790J;
        float f16 = (hVar2 != null ? hVar2.field_price : 0.0f) + fA;
        com.tencent.mm.sdk.platformtools.m2.j(this.f431791m, str + " setCustomGiftPrice totalPrice:" + f16 + ",componentPrice:" + fA, null);
        TextView textView = this.f431799u;
        if (textView != null) {
            textView.setText(String.valueOf((int) f16));
        }
        if (f16 <= 0.0f) {
            ViewGroup viewGroup = this.f431798t;
            if (viewGroup != null) {
                viewGroup.setVisibility(4);
            }
            ViewGroup viewGroup2 = this.f431800v;
            if (viewGroup2 == null) {
                return;
            }
            viewGroup2.setVisibility(4);
            return;
        }
        ViewGroup viewGroup3 = this.f431798t;
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(0);
        }
        if (fA <= 0.0f) {
            ViewGroup viewGroup4 = this.f431800v;
            if (viewGroup4 == null) {
                return;
            }
            viewGroup4.setVisibility(4);
            return;
        }
        TextView textView2 = this.f431801w;
        if (textView2 != null) {
            textView2.setText(String.valueOf((int) fA));
        }
        ViewGroup viewGroup5 = this.f431800v;
        if (viewGroup5 == null) {
            return;
        }
        viewGroup5.setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void V3(android.view.View r22, java.lang.String r23, java.lang.String r24) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 596
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.th.V3(android.view.View, java.lang.String, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0502  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0662  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void W3(z52.h r25, android.view.ViewGroup r26) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1666
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.th.W3(z52.h, android.view.ViewGroup):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f431791m, "onLiveActivate", null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ((kotlinx.coroutines.flow.g3) ((h62.t) business(h62.t.class)).f259305m).i(Boolean.FALSE);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        S3();
        this.H = null;
        h62.t tVar = (h62.t) business(h62.t.class);
        String source = this.f431791m + "_onViewUnmount";
        tVar.getClass();
        kotlin.jvm.internal.o.g(source, "source");
        kk2.z zVar = tVar.f259304i;
        if (zVar != null) {
            zVar.b(source, mk2.c.f305685e);
        }
    }
}

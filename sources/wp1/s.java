package wp1;

import android.text.Editable;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.component.editor.EditorUI;
import com.tencent.mm.plugin.component.editor.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.plugin.component.editor.t1;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public class s implements a {

    /* renamed from: J, reason: collision with root package name */
    public static volatile s f394197J;
    public static boolean K;

    /* renamed from: a, reason: collision with root package name */
    public boolean f394198a = true;

    /* renamed from: b, reason: collision with root package name */
    public int f394199b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f394200c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f394201d = 14;

    /* renamed from: e, reason: collision with root package name */
    public int f394202e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f394203f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f394204g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f394205h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f394206i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f394207j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f394208k = 0;

    /* renamed from: l, reason: collision with root package name */
    public int f394209l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f394210m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int[] f394211n = null;

    /* renamed from: o, reason: collision with root package name */
    public int[] f394212o = null;

    /* renamed from: p, reason: collision with root package name */
    public int[] f394213p = null;

    /* renamed from: q, reason: collision with root package name */
    public int[] f394214q = null;

    /* renamed from: r, reason: collision with root package name */
    public PopupWindow f394215r = null;

    /* renamed from: s, reason: collision with root package name */
    public PopupWindow f394216s = null;

    /* renamed from: t, reason: collision with root package name */
    public PopupWindow f394217t = null;

    /* renamed from: u, reason: collision with root package name */
    public PopupWindow f394218u = null;

    /* renamed from: v, reason: collision with root package name */
    public up1.a f394219v = null;

    /* renamed from: w, reason: collision with root package name */
    public e f394220w = null;

    /* renamed from: x, reason: collision with root package name */
    public c f394221x = null;

    /* renamed from: y, reason: collision with root package name */
    public e4 f394222y = null;

    /* renamed from: z, reason: collision with root package name */
    public e4 f394223z = null;
    public q3 A = null;
    public TextView B = null;
    public TextView C = null;
    public TextView D = null;
    public TextView E = null;
    public TextView F = null;
    public TextView G = null;
    public TextView H = null;
    public TextView I = null;

    public s() {
        K = false;
    }

    public static boolean a(s sVar) {
        if (sVar.m() != 3) {
            return false;
        }
        for (int i16 = sVar.f394220w.f394178a; i16 <= sVar.f394220w.f394180c; i16++) {
            qp1.a aVarL = vp1.d.q().l(i16);
            if (aVarL != null && aVarL.b() == 4 && ((qp1.n) aVarL).f338735w.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static s h() {
        if (f394197J == null) {
            synchronized (vp1.d.class) {
                if (f394197J == null) {
                    f394197J = new s();
                }
            }
        }
        return f394197J;
    }

    public void A(boolean z16, boolean z17, long j16) {
        if (K) {
            n();
            p();
            E(true, 50L);
            x(z16);
            this.A.postDelayed(new k(this, z17), j16);
        }
    }

    public final boolean B(int i16, RecyclerView recyclerView, PopupWindow popupWindow, int i17, int i18) {
        int iA;
        if (K && recyclerView != null && popupWindow != null && i18 >= k(recyclerView)) {
            int i19 = this.f394207j;
            up1.a aVar = this.f394219v;
            if (aVar != null) {
                EditorUI editorUI = (EditorUI) aVar;
                iA = (editorUI.f91088t ? d2.a(editorUI) : 0) + ((EditorUI) this.f394219v).U6();
            } else {
                iA = 0;
            }
            if (i18 <= i19 - iA) {
                if (popupWindow.isShowing()) {
                    popupWindow.update(i17, i18, -1, -1, false);
                    u(i16, i17, i18);
                } else {
                    popupWindow.showAtLocation(recyclerView, 0, i17, i18);
                    u(i16, i17, i18);
                }
                if (i16 != 2) {
                    return true;
                }
                e4 e4Var = this.f394223z;
                if (e4Var == null) {
                    this.f394223z = new e4(new l(this), false);
                } else {
                    e4Var.d();
                }
                this.f394223z.c(3000L, 0L);
                return true;
            }
        }
        return false;
    }

    public final boolean C(RecyclerView recyclerView, int i16, int i17) {
        int iA;
        if (K && recyclerView != null && this.f394218u != null && i17 >= k(recyclerView)) {
            int i18 = this.f394207j;
            up1.a aVar = this.f394219v;
            if (aVar != null) {
                EditorUI editorUI = (EditorUI) aVar;
                iA = (editorUI.f91088t ? d2.a(editorUI) : 0) + ((EditorUI) this.f394219v).U6();
            } else {
                iA = 0;
            }
            if (i17 <= i18 - iA) {
                if (this.f394218u.isShowing()) {
                    this.f394218u.update(i16, i17, -1, -1, false);
                    return true;
                }
                this.f394218u.showAtLocation(recyclerView, 0, i16, i17);
                return true;
            }
        }
        return false;
    }

    public void D(View view, View view2, View view3, int i16) {
        if (!K || view == null || view2 == null || view3 == null || this.f394220w == null) {
            return;
        }
        int iG = g(i16);
        if (iG == 0) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(4);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (iG == 1) {
            e eVar = this.f394220w;
            if (eVar.f394179b == eVar.f394181d) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(view, arrayList5.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(4);
            Collections.reverse(arrayList6);
            ie0.a.d(view2, arrayList6.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(4);
            Collections.reverse(arrayList7);
            ie0.a.d(view3, arrayList7.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (iG == 2) {
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList8.add(0);
            Collections.reverse(arrayList8);
            ie0.a.d(view, arrayList8.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(0);
            Collections.reverse(arrayList9);
            ie0.a.d(view2, arrayList9.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(0);
            Collections.reverse(arrayList10);
            ie0.a.d(view3, arrayList10.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (iG == 3) {
            if (this.f394220w.f394181d == 0) {
                ArrayList arrayList11 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList11.add(8);
                Collections.reverse(arrayList11);
                ie0.a.d(view, arrayList11.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList11.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList12 = new ArrayList();
                arrayList12.add(4);
                Collections.reverse(arrayList12);
                ie0.a.d(view2, arrayList12.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList12.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList13 = new ArrayList();
                arrayList13.add(4);
                Collections.reverse(arrayList13);
                ie0.a.d(view3, arrayList13.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList13.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ArrayList arrayList14 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList14.add(0);
            Collections.reverse(arrayList14);
            ie0.a.d(view, arrayList14.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList14.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList15 = new ArrayList();
            arrayList15.add(0);
            Collections.reverse(arrayList15);
            ie0.a.d(view2, arrayList15.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList15.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList16 = new ArrayList();
            arrayList16.add(4);
            Collections.reverse(arrayList16);
            ie0.a.d(view3, arrayList16.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList16.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (iG != 4) {
            ArrayList arrayList17 = new ArrayList();
            ThreadLocal threadLocal7 = je0.c.f279565a;
            arrayList17.add(8);
            Collections.reverse(arrayList17);
            ie0.a.d(view, arrayList17.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList17.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList18 = new ArrayList();
            arrayList18.add(4);
            Collections.reverse(arrayList18);
            ie0.a.d(view2, arrayList18.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList18.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList19 = new ArrayList();
            arrayList19.add(4);
            Collections.reverse(arrayList19);
            ie0.a.d(view3, arrayList19.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList19.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (this.f394220w.f394179b == 0) {
            ArrayList arrayList20 = new ArrayList();
            ThreadLocal threadLocal8 = je0.c.f279565a;
            arrayList20.add(0);
            Collections.reverse(arrayList20);
            ie0.a.d(view, arrayList20.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList20.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList21 = new ArrayList();
            arrayList21.add(4);
            Collections.reverse(arrayList21);
            ie0.a.d(view2, arrayList21.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList21.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList22 = new ArrayList();
            arrayList22.add(0);
            Collections.reverse(arrayList22);
            ie0.a.d(view3, arrayList22.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList22.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList23 = new ArrayList();
        ThreadLocal threadLocal9 = je0.c.f279565a;
        arrayList23.add(8);
        Collections.reverse(arrayList23);
        ie0.a.d(view, arrayList23.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList23.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList24 = new ArrayList();
        arrayList24.add(4);
        Collections.reverse(arrayList24);
        ie0.a.d(view2, arrayList24.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList24.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList25 = new ArrayList();
        arrayList25.add(4);
        Collections.reverse(arrayList25);
        ie0.a.d(view3, arrayList25.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList25.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void E(boolean z16, long j16) {
        q3 q3Var;
        if (!K || (q3Var = this.A) == null) {
            return;
        }
        q3Var.postDelayed(new j(this, z16), j16);
    }

    public final int F(int i16, int i17, int i18) {
        boolean zV;
        int i19;
        int i26;
        if (!K) {
            return 0;
        }
        if (i16 == 2) {
            zV = v(i17, i18, i17, i18);
        } else if (i16 == 3) {
            e eVar = this.f394220w;
            if (eVar == null || i17 > (i19 = eVar.f394180c) || (i17 == i19 && i18 >= eVar.f394181d)) {
                return 1;
            }
            zV = v(i17, i18, i19, eVar.f394181d);
        } else {
            if (i16 != 4) {
                return 0;
            }
            e eVar2 = this.f394220w;
            if (eVar2 == null || i17 < (i26 = eVar2.f394178a) || (i17 == i26 && i18 <= eVar2.f394179b)) {
                return 1;
            }
            zV = v(i26, eVar2.f394179b, i17, i18);
        }
        return zV ? 3 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0153  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G(boolean r19) {
        /*
            Method dump skipped, instructions count: 603
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wp1.s.G(boolean):void");
    }

    public final void b() {
        up1.a aVar = this.f394219v;
        if (aVar != null) {
            ((EditorUI) aVar).S6();
        }
    }

    public void c() {
        if (K) {
            v(-1, -1, -1, -1);
            E(true, 0L);
            n();
            p();
        }
    }

    public void d() {
        m2.j("MicroMsg.Editor.EditorSelectManager", "deleteSelectedData", null);
        if (!K) {
            m2.e("MicroMsg.Editor.EditorSelectManager", "deleteSelectedData: not init", null);
            return;
        }
        p();
        int iM = m();
        if (iM == 2) {
            f(true, null, "");
        } else if (iM == 3) {
            e(true, null, "");
        } else {
            m2.e("MicroMsg.Editor.EditorSelectManager", "deleteSelectedData: not in select", null);
            r();
        }
    }

    public final ArrayList e(boolean z16, ArrayList arrayList, String str) {
        int i16;
        boolean z17;
        int i17;
        int i18;
        up1.a aVar;
        e eVarL = l();
        c();
        ArrayList arrayList2 = new ArrayList();
        if (eVarL.a() != 3) {
            m2.e("MicroMsg.Editor.EditorSelectManager", "getAndProcessSelectedDataInMultiSelect: incorrect select", null);
            return null;
        }
        int i19 = eVarL.f394178a;
        int i26 = eVarL.f394180c;
        while (true) {
            i16 = 0;
            if (i26 < eVarL.f394178a) {
                break;
            }
            qp1.a aVarL = vp1.d.q().l(i26);
            if (aVarL != null) {
                if (i26 == eVarL.f394180c && aVarL.b() == 1) {
                    qp1.l lVar = (qp1.l) aVarL;
                    SpannableStringBuilder spannableStringBuilderS = s(lVar, 0, eVarL.f394181d, false, z16, "", false);
                    if (!x8.J0(spannableStringBuilderS)) {
                        qp1.l lVar2 = new qp1.l();
                        lVar2.f338724s = tp1.c.a(spannableStringBuilderS);
                        lVar2.f338699c = -1;
                        lVar2.f338698b = false;
                        arrayList2.add(lVar2);
                    }
                    if (z16 && x8.K0(lVar.f338724s)) {
                        vp1.d.q().w(i26, true);
                    }
                } else if (i26 == eVarL.f394178a && aVarL.b() == 1) {
                    qp1.l lVar3 = (qp1.l) aVarL;
                    SpannableStringBuilder spannableStringBuilderS2 = s(lVar3, eVarL.f394179b, 0, true, z16, "", false);
                    if (!x8.J0(spannableStringBuilderS2)) {
                        qp1.l lVar4 = new qp1.l();
                        lVar4.f338724s = tp1.c.a(spannableStringBuilderS2);
                        lVar4.f338699c = -1;
                        lVar4.f338698b = false;
                        arrayList2.add(lVar4);
                    }
                    if (z16 && x8.K0(lVar3.f338724s)) {
                        vp1.d.q().w(i26, true);
                    } else {
                        i19++;
                    }
                } else {
                    arrayList2.add(t1.a(aVarL));
                    if (z16) {
                        vp1.d.q().w(i26, true);
                    }
                }
            }
            i26--;
        }
        if (z16) {
            int i27 = i19 - 1;
            int size = i19 + 1;
            if (arrayList == null || arrayList.size() <= 0) {
                qp1.l lVar5 = new qp1.l();
                lVar5.f338724s = str != null ? str : "";
                lVar5.f338698b = false;
                lVar5.f338699c = -1;
                z17 = true;
                vp1.d.q().a(i19, lVar5, true);
            } else {
                vp1.d dVarQ = vp1.d.q();
                dVarQ.getClass();
                if (arrayList.size() > 0) {
                    synchronized (dVarQ) {
                        if (dVarQ.f385312a != null) {
                            i17 = i19;
                            i18 = 0;
                            while (i16 < arrayList.size() && i17 >= 0 && i17 <= dVarQ.f385312a.size()) {
                                qp1.a aVar2 = (qp1.a) arrayList.get(i16);
                                if (aVar2 != null) {
                                    dVarQ.u(aVar2);
                                    dVarQ.f385312a.add(i17, aVar2);
                                    i18++;
                                    i17++;
                                    dVarQ.C(aVar2, true);
                                }
                                i16++;
                            }
                            i16 = 1;
                        } else {
                            i17 = i19;
                            i18 = 0;
                        }
                    }
                    if (i16 != 0 && (aVar = dVarQ.f385313b) != null) {
                        aVar.l0(i17 - i18, i18);
                    }
                }
                size = i19 + arrayList.size();
                z17 = true;
            }
            vp1.d.q().d(i27, size, z17);
        }
        Collections.reverse(arrayList2);
        return arrayList2;
    }

    public final SpannableStringBuilder f(boolean z16, ArrayList arrayList, String str) {
        ArrayList arrayList2;
        e eVarL = l();
        c();
        int iA = eVarL.a();
        if (iA != 1 && iA != 2) {
            m2.e("MicroMsg.Editor.EditorSelectManager", "getAndProcessSelectedDataInSingleSelect: incorrect select", null);
            return null;
        }
        qp1.a aVarL = vp1.d.q().l(eVarL.f394178a);
        if (aVarL == null) {
            m2.e("MicroMsg.Editor.EditorSelectManager", "getAndProcessSelectedDataInSingleSelect: item is null", null);
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (aVarL.b() == 1) {
            if (z16 && arrayList != null && arrayList.size() > 0) {
                SpannableStringBuilder spannableStringBuilderS = s((qp1.l) aVarL, eVarL.f394179b, eVarL.f394181d, false, false, "", true);
                vp1.d.q().t(arrayList, 0, eVarL.f394178a, eVarL.f394179b, eVarL.f394181d, true, true);
                vp1.d dVarQ = vp1.d.q();
                int i16 = eVarL.f394178a;
                dVarQ.d(i16, arrayList.size() + i16 + 1, true);
                return spannableStringBuilderS;
            }
            SpannableStringBuilder spannableStringBuilderS2 = s((qp1.l) aVarL, eVarL.f394179b, eVarL.f394181d, false, z16, str, true);
            up1.a aVar = this.f394219v;
            if (aVar != null) {
                aVar.f3(eVarL.f394178a, 0L);
            }
            if (!z16) {
                return spannableStringBuilderS2;
            }
            vp1.d.q().v();
            return spannableStringBuilderS2;
        }
        if (iA != 1 || !z16) {
            return spannableStringBuilder;
        }
        int i17 = eVarL.f394179b == 0 ? 1 : 2;
        if (arrayList != null && arrayList.size() > 0) {
            arrayList2 = arrayList;
        } else {
            if (x8.K0(str)) {
                return spannableStringBuilder;
            }
            arrayList2 = new ArrayList();
            qp1.l lVar = new qp1.l();
            lVar.f338724s = str;
            lVar.f338698b = false;
            lVar.f338699c = -1;
            arrayList2.add(lVar);
        }
        vp1.d.q().t(arrayList2, i17, eVarL.f394178a, eVarL.f394179b, eVarL.f394181d, true, true);
        vp1.d dVarQ2 = vp1.d.q();
        int i18 = eVarL.f394178a;
        dVarQ2.d(i18 - 1, i18 + arrayList2.size() + 1, true);
        return spannableStringBuilder;
    }

    public int g(int i16) {
        e eVar;
        int i17;
        int i18;
        if (K && this.f394220w != null && m() != 0 && i16 >= (i17 = (eVar = this.f394220w).f394178a) && i16 <= (i18 = eVar.f394180c)) {
            if (i16 == i17 && i16 == i18) {
                return 1;
            }
            if (i16 > i17 && i16 < i18) {
                return 2;
            }
            if (i16 == i17 && i16 < i18) {
                return 4;
            }
            if (i16 > i17 && i16 == i18) {
                return 3;
            }
        }
        return 0;
    }

    public final RecyclerView i() {
        up1.a aVar = this.f394219v;
        if (aVar != null) {
            return ((EditorUI) aVar).f91076e;
        }
        return null;
    }

    public final int j() {
        up1.a aVar;
        up1.a aVar2 = this.f394219v;
        int iU6 = 0;
        if (aVar2 != null) {
            EditorUI editorUI = (EditorUI) aVar2;
            if (editorUI.f91088t) {
                iU6 = d2.a(editorUI);
            }
        }
        if (iU6 == 0 && (aVar = this.f394219v) != null) {
            iU6 = ((EditorUI) aVar).U6();
        }
        if (iU6 == 0) {
            iU6 = 150;
        }
        return this.f394207j - iU6;
    }

    public final int k(RecyclerView recyclerView) {
        if (recyclerView != null) {
            recyclerView.getLocationOnScreen(this.f394211n);
            if (q(this.f394211n)) {
                return this.f394211n[1];
            }
        }
        return 150;
    }

    public e l() {
        if (!K) {
            return new e();
        }
        if (this.f394220w == null) {
            this.f394220w = new e();
        }
        e eVar = this.f394220w;
        return new e(eVar.f394178a, eVar.f394179b, eVar.f394180c, eVar.f394181d);
    }

    public int m() {
        if (!K) {
            return 0;
        }
        if (this.f394220w == null) {
            this.f394220w = new e();
        }
        return this.f394220w.a();
    }

    public void n() {
        if (K) {
            o(2);
            o(3);
            o(4);
        }
    }

    public final boolean o(int i16) {
        PopupWindow popupWindow;
        PopupWindow popupWindow2;
        PopupWindow popupWindow3;
        c cVar = this.f394221x;
        if (cVar != null && cVar.f394164a == i16 && cVar.a() == 1) {
            return false;
        }
        if (i16 == 2 && (popupWindow3 = this.f394215r) != null) {
            popupWindow3.dismiss();
            u(2, -1, -1);
        } else if (i16 == 3 && (popupWindow2 = this.f394216s) != null) {
            popupWindow2.dismiss();
            u(3, -1, -1);
        } else {
            if (i16 != 4 || (popupWindow = this.f394217t) == null) {
                return false;
            }
            popupWindow.dismiss();
            u(4, -1, -1);
        }
        return true;
    }

    public void p() {
        PopupWindow popupWindow = this.f394218u;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    public final boolean q(int[] iArr) {
        return (!K || iArr == null || iArr.length != 2 || iArr[0] == -1 || iArr[1] == -1) ? false : true;
    }

    public final void r() {
        up1.a aVar = this.f394219v;
        if (aVar != null) {
            EditorUI editorUI = (EditorUI) aVar;
            co.a.makeText(editorUI.getContext(), editorUI.getString(R.string.hfp), 0).show();
        }
    }

    public final SpannableStringBuilder s(qp1.l lVar, int i16, int i17, boolean z16, boolean z17, String str, boolean z18) {
        Spanned spannedA;
        if (lVar == null) {
            m2.e("MicroMsg.Editor.EditorSelectManager", "processTextDataItem: textDataItem is null", null);
            return null;
        }
        Spanned spannedA2 = tp1.a.a(lVar.f338724s);
        if (spannedA2 == null) {
            m2.e("MicroMsg.Editor.EditorSelectManager", "processTextDataItem: spannedText is null", null);
            return null;
        }
        if (z16) {
            i17 = spannedA2.length();
        }
        if (str == null) {
            str = "";
        }
        if (i16 < 0 || i16 > spannedA2.length() || i17 < 0 || i17 > spannedA2.length() || i16 > i17) {
            m2.e("MicroMsg.Editor.EditorSelectManager", "processTextDataItem: incorrect offset", null);
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) spannedA2.subSequence(0, i16);
        SpannableStringBuilder spannableStringBuilder2 = (SpannableStringBuilder) spannedA2.subSequence(i16, i17);
        SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) spannedA2.subSequence(i17, spannedA2.length());
        if (z17) {
            i17 = spannableStringBuilder.length();
            if (!x8.K0(str) && (spannedA = tp1.a.a(str)) != null) {
                i17 += spannedA.length();
            }
            lVar.f338724s = tp1.c.a(spannableStringBuilder) + str + tp1.c.a(spannableStringBuilder3);
        }
        if (z18) {
            lVar.f338698b = true;
            lVar.f338699c = i17;
        } else {
            lVar.f338698b = false;
            lVar.f338699c = -1;
        }
        return spannableStringBuilder2;
    }

    public final boolean t(View view, boolean z16) {
        if (view == null) {
            return false;
        }
        if (z16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "refreshOperationItem", "(Landroid/view/View;Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "refreshOperationItem", "(Landroid/view/View;Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "refreshOperationItem", "(Landroid/view/View;Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/component/editor/model/nativenote/multiselect/EditorSelectManager", "refreshOperationItem", "(Landroid/view/View;Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return false;
    }

    public final void u(int i16, int i17, int i18) {
        int[] iArr;
        if (K) {
            if (i16 == 2) {
                int[] iArr2 = this.f394212o;
                if (iArr2 == null || iArr2.length != 2) {
                    return;
                }
                iArr2[0] = i17;
                iArr2[1] = i18;
                return;
            }
            if (i16 != 3) {
                if (i16 == 4 && (iArr = this.f394214q) != null && iArr.length == 2) {
                    iArr[0] = i17;
                    iArr[1] = i18;
                    return;
                }
                return;
            }
            int[] iArr3 = this.f394213p;
            if (iArr3 == null || iArr3.length != 2) {
                return;
            }
            iArr3[0] = i17;
            iArr3[1] = i18;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean v(int r4, int r5, int r6, int r7) {
        /*
            r3 = this;
            boolean r0 = wp1.s.K
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            wp1.e r0 = r3.f394220w
            if (r0 != 0) goto L12
            wp1.e r0 = new wp1.e
            r0.<init>(r4, r5, r6, r7)
            r3.f394220w = r0
            goto L2a
        L12:
            int r2 = r0.f394178a
            if (r2 != r4) goto L22
            int r2 = r0.f394179b
            if (r2 != r5) goto L22
            int r2 = r0.f394180c
            if (r2 != r6) goto L22
            int r2 = r0.f394181d
            if (r2 == r7) goto L2b
        L22:
            r0.f394178a = r4
            r0.f394179b = r5
            r0.f394180c = r6
            r0.f394181d = r7
        L2a:
            r1 = 1
        L2b:
            if (r1 == 0) goto L37
            wp1.e r4 = r3.f394220w
            int r5 = r4.f394178a
            int r5 = r4.f394179b
            int r5 = r4.f394180c
            int r4 = r4.f394181d
        L37:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: wp1.s.v(int, int, int, int):boolean");
    }

    public final void w(TextView textView, int i16) {
        if (textView != null) {
            textView.setTextSize(1, i16);
        }
    }

    public void x(boolean z16) {
        if (K) {
            RecyclerView recyclerViewI = i();
            int iM = m();
            if (recyclerViewI == null || iM == 0 || (iM == 1 && !z16)) {
                n();
                return;
            }
            View viewB = t.b(recyclerViewI, this.f394220w.f394178a);
            View viewB2 = t.b(recyclerViewI, this.f394220w.f394180c);
            if (iM == 1) {
                o(3);
                o(4);
                y(2, recyclerViewI, viewB, this.f394220w.f394179b);
            } else {
                o(2);
                y(3, recyclerViewI, viewB, this.f394220w.f394179b);
                y(4, recyclerViewI, viewB2, this.f394220w.f394181d);
            }
        }
    }

    public final void y(int i16, RecyclerView recyclerView, View view, int i17) {
        int i18;
        WXRTEditText wXRTEditText;
        if (!K || recyclerView == null) {
            return;
        }
        d dVarA = t.a(view);
        if (dVarA == null) {
            o(i16);
            return;
        }
        boolean zB = false;
        WXRTEditText wXRTEditText2 = dVarA.f394175a;
        if (wXRTEditText2 == null) {
            wXRTEditText2 = dVarA.f394176b;
            if (wXRTEditText2 != null && (wXRTEditText = dVarA.f394177c) != null) {
                if (i17 != 0) {
                    if (i17 == 1) {
                        wXRTEditText2 = wXRTEditText;
                    }
                }
                i18 = 0;
            }
            wXRTEditText2 = null;
            i18 = i17;
        } else {
            i18 = i17;
        }
        if (wXRTEditText2 == null) {
            o(i16);
            return;
        }
        Editable text = wXRTEditText2.getText();
        if (text == null || i18 < 0 || i18 > text.length()) {
            o(i16);
            return;
        }
        Layout layout = wXRTEditText2.getLayout();
        if (layout == null) {
            o(i16);
            return;
        }
        float primaryHorizontal = layout.getPrimaryHorizontal(i18) + wXRTEditText2.getPaddingLeft();
        float paddingTop = wXRTEditText2.getPaddingTop() + layout.getLineTop(layout.getLineForOffset(i18));
        if (wXRTEditText2.getEditTextType() != 0) {
            paddingTop = (paddingTop + wXRTEditText2.getHeight()) - this.f394199b;
            if (i16 == 3) {
                primaryHorizontal += this.f394210m;
            } else if (i16 == 4) {
                primaryHorizontal -= this.f394210m;
            }
        }
        wXRTEditText2.getLocationOnScreen(new int[2]);
        if (i16 == 2) {
            zB = B(2, recyclerView, this.f394215r, (int) ((r8[0] + primaryHorizontal) - this.f394209l), (int) (r8[1] + paddingTop));
        } else if (i16 == 3) {
            zB = B(3, recyclerView, this.f394216s, (int) ((r8[0] + primaryHorizontal) - r4.getWidth()), (int) (r8[1] + paddingTop));
        } else if (i16 == 4) {
            zB = B(4, recyclerView, this.f394217t, (int) (r8[0] + primaryHorizontal), (int) (r8[1] + paddingTop));
        }
        if (zB) {
            return;
        }
        o(i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x025a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z(boolean r18) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: wp1.s.z(boolean):void");
    }
}

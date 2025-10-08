package ul4;

import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI;
import com.tencent.mm.sdk.platformtools.d2;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;

/* loaded from: classes13.dex */
public class u implements a {
    public static volatile u L;
    public static boolean M;

    /* renamed from: a, reason: collision with root package name */
    public boolean f374104a = true;

    /* renamed from: b, reason: collision with root package name */
    public int f374105b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f374106c = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f374107d = 14;

    /* renamed from: e, reason: collision with root package name */
    public int f374108e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f374109f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f374110g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f374111h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f374112i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f374113j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f374114k = 0;

    /* renamed from: l, reason: collision with root package name */
    public int f374115l = 0;

    /* renamed from: m, reason: collision with root package name */
    public int f374116m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int[] f374117n = null;

    /* renamed from: o, reason: collision with root package name */
    public int[] f374118o = null;

    /* renamed from: p, reason: collision with root package name */
    public int[] f374119p = null;

    /* renamed from: q, reason: collision with root package name */
    public int[] f374120q = null;

    /* renamed from: r, reason: collision with root package name */
    public PopupWindow f374121r = null;

    /* renamed from: s, reason: collision with root package name */
    public PopupWindow f374122s = null;

    /* renamed from: t, reason: collision with root package name */
    public PopupWindow f374123t = null;

    /* renamed from: u, reason: collision with root package name */
    public PopupWindow f374124u = null;

    /* renamed from: v, reason: collision with root package name */
    public sl4.a f374125v = null;

    /* renamed from: w, reason: collision with root package name */
    public e f374126w = null;

    /* renamed from: x, reason: collision with root package name */
    public c f374127x = null;

    /* renamed from: y, reason: collision with root package name */
    public e4 f374128y = null;

    /* renamed from: z, reason: collision with root package name */
    public e4 f374129z = null;
    public q3 A = null;
    public TextView B = null;
    public TextView C = null;
    public TextView D = null;
    public TextView E = null;
    public TextView F = null;
    public TextView G = null;
    public TextView H = null;
    public TextView I = null;

    /* renamed from: J, reason: collision with root package name */
    public TextView f374103J = null;
    public TextView K = null;

    public u() {
        M = false;
    }

    public static boolean a(u uVar) {
        if (uVar.m() != 3) {
            return false;
        }
        for (int i16 = uVar.f374126w.f374081a; i16 <= uVar.f374126w.f374083c; i16++) {
            pl4.c cVarL = ((NoteEditorUI) uVar.f374125v).C1.l(i16);
            if (cVarL != null && cVarL.c() == 4 && ((pl4.l) cVarL).f328373x.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static u h() {
        if (L == null) {
            synchronized (tl4.d.class) {
                if (L == null) {
                    L = new u();
                }
            }
        }
        return L;
    }

    public void A(boolean z16) {
        if (M) {
            RecyclerView recyclerViewI = i();
            int iM = m();
            if (recyclerViewI == null || iM == 0 || (iM == 1 && !z16)) {
                n();
                return;
            }
            View viewB = v.b(recyclerViewI, this.f374126w.f374081a);
            View viewB2 = v.b(recyclerViewI, this.f374126w.f374083c);
            if (iM == 1) {
                o(3);
                o(4);
                B(2, recyclerViewI, viewB, this.f374126w.f374082b);
            } else {
                o(2);
                B(3, recyclerViewI, viewB, this.f374126w.f374082b);
                B(4, recyclerViewI, viewB2, this.f374126w.f374084d);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void B(int r10, androidx.recyclerview.widget.RecyclerView r11, android.view.View r12, int r13) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ul4.u.B(int, androidx.recyclerview.widget.RecyclerView, android.view.View, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x027d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C(boolean r18) {
        /*
            Method dump skipped, instructions count: 721
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ul4.u.C(boolean):void");
    }

    public void D(boolean z16, boolean z17, long j16) {
        if (M) {
            n();
            p();
            I(true, 50L);
            A(z16);
            this.A.postDelayed(new m(this, z17), j16);
        }
    }

    public final boolean E(int i16, RecyclerView recyclerView, PopupWindow popupWindow, int i17, int i18) {
        int i19;
        if (M && recyclerView != null && popupWindow != null && i18 >= k(recyclerView)) {
            int i26 = this.f374113j;
            sl4.a aVar = this.f374125v;
            if (aVar != null) {
                NoteEditorUI noteEditorUI = (NoteEditorUI) aVar;
                int iA = noteEditorUI.P ? d2.a(noteEditorUI) : 0;
                NoteEditorUI noteEditorUI2 = (NoteEditorUI) this.f374125v;
                FrameLayout frameLayout = noteEditorUI2.f177950q;
                int i27 = (frameLayout == null || frameLayout.getVisibility() != 0) ? 0 : noteEditorUI2.f177963w1 + 0;
                View view = noteEditorUI2.T;
                if (view != null && view.getVisibility() == 0) {
                    i27 += noteEditorUI2.f177963w1;
                }
                i19 = iA + i27;
            } else {
                i19 = 0;
            }
            if (i18 <= i26 - i19) {
                if (popupWindow.isShowing()) {
                    popupWindow.update(i17, i18, -1, -1, false);
                    x(i16, i17, i18);
                } else {
                    popupWindow.showAtLocation(recyclerView, 0, i17, i18);
                    x(i16, i17, i18);
                }
                if (i16 != 2) {
                    return true;
                }
                e4 e4Var = this.f374129z;
                if (e4Var == null) {
                    this.f374129z = new e4(new n(this), false);
                } else {
                    e4Var.d();
                }
                this.f374129z.c(3000L, 0L);
                return true;
            }
        }
        return false;
    }

    public final boolean F(RecyclerView recyclerView, int i16, int i17) {
        int i18;
        if (M && recyclerView != null && this.f374124u != null && i17 >= k(recyclerView)) {
            int i19 = this.f374113j;
            sl4.a aVar = this.f374125v;
            if (aVar != null) {
                NoteEditorUI noteEditorUI = (NoteEditorUI) aVar;
                int iA = noteEditorUI.P ? d2.a(noteEditorUI) : 0;
                NoteEditorUI noteEditorUI2 = (NoteEditorUI) this.f374125v;
                FrameLayout frameLayout = noteEditorUI2.f177950q;
                int i26 = (frameLayout == null || frameLayout.getVisibility() != 0) ? 0 : noteEditorUI2.f177963w1 + 0;
                View view = noteEditorUI2.T;
                if (view != null && view.getVisibility() == 0) {
                    i26 += noteEditorUI2.f177963w1;
                }
                i18 = iA + i26;
            } else {
                i18 = 0;
            }
            if (i17 <= i19 - i18) {
                if (this.f374124u.isShowing()) {
                    this.f374124u.update(i16, i17, -1, -1, false);
                    return true;
                }
                this.f374124u.showAtLocation(recyclerView, 0, i16, i17);
                return true;
            }
        }
        return false;
    }

    public void G(d dVar, View view, boolean z16) {
        if (dVar == null) {
            return;
        }
        WXRTEditText wXRTEditText = dVar.f374075a;
        if (wXRTEditText != null) {
            if (z16) {
                wXRTEditText.postInvalidate();
            }
        } else {
            if (dVar.f374078d != null) {
                H(dVar.f374080f, (LinearLayout) view.findViewById(R.id.kn7), (LinearLayout) view.findViewById(R.id.f42563kn1), dVar.f374078d.getPosInDataList());
                return;
            }
            WXRTEditText wXRTEditText2 = dVar.f374076b;
            if (wXRTEditText2 == null || dVar.f374077c == null) {
                return;
            }
            H((LinearLayout) view.findViewById(R.id.kmx), (LinearLayout) view.findViewById(R.id.kn7), (LinearLayout) view.findViewById(R.id.f42563kn1), wXRTEditText2.getPosInDataList());
        }
    }

    public final void H(View view, View view2, View view3, int i16) {
        if (!M || view == null || view2 == null || view3 == null || this.f374126w == null) {
            return;
        }
        int iG = g(i16);
        if (iG == 0) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(4);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(4);
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (iG == 1) {
            e eVar = this.f374126w;
            if (eVar.f374082b == eVar.f374084d) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            } else {
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(view, arrayList5.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ArrayList arrayList6 = new ArrayList();
            arrayList6.add(4);
            Collections.reverse(arrayList6);
            ie0.a.d(view2, arrayList6.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(4);
            Collections.reverse(arrayList7);
            ie0.a.d(view3, arrayList7.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (iG == 2) {
            ArrayList arrayList8 = new ArrayList();
            ThreadLocal threadLocal4 = je0.c.f279565a;
            arrayList8.add(0);
            Collections.reverse(arrayList8);
            ie0.a.d(view, arrayList8.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(0);
            Collections.reverse(arrayList9);
            ie0.a.d(view2, arrayList9.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList10 = new ArrayList();
            arrayList10.add(0);
            Collections.reverse(arrayList10);
            ie0.a.d(view3, arrayList10.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList10.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (iG == 3) {
            if (this.f374126w.f374084d == 0) {
                ArrayList arrayList11 = new ArrayList();
                ThreadLocal threadLocal5 = je0.c.f279565a;
                arrayList11.add(8);
                Collections.reverse(arrayList11);
                ie0.a.d(view, arrayList11.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList11.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList12 = new ArrayList();
                arrayList12.add(4);
                Collections.reverse(arrayList12);
                ie0.a.d(view2, arrayList12.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList12.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                ArrayList arrayList13 = new ArrayList();
                arrayList13.add(4);
                Collections.reverse(arrayList13);
                ie0.a.d(view3, arrayList13.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList13.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ArrayList arrayList14 = new ArrayList();
            ThreadLocal threadLocal6 = je0.c.f279565a;
            arrayList14.add(0);
            Collections.reverse(arrayList14);
            ie0.a.d(view, arrayList14.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList14.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList15 = new ArrayList();
            arrayList15.add(0);
            Collections.reverse(arrayList15);
            ie0.a.d(view2, arrayList15.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList15.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList16 = new ArrayList();
            arrayList16.add(4);
            Collections.reverse(arrayList16);
            ie0.a.d(view3, arrayList16.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList16.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (iG != 4) {
            ArrayList arrayList17 = new ArrayList();
            ThreadLocal threadLocal7 = je0.c.f279565a;
            arrayList17.add(8);
            Collections.reverse(arrayList17);
            ie0.a.d(view, arrayList17.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList17.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList18 = new ArrayList();
            arrayList18.add(4);
            Collections.reverse(arrayList18);
            ie0.a.d(view2, arrayList18.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList18.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList19 = new ArrayList();
            arrayList19.add(4);
            Collections.reverse(arrayList19);
            ie0.a.d(view3, arrayList19.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList19.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (this.f374126w.f374082b == 0) {
            ArrayList arrayList20 = new ArrayList();
            ThreadLocal threadLocal8 = je0.c.f279565a;
            arrayList20.add(0);
            Collections.reverse(arrayList20);
            ie0.a.d(view, arrayList20.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList20.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList21 = new ArrayList();
            arrayList21.add(4);
            Collections.reverse(arrayList21);
            ie0.a.d(view2, arrayList21.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList21.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList22 = new ArrayList();
            arrayList22.add(0);
            Collections.reverse(arrayList22);
            ie0.a.d(view3, arrayList22.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList22.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList23 = new ArrayList();
        ThreadLocal threadLocal9 = je0.c.f279565a;
        arrayList23.add(8);
        Collections.reverse(arrayList23);
        ie0.a.d(view, arrayList23.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList23.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList24 = new ArrayList();
        arrayList24.add(4);
        Collections.reverse(arrayList24);
        ie0.a.d(view2, arrayList24.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList24.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList25 = new ArrayList();
        arrayList25.add(4);
        Collections.reverse(arrayList25);
        ie0.a.d(view3, arrayList25.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList25.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "updateCoverViewInOtherItem", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void I(boolean z16, long j16) {
        q3 q3Var;
        if (!M || (q3Var = this.A) == null) {
            return;
        }
        q3Var.postDelayed(new l(this, z16), j16);
    }

    public final int J(int i16, int i17, int i18) {
        boolean zY;
        int i19;
        int i26;
        if (!M) {
            return 0;
        }
        if (i16 == 2) {
            zY = y(i17, i18, i17, i18);
        } else if (i16 == 3) {
            e eVar = this.f374126w;
            if (eVar == null || i17 > (i19 = eVar.f374083c) || (i17 == i19 && i18 >= eVar.f374084d)) {
                return 1;
            }
            zY = y(i17, i18, i19, eVar.f374084d);
        } else {
            if (i16 != 4) {
                return 0;
            }
            e eVar2 = this.f374126w;
            if (eVar2 == null || i17 < (i26 = eVar2.f374081a) || (i17 == i26 && i18 <= eVar2.f374082b)) {
                return 1;
            }
            zY = y(i26, eVar2.f374082b, i17, i18);
        }
        return zY ? 3 : 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0218  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K(boolean r19) {
        /*
            Method dump skipped, instructions count: 805
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ul4.u.K(boolean):void");
    }

    public final void b() {
        sl4.a aVar = this.f374125v;
        if (aVar != null) {
            ((NoteEditorUI) aVar).e7();
        }
    }

    public void c() {
        if (M) {
            y(-1, -1, -1, -1);
            I(true, 0L);
            n();
            p();
        }
    }

    public void d() {
        m2.j("NoteSelectManager", "deleteSelectedData", null);
        if (!M) {
            m2.e("NoteSelectManager", "deleteSelectedData: not init", null);
            return;
        }
        p();
        int iM = m();
        if (iM == 2) {
            f(true, null, "");
        } else if (iM == 3) {
            e(true, null, "");
        } else {
            m2.e("NoteSelectManager", "deleteSelectedData: not in select", null);
            s();
        }
    }

    public final ArrayList e(boolean z16, final ArrayList arrayList, String str) {
        boolean z17;
        Object obj;
        e eVarL = l();
        c();
        ArrayList arrayList2 = new ArrayList();
        Object obj2 = null;
        if (eVarL.a() != 3) {
            m2.e("NoteSelectManager", "getAndProcessSelectedDataInMultiSelect: incorrect select", null);
            return null;
        }
        int i16 = eVarL.f374081a;
        int i17 = eVarL.f374083c;
        while (i17 >= eVarL.f374081a) {
            pl4.c cVarL = ((NoteEditorUI) this.f374125v).C1.l(i17);
            if (cVarL == null) {
                obj = obj2;
            } else if (i17 == eVarL.f374083c && cVarL.c() == 1) {
                pl4.i iVar = (pl4.i) cVarL;
                SpannableStringBuilder spannableStringBuilderU = u(iVar, 0, eVarL.f374084d, false, z16, "", false);
                if (!x8.J0(spannableStringBuilderU)) {
                    pl4.i iVar2 = new pl4.i();
                    iVar2.f328407s = rl4.c.b(spannableStringBuilderU);
                    iVar2.f328357c = -1;
                    iVar2.f328356b = false;
                    arrayList2.add(iVar2);
                }
                if (z16 && x8.K0(iVar.f328407s)) {
                    ((NoteEditorUI) this.f374125v).C1.z(i17, true, null);
                }
                obj = null;
            } else if (i17 == eVarL.f374081a && cVarL.c() == 1) {
                pl4.i iVar3 = (pl4.i) cVarL;
                SpannableStringBuilder spannableStringBuilderU2 = u(iVar3, eVarL.f374082b, 0, true, z16, "", false);
                if (!x8.J0(spannableStringBuilderU2)) {
                    pl4.i iVar4 = new pl4.i();
                    iVar4.f328407s = rl4.c.b(spannableStringBuilderU2);
                    iVar4.f328357c = -1;
                    iVar4.f328356b = false;
                    arrayList2.add(iVar4);
                }
                if (z16 && x8.K0(iVar3.f328407s)) {
                    obj = null;
                    ((NoteEditorUI) this.f374125v).C1.z(i17, true, null);
                } else {
                    obj = null;
                    i16++;
                }
            } else {
                obj = null;
                arrayList2.add(xl4.c.a(cVarL, eVarL));
                if (z16) {
                    ((NoteEditorUI) this.f374125v).C1.z(i17, true, eVarL);
                }
            }
            i17--;
            obj2 = obj;
        }
        if (z16) {
            int i18 = i16 - 1;
            int size = i16 + 1;
            if (arrayList == null || arrayList.size() <= 0) {
                pl4.i iVar5 = new pl4.i();
                iVar5.f328407s = str != null ? str : "";
                iVar5.f328356b = false;
                iVar5.f328357c = -1;
                z17 = true;
                ((NoteEditorUI) this.f374125v).C1.a(i16, iVar5, true);
            } else {
                final tl4.d dVar = ((NoteEditorUI) this.f374125v).C1;
                final boolean z18 = true;
                dVar.getClass();
                final int i19 = i16;
                final int i26 = i16;
                s4.b(new Runnable() { // from class: tl4.d$$i
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i27;
                        int i28;
                        sl4.a aVar;
                        d dVar2 = dVar;
                        ArrayList arrayList3 = arrayList;
                        int i29 = i19;
                        boolean z19 = z18;
                        int i36 = i26;
                        dVar2.getClass();
                        if (arrayList3 == null || arrayList3.size() <= 0) {
                            return;
                        }
                        synchronized (dVar2) {
                            i27 = 0;
                            if (dVar2.f365597a != null) {
                                m2.j("MicroMsg.Note.NoteDataManager", "[addBatch] position = " + i29 + ", dataList size = " + dVar2.f365597a.size(), null);
                                i28 = 0;
                                while (i27 < arrayList3.size() && i29 >= 0 && i29 <= dVar2.f365597a.size()) {
                                    pl4.c cVar = (pl4.c) arrayList3.get(i27);
                                    m2.j("MicroMsg.Note.NoteDataManager", "[addBatch] item = " + cVar, null);
                                    if (cVar != null) {
                                        dVar2.x(cVar);
                                        dVar2.f365597a.add(i29, cVar);
                                        i28++;
                                        i29++;
                                        dVar2.E(cVar, true);
                                    }
                                    i27++;
                                }
                                i27 = 1;
                            } else {
                                m2.j("MicroMsg.Note.NoteDataManager", "[addBatch] position = " + i29 + ", dataList = null", null);
                                i28 = 0;
                            }
                        }
                        if (i27 == 0 || !z19 || (aVar = dVar2.f365598b) == null) {
                            return;
                        }
                        s4.b(new com.tencent.mm.plugin.wenote.ui.nativenote.p((NoteEditorUI) aVar, i36 - i28, i28));
                    }
                });
                size = arrayList.size() + i16;
                z17 = true;
            }
            ((NoteEditorUI) this.f374125v).C1.e(i18, size, z17);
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
            m2.e("NoteSelectManager", "getAndProcessSelectedDataInSingleSelect: incorrect select", null);
            return null;
        }
        pl4.c cVarL = ((NoteEditorUI) this.f374125v).C1.l(eVarL.f374081a);
        if (cVarL == null) {
            m2.e("NoteSelectManager", "getAndProcessSelectedDataInSingleSelect: item is null", null);
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        if (cVarL.c() == 1) {
            if (z16 && arrayList != null && arrayList.size() > 0) {
                SpannableStringBuilder spannableStringBuilderU = u((pl4.i) cVarL, eVarL.f374082b, eVarL.f374084d, false, false, "", true);
                ((NoteEditorUI) this.f374125v).C1.w(arrayList, 0, eVarL.f374081a, eVarL.f374082b, eVarL.f374084d, true, true);
                tl4.d dVar = ((NoteEditorUI) this.f374125v).C1;
                int i16 = eVarL.f374081a;
                dVar.e(i16, arrayList.size() + i16 + 1, true);
                return spannableStringBuilderU;
            }
            SpannableStringBuilder spannableStringBuilderU2 = u((pl4.i) cVarL, eVarL.f374082b, eVarL.f374084d, false, z16, str, true);
            sl4.a aVar = this.f374125v;
            if (aVar != null) {
                ((NoteEditorUI) aVar).f3(eVarL.f374081a, 0L);
            }
            if (!z16) {
                return spannableStringBuilderU2;
            }
            ((NoteEditorUI) this.f374125v).C1.y();
            return spannableStringBuilderU2;
        }
        if (iA != 1 || !z16) {
            return spannableStringBuilder;
        }
        int i17 = eVarL.f374082b == 0 ? 1 : 2;
        if (arrayList != null && arrayList.size() > 0) {
            arrayList2 = arrayList;
        } else {
            if (x8.K0(str)) {
                return spannableStringBuilder;
            }
            arrayList2 = new ArrayList();
            pl4.i iVar = new pl4.i();
            iVar.f328407s = str;
            iVar.f328356b = false;
            iVar.f328357c = -1;
            arrayList2.add(iVar);
        }
        if (((NoteEditorUI) this.f374125v).C1.s(arrayList2, eVarL.f374083c, eVarL.f374084d, null)) {
            return spannableStringBuilder;
        }
        ((NoteEditorUI) this.f374125v).C1.w(arrayList2, i17, eVarL.f374081a, eVarL.f374082b, eVarL.f374084d, true, true);
        tl4.d dVar2 = ((NoteEditorUI) this.f374125v).C1;
        int i18 = eVarL.f374081a;
        dVar2.e(i18 - 1, i18 + arrayList2.size() + 1, true);
        return spannableStringBuilder;
    }

    public int g(int i16) {
        e eVar;
        int i17;
        int i18;
        if (M && this.f374126w != null && m() != 0 && i16 >= (i17 = (eVar = this.f374126w).f374081a) && i16 <= (i18 = eVar.f374083c)) {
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
        sl4.a aVar = this.f374125v;
        if (aVar != null) {
            return ((NoteEditorUI) aVar).f177946o;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0010  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int j() {
        /*
            r3 = this;
            sl4.a r0 = r3.f374125v
            r1 = 0
            if (r0 == 0) goto L10
            com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI r0 = (com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI) r0
            boolean r2 = r0.P
            if (r2 == 0) goto L10
            int r0 = com.tencent.mm.sdk.platformtools.d2.a(r0)
            goto L11
        L10:
            r0 = r1
        L11:
            if (r0 != 0) goto L34
            sl4.a r2 = r3.f374125v
            if (r2 == 0) goto L34
            com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI r2 = (com.tencent.mm.plugin.wenote.ui.nativenote.NoteEditorUI) r2
            android.widget.FrameLayout r0 = r2.f177950q
            if (r0 == 0) goto L26
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L26
            int r0 = r2.f177963w1
            int r1 = r1 + r0
        L26:
            android.view.View r0 = r2.T
            if (r0 == 0) goto L33
            int r0 = r0.getVisibility()
            if (r0 != 0) goto L33
            int r0 = r2.f177963w1
            int r1 = r1 + r0
        L33:
            r0 = r1
        L34:
            if (r0 != 0) goto L38
            r0 = 150(0x96, float:2.1E-43)
        L38:
            int r1 = r3.f374113j
            int r1 = r1 - r0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ul4.u.j():int");
    }

    public final int k(RecyclerView recyclerView) {
        if (recyclerView != null) {
            recyclerView.getLocationOnScreen(this.f374117n);
            if (q(this.f374117n)) {
                return this.f374117n[1];
            }
        }
        return 150;
    }

    public e l() {
        if (!M) {
            return new e(this.f374125v);
        }
        if (this.f374126w == null) {
            this.f374126w = new e(this.f374125v);
        }
        sl4.a aVar = this.f374125v;
        e eVar = this.f374126w;
        return new e(aVar, eVar.f374081a, eVar.f374082b, eVar.f374083c, eVar.f374084d);
    }

    public int m() {
        if (!M) {
            return 0;
        }
        if (this.f374126w == null) {
            this.f374126w = new e(this.f374125v);
        }
        return this.f374126w.a();
    }

    public void n() {
        if (M) {
            o(2);
            o(3);
            o(4);
        }
    }

    public final boolean o(int i16) {
        PopupWindow popupWindow;
        PopupWindow popupWindow2;
        PopupWindow popupWindow3;
        c cVar = this.f374127x;
        if (cVar != null && cVar.f374064a == i16 && cVar.a() == 1) {
            return false;
        }
        if (i16 == 2 && (popupWindow3 = this.f374121r) != null) {
            popupWindow3.dismiss();
            x(2, -1, -1);
        } else if (i16 == 3 && (popupWindow2 = this.f374122s) != null) {
            popupWindow2.dismiss();
            x(3, -1, -1);
        } else {
            if (i16 != 4 || (popupWindow = this.f374123t) == null) {
                return false;
            }
            popupWindow.dismiss();
            x(4, -1, -1);
        }
        return true;
    }

    public void p() {
        PopupWindow popupWindow = this.f374124u;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
    }

    public final boolean q(int[] iArr) {
        return (!M || iArr == null || iArr.length != 2 || iArr[0] == -1 || iArr[1] == -1) ? false : true;
    }

    public final boolean r(boolean z16) {
        boolean z17;
        int i16;
        int i17;
        int i18;
        if (!this.f374104a || !tl4.m.f365662a.a()) {
            return false;
        }
        e eVarL = l();
        int i19 = eVarL.f374081a;
        if (i19 < 0 || (i16 = eVarL.f374082b) < 0 || (i17 = eVarL.f374083c) < 0 || (i18 = eVarL.f374084d) < 0 || i19 > i17 || ((i19 == i17 && i16 > i18) || (i19 == i17 && i16 == i18))) {
            z17 = false;
        } else {
            while (i19 <= eVarL.f374083c) {
                int iC = ((NoteEditorUI) eVarL.f374085e).C1.l(i19).c();
                if (iC == 2 || iC == 6 || iC == 7) {
                    z17 = true;
                    break;
                }
                i19++;
            }
            z17 = false;
        }
        if (!z17) {
            return false;
        }
        sl4.a aVar = this.f374125v;
        tl4.d dVar = aVar != null ? ((NoteEditorUI) aVar).C1 : null;
        return z16 ? (dVar == null || dVar.f365606j) ? false : true : dVar != null && dVar.f365606j;
    }

    public final void s() {
        sl4.a aVar = this.f374125v;
        if (aVar != null) {
            NoteEditorUI noteEditorUI = (NoteEditorUI) aVar;
            co.a.makeText(noteEditorUI.getContext(), noteEditorUI.getString(R.string.h_u), 0).show();
        }
    }

    public void t() {
        m2.j("NoteSelectManager", "onDestroy", null);
        M = false;
        e4 e4Var = this.f374128y;
        if (e4Var != null) {
            e4Var.d();
        }
        e4 e4Var2 = this.f374129z;
        if (e4Var2 != null) {
            e4Var2.d();
        }
        PopupWindow popupWindow = this.f374121r;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        PopupWindow popupWindow2 = this.f374122s;
        if (popupWindow2 != null) {
            popupWindow2.dismiss();
        }
        PopupWindow popupWindow3 = this.f374123t;
        if (popupWindow3 != null) {
            popupWindow3.dismiss();
        }
        PopupWindow popupWindow4 = this.f374124u;
        if (popupWindow4 != null) {
            popupWindow4.dismiss();
        }
        L = null;
    }

    public final SpannableStringBuilder u(pl4.i iVar, int i16, int i17, boolean z16, boolean z17, String str, boolean z18) {
        Spanned spannedA;
        if (iVar == null) {
            m2.e("NoteSelectManager", "processTextDataItem: textDataItem is null", null);
            return null;
        }
        Spanned spannedA2 = rl4.a.a(iVar.f328407s);
        if (spannedA2 == null) {
            m2.e("NoteSelectManager", "processTextDataItem: spannedText is null", null);
            return null;
        }
        if (z16) {
            i17 = spannedA2.length();
        }
        if (str == null) {
            str = "";
        }
        if (i16 < 0 || i16 > spannedA2.length() || i17 < 0 || i17 > spannedA2.length() || i16 > i17) {
            m2.e("NoteSelectManager", "processTextDataItem: incorrect offset", null);
            return null;
        }
        SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) spannedA2.subSequence(0, i16);
        SpannableStringBuilder spannableStringBuilder2 = (SpannableStringBuilder) spannedA2.subSequence(i16, i17);
        SpannableStringBuilder spannableStringBuilder3 = (SpannableStringBuilder) spannedA2.subSequence(i17, spannedA2.length());
        if (z17) {
            i17 = spannableStringBuilder.length();
            if (!x8.K0(str) && (spannedA = rl4.a.a(str)) != null) {
                i17 += spannedA.length();
            }
            iVar.f328407s = rl4.c.b(spannableStringBuilder) + str + rl4.c.b(spannableStringBuilder3);
        }
        if (z18) {
            iVar.f328356b = true;
            iVar.f328357c = i17;
        } else {
            iVar.f328356b = false;
            iVar.f328357c = -1;
        }
        return spannableStringBuilder2;
    }

    public final boolean v(View view, boolean z16) {
        if (view == null) {
            return false;
        }
        if (z16) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "refreshOperationItem", "(Landroid/view/View;Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "refreshOperationItem", "(Landroid/view/View;Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "refreshOperationItem", "(Landroid/view/View;Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/wenote/model/nativenote/multiselect/NoteSelectManager", "refreshOperationItem", "(Landroid/view/View;Z)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        return false;
    }

    public void w() {
        Objects.toString(this.f374126w);
        b();
        e eVar = this.f374126w;
        int i16 = eVar.f374084d;
        int i17 = i16 > 0 ? i16 - 1 : 0;
        int i18 = eVar.f374081a;
        y(i18, i17, i18, i17 + 1);
        D(true, true, 50L);
    }

    public final void x(int i16, int i17, int i18) {
        int[] iArr;
        if (M) {
            if (i16 == 2) {
                int[] iArr2 = this.f374118o;
                if (iArr2 == null || iArr2.length != 2) {
                    return;
                }
                iArr2[0] = i17;
                iArr2[1] = i18;
                return;
            }
            if (i16 != 3) {
                if (i16 == 4 && (iArr = this.f374120q) != null && iArr.length == 2) {
                    iArr[0] = i17;
                    iArr[1] = i18;
                    return;
                }
                return;
            }
            int[] iArr3 = this.f374119p;
            if (iArr3 == null || iArr3.length != 2) {
                return;
            }
            iArr3[0] = i17;
            iArr3[1] = i18;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean y(int r9, int r10, int r11, int r12) {
        /*
            r8 = this;
            boolean r0 = ul4.u.M
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            ul4.e r0 = r8.f374126w
            if (r0 != 0) goto L19
            ul4.e r0 = new ul4.e
            sl4.a r3 = r8.f374125v
            r2 = r0
            r4 = r9
            r5 = r10
            r6 = r11
            r7 = r12
            r2.<init>(r3, r4, r5, r6, r7)
            r8.f374126w = r0
            goto L31
        L19:
            int r2 = r0.f374081a
            if (r2 != r9) goto L29
            int r2 = r0.f374082b
            if (r2 != r10) goto L29
            int r2 = r0.f374083c
            if (r2 != r11) goto L29
            int r2 = r0.f374084d
            if (r2 == r12) goto L32
        L29:
            r0.f374081a = r9
            r0.f374082b = r10
            r0.f374083c = r11
            r0.f374084d = r12
        L31:
            r1 = 1
        L32:
            if (r1 == 0) goto L3e
            ul4.e r9 = r8.f374126w
            int r10 = r9.f374081a
            int r10 = r9.f374082b
            int r10 = r9.f374083c
            int r9 = r9.f374084d
        L3e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: ul4.u.y(int, int, int, int):boolean");
    }

    public final void z(TextView textView, int i16) {
        if (textView != null) {
            textView.setTextSize(1, i16);
        }
    }
}

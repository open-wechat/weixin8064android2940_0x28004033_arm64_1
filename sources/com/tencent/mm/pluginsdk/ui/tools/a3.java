package com.tencent.mm.pluginsdk.ui.tools;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class a3 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FileSelectorUI f181062d;

    public a3(FileSelectorUI fileSelectorUI) {
        this.f181062d = fileSelectorUI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v8 */
    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i16, long j16) throws ClassNotFoundException {
        String str;
        a3 a3Var;
        Object obj;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onItemClickListener$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        FileSelectorUI fileSelectorUI = this.f181062d;
        z1 z1Var = fileSelectorUI.f180935m;
        if (z1Var == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        e2 item = z1Var.getItem(i16);
        if (fileSelectorUI.C) {
            ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onItemClickListener$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        if (item == null) {
            ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onItemClickListener$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        int i17 = item.f181141a;
        if (i17 == 2) {
            ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onItemClickListener$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        a2 a2Var = fileSelectorUI.f180942t;
        String str2 = 1;
        if (i17 == 3) {
            str = "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V";
            a2Var.f181060a.f57273i = 1L;
            c2 c2Var = (c2) item;
            String str3 = c2Var.f181103i;
            int iM = wk5.n0.M(c2Var.f181102h, ".", 0, false, 6, null) + 1;
            if (iM >= c2Var.f181102h.length()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "open file error : file path error", null);
                tw4.u7.g(fileSelectorUI, fileSelectorUI.getResources().getString(R.string.ibj));
                ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onItemClickListener$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", str);
                return;
            }
            a3Var = this;
            CharSequence charSequence = c2Var.f181102h;
            String string = charSequence.subSequence(iM, charSequence.length()).toString();
            if (3 == fileSelectorUI.f180930e && !c2Var.f181106l) {
                z1 z1Var2 = fileSelectorUI.f180935m;
                if (z1Var2 == null) {
                    kotlin.jvm.internal.o.o("adapter");
                    throw null;
                }
                if (1 == z1Var2.f181543n) {
                    if (wk5.i0.n(string, "ppt", true) || wk5.i0.n(string, "pdf", true) || wk5.i0.n(string, "doc", true) || wk5.i0.n(string, "docx", true) || wk5.i0.n(string, "pptx", true)) {
                        fileSelectorUI.S6(c2Var.f181098d, c2Var.f181099e);
                    } else {
                        tw4.u7.g(fileSelectorUI, fileSelectorUI.getResources().getString(R.string.ibk));
                    }
                    ie0.a.h(a3Var, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onItemClickListener$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", str);
                    return;
                }
            }
            z1 z1Var3 = fileSelectorUI.f180935m;
            if (z1Var3 == null) {
                kotlin.jvm.internal.o.o("adapter");
                throw null;
            }
            if (2 == z1Var3.f181543n && !com.tencent.mm.vfs.w6.k(c2Var.f181103i)) {
                int i18 = fileSelectorUI.f180930e;
                if (!(i18 == 1 || i18 == 0)) {
                    b2 b2Var = (b2) item;
                    fileSelectorUI.T6(b2Var.f181078s, b2Var.f181076q);
                    ie0.a.h(a3Var, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onItemClickListener$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", str);
                    return;
                }
            }
            int i19 = fileSelectorUI.f180930e;
            if (i19 == 1 || i19 == 0) {
                z1 z1Var4 = fileSelectorUI.f180935m;
                if (z1Var4 == null) {
                    kotlin.jvm.internal.o.o("adapter");
                    throw null;
                }
                kotlin.jvm.internal.o.d(view);
                z1Var4.m(view, i16);
            } else {
                fileSelectorUI.X6(str3, c2Var.f181102h.toString());
            }
        } else if (i17 != 4) {
            a3Var = this;
            str = "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V";
        } else {
            a2Var.f181060a.f57273i = 1L;
            try {
                d2 d2Var = (d2) item;
                obj = d2Var.f181126q;
                if (obj != 0) {
                    int i26 = fileSelectorUI.f180930e;
                    if (i26 == 1 || i26 == 0) {
                        z1 z1Var5 = fileSelectorUI.f180935m;
                        if (z1Var5 == null) {
                            kotlin.jvm.internal.o.o("adapter");
                            throw null;
                        }
                        kotlin.jvm.internal.o.d(view);
                        z1Var5.m(view, i16);
                    } else {
                        fileSelectorUI.X6(d2Var.f181103i, d2Var.f181102h.toString());
                    }
                    a3Var = this;
                    str = "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V";
                } else {
                    try {
                        if (com.tencent.mm.sdk.platformtools.x8.K0(d2Var.f181103i)) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileSelectorUI", "can not open sub path because current path not exist", null);
                            ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onItemClickListener$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
                            return;
                        }
                        str = "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V";
                        String str4 = d2Var.f181103i;
                        if (str4 != null) {
                            z1 z1Var6 = fileSelectorUI.f180935m;
                            if (z1Var6 == null) {
                                kotlin.jvm.internal.o.o("adapter");
                                throw null;
                            }
                            z1Var6.p(str4);
                        }
                        z1 z1Var7 = fileSelectorUI.f180935m;
                        if (z1Var7 == null) {
                            kotlin.jvm.internal.o.o("adapter");
                            throw null;
                        }
                        z1Var7.notifyDataSetChanged();
                        a3Var = this;
                    } catch (Exception e16) {
                        e = e16;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FileSelectorUI", "error:" + e.getMessage(), null);
                        ie0.a.h(obj, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onItemClickListener$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", str2);
                        return;
                    }
                }
            } catch (Exception e17) {
                e = e17;
                obj = this;
                str2 = "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V";
            }
        }
        ie0.a.h(a3Var, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onItemClickListener$1", "android/widget/AdapterView$OnItemClickListener", "onItemClick", str);
    }
}

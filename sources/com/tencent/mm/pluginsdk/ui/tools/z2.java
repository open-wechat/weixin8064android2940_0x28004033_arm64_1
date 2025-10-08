package com.tencent.mm.pluginsdk.ui.tools;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class z2 implements com.tencent.mm.ui.tools.j7 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FileSelectorUI f181545d;

    public z2(FileSelectorUI fileSelectorUI) {
        this.f181545d = fileSelectorUI;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void I0() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void J1() {
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void O5() {
        o1 o1Var = FileSelectorUI.E;
        FileSelectorUI fileSelectorUI = this.f181545d;
        fileSelectorUI.getClass();
        fileSelectorUI.f180939q = true;
        View view = fileSelectorUI.f180937o;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onCreate$8", "onEnterSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onCreate$8", "onEnterSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        com.tencent.mm.ui.tools.t6 t6Var = fileSelectorUI.f180936n;
        if (t6Var != null) {
            t6Var.f197421r = true;
        }
        fileSelectorUI.f180942t.f181060a.f57272h = 1L;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorUI", "enter search", null);
        FileSelectorUI.L6(fileSelectorUI, 8);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void P4(String searchText) {
        View view;
        kotlin.jvm.internal.o.g(searchText, "searchText");
        FileSelectorUI fileSelectorUI = this.f181545d;
        if (!fileSelectorUI.f180941s && (view = fileSelectorUI.f180937o) != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onCreate$8", "onSearchChange", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onCreate$8", "onSearchChange", "(Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        z1 z1Var = fileSelectorUI.f180935m;
        if (z1Var == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        z1Var.n(searchText);
        fileSelectorUI.f180942t.f181061b.add(searchText);
        fileSelectorUI.f180941s = false;
    }

    @Override // com.tencent.mm.ui.tools.j7
    public void T2() {
        FileSelectorUI fileSelectorUI = this.f181545d;
        fileSelectorUI.f180939q = false;
        com.tencent.mm.sdk.platformtools.x3.h(new y2(fileSelectorUI));
        fileSelectorUI.getController().N0();
        View view = fileSelectorUI.f180937o;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onCreate$8", "onQuitSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/pluginsdk/ui/tools/FileSelectorUI$onCreate$8", "onQuitSearch", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        fileSelectorUI.setActionbarColor(fileSelectorUI.getResources().getColor(R.color.aaw));
        FileSelectorUI.L6(fileSelectorUI, 0);
    }

    @Override // com.tencent.mm.ui.tools.j7
    public boolean h5(String searchText) {
        kotlin.jvm.internal.o.g(searchText, "searchText");
        return false;
    }
}

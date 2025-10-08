package com.tencent.mm.pluginsdk.ui.tools;

import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class q2 implements pp4.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f181393a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ea.i f181394b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FileSelectorUI f181395c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f181396d;

    public q2(Object obj, ea.i iVar, FileSelectorUI fileSelectorUI, int i16) {
        this.f181393a = obj;
        this.f181394b = iVar;
        this.f181395c = fileSelectorUI;
        this.f181396d = i16;
    }

    @Override // pp4.b0
    public final void onRequestPermissionsResult(int i16, String[] strArr, int[] iArr) {
        kotlin.jvm.internal.o.d(iArr);
        int i17 = iArr[0];
        FileSelectorUI fileSelectorUI = this.f181395c;
        if (i17 != 0) {
            tw4.e1.B(fileSelectorUI.getContext(), fileSelectorUI.getContext().getString(R.string.hhp), fileSelectorUI.getContext().getString(R.string.hht), fileSelectorUI.getContext().getString(R.string.g6z), fileSelectorUI.getContext().getString(R.string.fic), false, new o2(fileSelectorUI), new p2(fileSelectorUI));
            return;
        }
        ((e7) this.f181393a).a(true);
        this.f181394b.b();
        o1 o1Var = FileSelectorUI.E;
        fileSelectorUI.W6(this.f181396d);
    }
}

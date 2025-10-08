package com.tencent.mm.pluginsdk.ui.chat;

import android.view.KeyEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class g8 implements View.OnKeyListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h8 f180023d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d55.g f180024e;

    public g8(h8 h8Var, d55.g gVar) {
        this.f180023d = h8Var;
        this.f180024e = gVar;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i16, KeyEvent keyEvent) {
        h8 h8Var = this.f180023d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(keyEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/chat/SeqAutoCompleteHelper$supportAutoComplete$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z", this, array);
        boolean zA = false;
        try {
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("ChatFooterKtHelper", th6, "supportAutoComplete err", new Object[0]);
        }
        if (!h8Var.f180039a.p0()) {
            ie0.a.i(false, this, "com/tencent/mm/pluginsdk/ui/chat/SeqAutoCompleteHelper$supportAutoComplete$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
            return false;
        }
        d55.g gVar = this.f180024e;
        if (i16 == 66) {
            zA = h8.a(h8Var, keyEvent.getAction(), gVar);
        } else if (i16 == 67) {
            if (keyEvent.getAction() != 0) {
                h8Var.getClass();
            } else if (h8Var.d(gVar)) {
                zA = true;
            }
        }
        ie0.a.i(zA, this, "com/tencent/mm/pluginsdk/ui/chat/SeqAutoCompleteHelper$supportAutoComplete$1", "android/view/View$OnKeyListener", "onKey", "(Landroid/view/View;ILandroid/view/KeyEvent;)Z");
        return zA;
    }
}

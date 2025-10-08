package com.tencent.mm.plugin.game.chatroom.ui;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.ui.base.MMClearEditText;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class m implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gu2.d f130446d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f130447e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f130448f;

    public m(gu2.d dVar, long j16, long j17) {
        this.f130446d = dVar;
        this.f130447e = j16;
        this.f130448f = j17;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/ui/MentionSomeoneDialogUtil$initMentionSomeoneDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        gu2.d dVar = this.f130446d;
        dVar.f256126c.setVisibility(0);
        dVar.f256127d.setVisibility(8);
        MMClearEditText etInputName = dVar.f256125b;
        kotlin.jvm.internal.o.f(etInputName, "etInputName");
        Object systemService = etInputName.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            etInputName.requestFocus();
            inputMethodManager.showSoftInput(etInputName, 0);
        }
        com.tencent.mm.game.report.g.f64197a.e(700L, 2L, this.f130447e, this.f130448f, null);
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/ui/MentionSomeoneDialogUtil$initMentionSomeoneDialog$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

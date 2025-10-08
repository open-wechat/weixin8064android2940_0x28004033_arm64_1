package com.tencent.mm.plugin.wenote.ui.nativenote;

import com.tencent.mm.plugin.wenote.model.nativenote.manager.WXRTEditText;
import com.tencent.mm.pluginsdk.ui.chat.r9;

/* loaded from: classes13.dex */
public class f1 implements r9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f177994a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WXRTEditText f177995b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ NoteEditorUI f177996c;

    public f1(NoteEditorUI noteEditorUI, int i16, WXRTEditText wXRTEditText) {
        this.f177996c = noteEditorUI;
        this.f177994a = i16;
        this.f177995b = wXRTEditText;
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.r9
    public void a() {
        float f16 = this.f177994a;
        int i16 = NoteEditorUI.X1;
        this.f177996c.V6(f16);
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.r9
    public void b(String str) {
        this.f177995b.requestFocus();
        NoteEditorUI noteEditorUI = this.f177996c;
        WXRTEditText wXRTEditTextB = noteEditorUI.f177945n.b();
        if (wXRTEditTextB != null) {
            wXRTEditTextB.getEditableText().insert(wXRTEditTextB.getSelectionEnd(), str);
        }
        noteEditorUI.H1.n();
    }

    @Override // com.tencent.mm.pluginsdk.ui.chat.r9
    public void c(boolean z16) {
    }
}

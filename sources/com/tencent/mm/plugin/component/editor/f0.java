package com.tencent.mm.plugin.component.editor;

import com.tencent.mm.ui.tools.j4;
import nt0.i2;
import nt0.k2;

/* loaded from: classes13.dex */
public class f0 implements j4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditorImageUI f91134a;

    public f0(EditorImageUI editorImageUI) {
        this.f91134a = editorImageUI;
    }

    @Override // com.tencent.mm.ui.tools.j4
    public void a() {
        EditorImageUI editorImageUI = this.f91134a;
        if (editorImageUI.f91068s.f95921d == 1) {
            return;
        }
        i2 i2VarC = k2.d().c("basescanui@datacenter", true);
        i2VarC.i("key_basescanui_screen_position", Boolean.TRUE);
        i2VarC.i("key_basescanui_screen_x", Float.valueOf(editorImageUI.f91059g.getXDown()));
        i2VarC.i("key_basescanui_screen_y", Float.valueOf(editorImageUI.f91059g.getYDown()));
        int i16 = editorImageUI.f91068s.f95921d;
        if (i16 == 0 || i16 == 2) {
            editorImageUI.L6(com.tencent.mm.plugin.scanner.j1.c());
        } else {
            editorImageUI.L6(false);
        }
    }
}

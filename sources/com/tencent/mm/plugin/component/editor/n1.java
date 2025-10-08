package com.tencent.mm.plugin.component.editor;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class n1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f91193d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ EditorUI f91194e;

    public n1(EditorUI editorUI, int i16) {
        this.f91194e = editorUI;
        this.f91193d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f91193d;
        m2.j("MicroMsg.EditorActivityUI", "huahuastart: onNotifyItemChanged,position is %d", Integer.valueOf(i16));
        this.f91194e.f91077f.notifyItemChanged(i16);
        m2.j("MicroMsg.EditorActivityUI", "huahuaend: onNotifyItemChanged,position is %d", Integer.valueOf(i16));
    }
}

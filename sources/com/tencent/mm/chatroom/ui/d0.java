package com.tencent.mm.chatroom.ui;

import android.widget.CheckBox;

/* loaded from: classes7.dex */
public class d0 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f61178a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b1 f61179b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ CheckBox f61180c;

    public d0(com.tencent.mm.ui.widget.dialog.o3 o3Var, b1 b1Var, CheckBox checkBox) {
        this.f61178a = o3Var;
        this.f61179b = b1Var;
        this.f61180c = checkBox;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        this.f61178a.z();
        this.f61179b.b(this.f61180c);
    }
}

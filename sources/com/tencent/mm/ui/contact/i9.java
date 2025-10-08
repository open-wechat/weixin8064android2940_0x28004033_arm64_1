package com.tencent.mm.ui.contact;

import android.content.DialogInterface;
import java.util.List;

/* loaded from: classes7.dex */
public class i9 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f193890d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f193891e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f193892f;

    public i9(SelectContactUI selectContactUI, List list, boolean z16) {
        this.f193892f = selectContactUI;
        this.f193890d = list;
        this.f193891e = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        int i17 = SelectContactUI.f193611f2;
        SelectContactUI selectContactUI = this.f193892f;
        selectContactUI.I1 = selectContactUI.r7(this.f193890d, this.f193891e);
    }
}

package com.tencent.mm.plugin.profile;

import android.content.Intent;
import com.tencent.mm.plugin.profile.half_screen.ModImageDescriptionUI;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.c4;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f144578d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMActivity f144579e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d3 f144580f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(kotlin.jvm.internal.h0 h0Var, MMActivity mMActivity, d3 d3Var) {
        super(1);
        this.f144578d = h0Var;
        this.f144579e = mMActivity;
        this.f144580f = d3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList galleryImagePathList = (ArrayList) obj;
        kotlin.jvm.internal.o.g(galleryImagePathList, "galleryImagePathList");
        c4 c4Var = (c4) this.f144578d.f292782d;
        if (c4Var != null) {
            c4Var.dismiss();
        }
        Intent intent = new Intent();
        intent.putExtra("view_only", true);
        com.tencent.mm.plugin.profile.half_screen.l1.f144731a.a(intent, this.f144579e, this.f144580f.h1(), ModImageDescriptionUI.class, 104, true);
        return oh5.f0.f319900a;
    }
}

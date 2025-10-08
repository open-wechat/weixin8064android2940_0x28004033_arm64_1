package com.tencent.mm.ui.contact.item;

import android.content.Context;
import android.content.res.Resources;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class q extends b0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f193997b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar) {
        super(rVar);
        this.f193997b = rVar;
    }

    @Override // com.tencent.mm.ui.contact.item.b0, com.tencent.mm.ui.contact.item.c
    public void c(Context context, b bVar, d dVar, boolean z16, boolean z17) throws Resources.NotFoundException {
        super.c(context, bVar, dVar, z16, z17);
        a0 a0Var = (a0) bVar;
        r rVar = this.f193997b;
        if (x8.J0(rVar.F)) {
            a0Var.f193900c.setVisibility(8);
            return;
        }
        a0Var.f193900c.setVisibility(0);
        rVar.F = ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).Ia(context, rVar.F, is4.a.h(context, R.dimen.f36708ia));
        TextView textView = a0Var.f193900c;
        textView.setText(textView.getContext().getResources().getString(rVar.G ? R.string.f46923bd0 : R.string.bcz, rVar.F));
    }
}

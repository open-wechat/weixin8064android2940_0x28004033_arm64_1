package com.tencent.mm.plugin.record.ui.viewWrappers;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.record.ui.f0;

/* loaded from: classes7.dex */
public class a implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public yw0.n f146281a = null;

    @Override // com.tencent.mm.plugin.record.ui.f0
    public View a(Context context) {
        View viewInflate = View.inflate(context, R.layout.dvx, null);
        ViewGroup viewGroup = (ViewGroup) viewInflate.findViewById(R.id.rpb);
        ((t75.l) ((t75.k) n0.c(t75.k.class))).Ca();
        in.n nVar = new in.n();
        nVar.b(null);
        this.f146281a = nVar;
        View viewA = nVar.a(context);
        viewGroup.removeAllViews();
        viewGroup.addView(viewA);
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01be  */
    @Override // com.tencent.mm.plugin.record.ui.f0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(android.view.View r24, int r25, final rh3.b r26, java.lang.Object r27) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 526
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.record.ui.viewWrappers.a.b(android.view.View, int, rh3.b, java.lang.Object):void");
    }

    @Override // com.tencent.mm.plugin.record.ui.f0
    public void destroy() {
        this.f146281a = null;
    }

    @Override // com.tencent.mm.plugin.record.ui.f0
    public void pause() {
    }
}

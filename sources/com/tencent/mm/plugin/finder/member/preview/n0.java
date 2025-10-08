package com.tencent.mm.plugin.finder.member.preview;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class n0 extends UIComponent {

    /* renamed from: d */
    public m0 f114341d;

    /* renamed from: e */
    public m0 f114342e;

    /* renamed from: f */
    public m0 f114343f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0012  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onBackPressed() throws android.content.res.Resources.NotFoundException {
        /*
            r4 = this;
            com.tencent.mm.plugin.finder.member.preview.m0 r0 = r4.f114341d
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L12
            bo2.q r3 = r0.f114336d
            if (r3 == 0) goto Ld
            boolean r3 = r3.isDrawerOpen
            goto Le
        Ld:
            r3 = r1
        Le:
            if (r3 != r2) goto L12
            r3 = r2
            goto L13
        L12:
            r3 = r1
        L13:
            if (r3 == 0) goto L1b
            if (r0 == 0) goto L1a
            r0.a()
        L1a:
            return r2
        L1b:
            com.tencent.mm.plugin.finder.member.preview.m0 r0 = r4.f114342e
            if (r0 == 0) goto L2a
            bo2.q r3 = r0.f114336d
            if (r3 == 0) goto L26
            boolean r3 = r3.isDrawerOpen
            goto L27
        L26:
            r3 = r1
        L27:
            if (r3 != r2) goto L2a
            r1 = r2
        L2a:
            if (r1 == 0) goto L32
            if (r0 == 0) goto L31
            r0.a()
        L31:
            return r2
        L32:
            boolean r0 = super.onBackPressed()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.member.preview.n0.onBackPressed():boolean");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f114341d = new m0(getActivity(), R.id.eh6, 0);
        this.f114342e = new m0(getActivity(), R.id.eh5, 1);
        this.f114343f = new m0(getActivity(), R.id.qf3, 6);
        new m0(getActivity(), R.id.qf4, 7);
    }
}

package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class ni extends UIComponent {

    /* renamed from: d */
    public com.tencent.mm.plugin.finder.webview.l0 f127203d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ni(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x001a  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onBackPressed() {
        /*
            r4 = this;
            com.tencent.mm.plugin.finder.webview.l0 r0 = r4.f127203d
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L1a
            ep2.l r3 = r0.f128683b
            boolean r3 = r3.isAttachedToWindow()
            if (r3 != 0) goto L15
            boolean r0 = r0.f128687f
            if (r0 == 0) goto L13
            goto L15
        L13:
            r0 = r2
            goto L16
        L15:
            r0 = r1
        L16:
            if (r0 != r1) goto L1a
            r0 = r1
            goto L1b
        L1a:
            r0 = r2
        L1b:
            if (r0 == 0) goto L30
            com.tencent.mm.plugin.finder.webview.l0 r0 = r4.f127203d
            if (r0 == 0) goto L2c
            ep2.l r0 = r0.f128683b
            boolean r2 = r0.isAttachedToWindow()
            if (r2 == 0) goto L2c
            r0.b()
        L2c:
            r0 = 0
            r4.f127203d = r0
            return r1
        L30:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.ni.onBackPressed():boolean");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
    }
}

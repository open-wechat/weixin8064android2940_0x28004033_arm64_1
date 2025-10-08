package com.tencent.mm.plugin.ringtone.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class x0 extends UIComponent {

    /* renamed from: d */
    public ArrayList f149202d;

    /* renamed from: e */
    public boolean f149203e;

    /* renamed from: f */
    public int f149204f;

    /* renamed from: g */
    public String f149205g;

    /* renamed from: h */
    public kotlinx.coroutines.q2 f149206h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f149202d = new ArrayList();
        this.f149203e = true;
        this.f149204f = -1;
        this.f149205g = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0041  */
    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreateAfter(android.os.Bundle r8) {
        /*
            r7 = this;
            super.onCreateAfter(r8)
            android.content.Intent r8 = r7.getIntent()
            java.lang.String r0 = "ringtone_finder_username"
            java.lang.String r8 = r8.getStringExtra(r0)
            if (r8 != 0) goto L12
            java.lang.String r8 = ""
        L12:
            r7.f149205g = r8
            boolean r8 = r7.f149203e
            if (r8 != 0) goto L33
            androidx.appcompat.app.AppCompatActivity r8 = r7.getActivity()
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.o.g(r8, r0)
            d05.z r0 = d05.z.f207384a
            d05.v r8 = r0.a(r8)
            java.lang.Class<com.tencent.mm.plugin.ringtone.uic.g> r0 = com.tencent.mm.plugin.ringtone.uic.g.class
            androidx.lifecycle.c1 r8 = r8.a(r0)
            com.tencent.mm.plugin.ringtone.uic.g r8 = (com.tencent.mm.plugin.ringtone.uic.g) r8
            r8.B3()
            goto L58
        L33:
            kotlinx.coroutines.q2 r8 = r7.f149206h
            if (r8 == 0) goto L41
            kotlinx.coroutines.a r8 = (kotlinx.coroutines.a) r8
            boolean r8 = r8.a()
            r0 = 1
            if (r8 != r0) goto L41
            goto L42
        L41:
            r0 = 0
        L42:
            if (r0 != 0) goto L58
            kotlinx.coroutines.x0 r1 = r7.getLifecycleScope()
            r2 = 0
            r3 = 0
            com.tencent.mm.plugin.ringtone.uic.w0 r4 = new com.tencent.mm.plugin.ringtone.uic.w0
            r8 = 0
            r4.<init>(r7, r8)
            r5 = 3
            r6 = 0
            kotlinx.coroutines.q2 r8 = kotlinx.coroutines.l.d(r1, r2, r3, r4, r5, r6)
            r7.f149206h = r8
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ringtone.uic.x0.onCreateAfter(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        kotlinx.coroutines.q2 q2Var = this.f149206h;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f149202d.clear();
    }
}

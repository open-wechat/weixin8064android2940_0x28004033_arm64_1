package com.tencent.mm.plugin.ringtone.uic;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class b0 extends UIComponent {

    /* renamed from: d */
    public long f149027d;

    /* renamed from: e */
    public boolean f149028e;

    /* renamed from: f */
    public final ArrayList f149029f;

    /* renamed from: g */
    public wl3.j f149030g;

    /* renamed from: h */
    public yl3.h f149031h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f149027d = -1L;
        this.f149028e = true;
        this.f149029f = new ArrayList();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        yl3.h hVar = new yl3.h();
        this.f149031h = hVar;
        this.f149030g = new wl3.j(hVar);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        yl3.h hVar = this.f149031h;
        if (hVar != null) {
            kotlinx.coroutines.y0.e(hVar.f437677a, null, 1, null);
        }
        wl3.j jVar = this.f149030g;
        if (jVar != null) {
            kotlinx.coroutines.q2 q2Var = jVar.f393479i;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            kotlinx.coroutines.x0 x0Var = jVar.f393475e;
            kotlinx.coroutines.l.d(x0Var, null, null, new wl3.e(jVar, null), 3, null);
            kotlinx.coroutines.y0.e(x0Var, null, 1, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        wl3.j jVar = this.f149030g;
        if (jVar != null) {
            jVar.f393479i = kotlinx.coroutines.l.d(jVar.f393475e, null, null, new wl3.f(jVar, null), 3, null);
        }
        this.f149028e = true;
        this.f149027d = -1L;
        this.f149029f.clear();
        kotlinx.coroutines.l.d(getLifecycleScope(), null, null, new a0(this, null), 3, null);
    }
}

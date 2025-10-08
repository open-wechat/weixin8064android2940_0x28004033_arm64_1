package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.ui.component.UIComponent;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class gu extends UIComponent implements pp2.h8 {

    /* renamed from: d */
    public final oh5.g f126488d;

    /* renamed from: e */
    public final oh5.g f126489e;

    /* renamed from: f */
    public final oh5.g f126490f;

    /* renamed from: g */
    public long f126491g;

    /* renamed from: h */
    public final oh5.g f126492h;

    /* renamed from: i */
    public boolean f126493i;

    /* renamed from: m */
    public boolean f126494m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f126488d = oh5.h.a(new fu(this));
        this.f126489e = oh5.h.a(new eu(this));
        this.f126490f = oh5.h.a(new cu(this));
        this.f126492h = oh5.h.a(new du(this));
        this.f126494m = true;
    }

    public final void B3(String key, int i16) {
        kotlin.jvm.internal.o.g(key, "key");
        ((lf0.g) ((oh5.n) this.f126488d).getValue()).o(key, i16);
    }

    public final void C3(String key, String value) {
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        ((lf0.g) ((oh5.n) this.f126488d).getValue()).h(key, value);
    }

    public final int D3() {
        return ((Number) this.f126492h.getValue()).intValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:245:0x00fc, code lost:
    
        if (r0 != null) goto L246;
     */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void E3(boolean r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1143
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.gu.E3(boolean):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() throws JSONException {
        super.onPause();
        if (isBelongFragment() && getIsUserVisibleFocused() && this.f126494m) {
            E3(true);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() throws JSONException {
        if (isBelongFragment() && getIsUserVisibleFocused() && this.f126494m) {
            E3(false);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleFocused() throws JSONException {
        super.onUserVisibleFocused();
        if (this.f126494m) {
            E3(false);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onUserVisibleUnFocused() throws JSONException {
        super.onUserVisibleUnFocused();
        if (this.f126494m) {
            E3(true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gu(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f126488d = oh5.h.a(new fu(this));
        this.f126489e = oh5.h.a(new eu(this));
        this.f126490f = oh5.h.a(new cu(this));
        this.f126492h = oh5.h.a(new du(this));
        this.f126494m = true;
    }
}

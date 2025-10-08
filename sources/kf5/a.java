package kf5;

import com.tencent.weui.base.preference.CheckBoxPreference;
import y45.u1;

/* loaded from: classes.dex */
public class a implements u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CheckBoxPreference f289125a;

    public a(CheckBoxPreference checkBoxPreference) {
        this.f289125a = checkBoxPreference;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        this.f289125a.callChangeListener(Boolean.valueOf(z16));
    }
}

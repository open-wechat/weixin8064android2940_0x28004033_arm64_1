package com.tencent.kinda.framework.widget.base;

import android.content.Context;
import com.tencent.kinda.gen.DynamicColor;
import com.tencent.kinda.gen.KImage;
import com.tencent.kinda.gen.KSwitchView;
import com.tencent.kinda.gen.KSwitchViewOnChangeSwitchCallback;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import y45.u1;

/* loaded from: classes10.dex */
public class KindaSwitchViewImpl extends MMKView<MMSwitchBtn> implements KSwitchView {
    private MMSwitchBtn mmSwitchBtn;
    public KSwitchViewOnChangeSwitchCallback onChangeSwitchCallback;

    /* renamed from: com.tencent.kinda.framework.widget.base.KindaSwitchViewImpl$1 */
    public class AnonymousClass1 implements u1 {
        public AnonymousClass1() {
        }

        @Override // y45.u1
        public void onStatusChange(boolean z16) {
            KindaSwitchViewImpl.this.onChangeSwitchCallback.onChangeSwitch();
        }
    }

    @Override // com.tencent.kinda.gen.KSwitchView
    public boolean getEnabled() {
        return this.mmSwitchBtn.isEnabled();
    }

    @Override // com.tencent.kinda.gen.KSwitchView
    public KImage getOffImage() {
        return null;
    }

    @Override // com.tencent.kinda.gen.KSwitchView
    public boolean getOn() {
        return this.mmSwitchBtn.f197967x;
    }

    @Override // com.tencent.kinda.gen.KSwitchView
    public KImage getOnImage() {
        return null;
    }

    @Override // com.tencent.kinda.gen.KSwitchView
    public DynamicColor getOnTintColor() {
        return null;
    }

    @Override // com.tencent.kinda.gen.KSwitchView
    public DynamicColor getThumbTintColor() {
        return null;
    }

    @Override // com.tencent.kinda.gen.KSwitchView
    public DynamicColor getTintColor() {
        return null;
    }

    @Override // com.tencent.kinda.gen.KSwitchView
    public void setEnabled(boolean z16) {
        this.mmSwitchBtn.setEnabled(z16);
    }

    @Override // com.tencent.kinda.gen.KSwitchView
    public void setOffImage(KImage kImage) {
    }

    @Override // com.tencent.kinda.gen.KSwitchView
    public void setOn(boolean z16) {
        this.mmSwitchBtn.setCheck(z16);
    }

    @Override // com.tencent.kinda.gen.KSwitchView
    public void setOnChangeSwitchCallback(KSwitchViewOnChangeSwitchCallback kSwitchViewOnChangeSwitchCallback) {
        this.onChangeSwitchCallback = kSwitchViewOnChangeSwitchCallback;
        this.mmSwitchBtn.setSwitchListener(new u1() { // from class: com.tencent.kinda.framework.widget.base.KindaSwitchViewImpl.1
            public AnonymousClass1() {
            }

            @Override // y45.u1
            public void onStatusChange(boolean z16) {
                KindaSwitchViewImpl.this.onChangeSwitchCallback.onChangeSwitch();
            }
        });
    }

    @Override // com.tencent.kinda.gen.KSwitchView
    public void setOnImage(KImage kImage) {
    }

    @Override // com.tencent.kinda.gen.KSwitchView
    public void setOnTintColor(DynamicColor dynamicColor) {
    }

    @Override // com.tencent.kinda.gen.KSwitchView
    public void setThumbTintColor(DynamicColor dynamicColor) {
    }

    @Override // com.tencent.kinda.gen.KSwitchView
    public void setTintColor(DynamicColor dynamicColor) {
    }

    @Override // com.tencent.kinda.framework.widget.base.MMKView
    public MMSwitchBtn createView(Context context) {
        MMSwitchBtn mMSwitchBtn = new MMSwitchBtn(context);
        this.mmSwitchBtn = mMSwitchBtn;
        return mMSwitchBtn;
    }
}

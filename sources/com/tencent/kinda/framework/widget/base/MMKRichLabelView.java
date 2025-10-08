package com.tencent.kinda.framework.widget.base;

import com.tencent.kinda.framework.widget.tools.ColorUtil;
import com.tencent.kinda.framework.widget.tools.MMKViewUtil;
import com.tencent.kinda.gen.DynamicColor;
import com.tencent.kinda.gen.KRichLabelView;
import com.tencent.kinda.gen.KText;
import com.tencent.kinda.gen.VoidCallback;

/* loaded from: classes10.dex */
public class MMKRichLabelView extends MMKLabelView implements KRichLabelView {
    public VoidCallback linkCallback;
    private MMKRichText richText;

    @Override // com.tencent.kinda.gen.KRichLabelView
    public KText getRichText() {
        return this.richText;
    }

    @Override // com.tencent.kinda.gen.KRichLabelView
    public void setRichText(KText kText) {
        if (kText == null || !(kText instanceof MMKRichText)) {
            return;
        }
        MMKRichText mMKRichText = (MMKRichText) kText;
        this.richText = mMKRichText;
        mMKRichText.supportDynamicSize = getSupportDynamicSize();
        this.linkCallback = this.richText.linkCallback;
        getView().setText(this.richText.get());
        if (this.richText.hasLinkAndCanCallback) {
            getView().setClickable(true);
        } else {
            getView().setClickable(false);
        }
        this.richText.get().toString();
        new StringBuilder("").append(getTextColor());
        MMKViewUtil.argbColor(ColorUtil.getColorByMode(getTextColor(), ColorUtil.MMViewType.MMKRichLabelView));
        Integer.toHexString(MMKViewUtil.argbColor(ColorUtil.getColorByModeNoCompat(getTextColor())));
        setTextColor(getTextColor());
        notifyChanged();
    }

    @Override // com.tencent.kinda.framework.widget.base.MMKLabelView, com.tencent.kinda.gen.KLabelView
    public void setTextColor(DynamicColor dynamicColor) {
        super.setTextColor(dynamicColor);
        Integer.toHexString(MMKViewUtil.argbColor(ColorUtil.getColorByMode(dynamicColor, ColorUtil.MMViewType.MMKRichLabelView)));
        getView().setTextColor(MMKViewUtil.argbColor(ColorUtil.getColorByModeNoCompat(dynamicColor)));
        notifyChanged();
    }
}

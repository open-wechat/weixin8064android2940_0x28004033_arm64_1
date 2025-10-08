package com.tencent.mm.pluginsdk.ui.chat;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import com.tencent.mm.ui.BasePanelKeybordLayout;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public class ChattingUILayout extends BasePanelKeybordLayout {

    /* renamed from: n, reason: collision with root package name */
    public int f179827n;

    /* renamed from: o, reason: collision with root package name */
    public int f179828o;

    public ChattingUILayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f179827n = 0;
        this.f179828o = 0;
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        rect.toString();
        rect.bottom += this.f179827n;
        rect.right += this.f179828o;
        return super.fitSystemWindows(rect);
    }

    @Override // com.tencent.mm.ui.BasePanelKeybordLayout
    public List<View> getPanelView() {
        return new ArrayList();
    }
}

package com.tencent.mm.plugin.sns.ui;

import android.text.Layout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.AbsSnsUploadSayFooter;

/* loaded from: classes4.dex */
public final class ju implements d55.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lu f159627a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbsSnsUploadSayFooter f159628b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d55.g f159629c;

    public ju(lu luVar, AbsSnsUploadSayFooter absSnsUploadSayFooter, d55.g gVar) {
        this.f159627a = luVar;
        this.f159628b = absSnsUploadSayFooter;
        this.f159629c = gVar;
    }

    @Override // d55.f
    public final void a(int i16, int i17, Layout layout) {
        SnsMethodCalculate.markStartTimeMs("onSelectionChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper$setUpView$2");
        lu luVar = this.f159627a;
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(lu.c(luVar), "onSelectionChanged: selStart = selEnd = 0, skip", null);
            SnsMethodCalculate.markEndTimeMs("onSelectionChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper$setUpView$2");
            return;
        }
        AbsSnsUploadSayFooter absSnsUploadSayFooter = this.f159628b;
        int i18 = ah0.v.q(absSnsUploadSayFooter).top;
        lu.c(luVar);
        this.f159629c.view().getScrollY();
        if (absSnsUploadSayFooter.getVisibility() != 0 || i18 == 0) {
            SnsMethodCalculate.markStartTimeMs("access$setNeedScrollCursorOnInputPanelChange$p", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
            luVar.f159877f = true;
            SnsMethodCalculate.markEndTimeMs("access$setNeedScrollCursorOnInputPanelChange$p", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper");
            lu.c(luVar);
        } else {
            lu.b(luVar, lu.a(luVar, i16, layout, i18));
        }
        SnsMethodCalculate.markEndTimeMs("onSelectionChanged", "com.tencent.mm.plugin.sns.ui.SnsUploadInputScrollHelper$setUpView$2");
    }
}

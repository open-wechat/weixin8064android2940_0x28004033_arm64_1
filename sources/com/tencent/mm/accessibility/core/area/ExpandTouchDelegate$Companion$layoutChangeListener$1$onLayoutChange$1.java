package com.tencent.mm.accessibility.core.area;

import android.view.View;
import com.tencent.mm.accessibility.base.ViewTag;
import com.tencent.mm.accessibility.core.ViewTagManager;
import com.tencent.mm.accessibility.uitl.AccUtil;
import di5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.q;
import oh5.f0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Loh5/f0;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class ExpandTouchDelegate$Companion$layoutChangeListener$1$onLayoutChange$1 extends q implements a {
    final /* synthetic */ View $v;
    final /* synthetic */ ExpandTouchDelegate$Companion$layoutChangeListener$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExpandTouchDelegate$Companion$layoutChangeListener$1$onLayoutChange$1(View view, ExpandTouchDelegate$Companion$layoutChangeListener$1 expandTouchDelegate$Companion$layoutChangeListener$1) {
        super(0);
        this.$v = view;
        this.this$0 = expandTouchDelegate$Companion$layoutChangeListener$1;
    }

    @Override // di5.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m51invoke();
        return f0.f319900a;
    }

    /* renamed from: invoke, reason: collision with other method in class */
    public final void m51invoke() {
        if (!AccUtil.INSTANCE.canExpand()) {
            this.$v.removeOnLayoutChangeListener(this.this$0);
        }
        if (this.$v.getVisibility() != 8 && this.$v.getVisibility() != 4 && this.$v.isShown()) {
            ExpandTouchDelegate.INSTANCE.setDelegate(this.$v);
            return;
        }
        ViewTag tagData = ViewTagManager.INSTANCE.getTagData(this.$v);
        if (tagData != null) {
            tagData.setTouchDelegate(null);
        }
    }
}

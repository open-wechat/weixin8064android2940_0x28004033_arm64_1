package com.tencent.mm.plugin.finder.live.widget;

import android.widget.CheckBox;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* loaded from: classes9.dex */
public final class bt extends ct {

    /* renamed from: f, reason: collision with root package name */
    public final Set f111360f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bt(List options, di5.l onOptionSelected) {
        super(options, onOptionSelected);
        kotlin.jvm.internal.o.g(options, "options");
        kotlin.jvm.internal.o.g(onOptionSelected, "onOptionSelected");
        this.f111360f = new HashSet();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        dt holder = (dt) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        qb2.y9 y9Var = (qb2.y9) this.f111486d.get(i16);
        String str = y9Var.f335163b;
        CheckBox checkBox = holder.f111624d;
        checkBox.setText(str);
        checkBox.setChecked(((HashSet) this.f111360f).contains(y9Var.f335162a));
        checkBox.setTag(y9Var);
        checkBox.setOnCheckedChangeListener(new at(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.ct
    public Set v() {
        return this.f111360f;
    }
}

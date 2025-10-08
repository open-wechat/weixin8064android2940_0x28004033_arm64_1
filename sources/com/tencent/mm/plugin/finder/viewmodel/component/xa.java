package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class xa extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f128279d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f128279d = new LinkedList();
    }

    public static w65.d C3(xa xaVar, int i16, w65.d dVar, di5.l lVar, int i17, Object obj) {
        if ((i17 & 4) != 0) {
            lVar = null;
        }
        xaVar.getClass();
        return new va(lVar, xaVar, i16, dVar);
    }

    public final int B3() {
        Integer num = (Integer) this.f128279d.peek();
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }
}

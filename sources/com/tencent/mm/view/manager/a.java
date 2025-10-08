package com.tencent.mm.view.manager;

import android.view.View;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes7.dex */
public final class a extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c f200264d;

    /* renamed from: e */
    public final /* synthetic */ View f200265e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, View view) {
        super(0);
        this.f200264d = cVar;
        this.f200265e = view;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f200264d.f200270c) {
            this.f200265e.setTranslationY(0.0f);
        }
        return f0.f319900a;
    }
}

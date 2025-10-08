package com.tencent.mm.plugin.voiceprint.ui;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final x f166225d = new x();

    public x() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Resources resources = it.getResources();
        String string = resources != null ? resources.getString(R.string.j0x) : null;
        return string == null ? "" : string;
    }
}

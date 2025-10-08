package com.tencent.mm.plugin.finder.profile.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import java.util.UUID;

/* loaded from: classes.dex */
public final class i3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g4 f116906d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3(g4 g4Var) {
        super(0);
        this.f116906d = g4Var;
    }

    @Override // di5.a
    public Object invoke() {
        g4 g4Var = this.f116906d;
        AppCompatActivity activity = g4Var.getActivity();
        MMFinderUI mMFinderUI = activity instanceof MMFinderUI ? (MMFinderUI) activity : null;
        Integer numValueOf = mMFinderUI != null ? Integer.valueOf(mMFinderUI.getA()) : null;
        int intExtra = g4Var.getIntent().getIntExtra("key_entrance_type", -1);
        int intExtra2 = g4Var.getIntent().getIntExtra("KEY_REF_COMMENTSCENE", 0);
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return intExtra2 + '-' + intExtra + '-' + numValueOf + '-' + string;
    }
}

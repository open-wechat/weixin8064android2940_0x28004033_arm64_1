package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.v9;
import java.util.ArrayList;
import wq4.al2;
import wq4.om2;

/* loaded from: classes4.dex */
public final class j6 implements v9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f96792d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ om2 f96793e;

    public j6(Context context, om2 om2Var) {
        this.f96792d = context;
        this.f96793e = om2Var;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        ArrayList<String> arrayList = new ArrayList<>();
        Context context = this.f96792d;
        if (i17 == -1) {
            tw4.e1.S(context, context.getString(R.string.f46532yi));
            arrayList = intent != null ? intent.getStringArrayListExtra("SendMsgUsernames") : null;
            if (arrayList == null) {
                arrayList = new ArrayList<>(0);
            }
        }
        long j16 = i17 == -1 ? 1L : 2L;
        AppCompatActivity activity = (AppCompatActivity) context;
        kotlin.jvm.internal.o.g(activity, "activity");
        al2 al2VarJ3 = ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3();
        fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
        om2 om2Var = this.f96793e;
        String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(arrayList, ";");
        kotlin.jvm.internal.o.f(strC1, "listToString(...)");
        f3Var.Wc(om2Var, j16, strC1, arrayList.size(), al2VarJ3);
    }
}

package ko2;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.LinkedHashMap;
import pp2.k9;
import pp2.qa;
import wq4.rv1;
import yc2.r1;

/* loaded from: classes.dex */
public final class b0 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ rv1 f292585a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e0 f292586b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f292587c;

    public b0(rv1 rv1Var, e0 e0Var, String str) {
        this.f292585a = rv1Var;
        this.f292586b = e0Var;
        this.f292587c = str;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String string = this.f292585a.getString(4);
            if (string == null) {
                string = "";
            }
            linkedHashMap.put("notice_id", string);
            bv4.m mVarC = bv4.n0.c(qa.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa qaVar = (qa) mVarC;
            r1 r1Var = r1.B;
            Context context = this.f292586b.f111732d;
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            qa.w4(qaVar, r1Var, linkedHashMap, null, String.valueOf(((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3().getInteger(5)), null, this.f292587c, false, 84, null);
        }
    }
}

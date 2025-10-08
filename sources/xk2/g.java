package xk2;

import ah0.v;
import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.widget.dialog.r3;
import d05.z;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import pp2.k9;
import rb2.y1;
import wq4.n12;
import wq4.ts5;

/* loaded from: classes3.dex */
public final class g extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f424428d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(j jVar) {
        super(2);
        this.f424428d = jVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        String wording = (String) obj2;
        o.g(wording, "wording");
        e eVar = this.f424428d.f424434b;
        eVar.getClass();
        ts5 ts5Var = eVar.f424425f;
        if (ts5Var != null) {
            Activity activity = eVar.f424420a;
            r3 r3VarG = r3.g(activity, activity.getString(R.string.f46576zq), false, 3, null);
            long j16 = ts5Var.getLong(2);
            long j17 = ts5Var.getLong(3);
            int integer = ts5Var.getInteger(8);
            String string = ts5Var.getString(4);
            n12 n12Var = new n12();
            n12Var.set(0, Long.valueOf(jLongValue));
            n12Var.set(1, ts5Var.getString(4));
            n12Var.set(2, wording);
            z zVar = z.f207384a;
            if (!(activity instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            v.S(new y1(j16, j17, integer, string, n12Var, ((jz) ((k9) zVar.a((AppCompatActivity) activity).c(k9.class))).J3()).j(), new b(r3VarG, eVar, jLongValue, wording));
        }
        return f0.f319900a;
    }
}

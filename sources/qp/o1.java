package qp;

import com.tencent.mm.emoji.debug.EmojiDebugUI;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.Set;
import wm4.p3;
import wm4.r2;
import wm4.v2;

/* loaded from: classes6.dex */
public final class o1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EmojiDebugUI f338656d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(EmojiDebugUI emojiDebugUI) {
        super(0);
        this.f338656d = emojiDebugUI;
    }

    @Override // di5.a
    public Object invoke() {
        v2 v2Var = (v2) ((lc0.s) bv4.n0.c(lc0.s.class));
        v2Var.getClass();
        StringBuilder sb6 = new StringBuilder("ConfigInfo:");
        Set setEntrySet = v2.f393951i.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        sb6.append(ph5.n0.e0(setEntrySet, null, null, null, 0, null, r2.f393914d, 31, null));
        sb6.append("\n\n");
        StringBuilder sb7 = new StringBuilder("Run Score:\nNeedRunScore: ");
        r4 r4VarFa = v2Var.fa();
        p3 p3Var = p3.f393888a;
        sb7.append(r4VarFa.getBoolean("need_run_score", false));
        sb7.append("\nLocalRunScore: ");
        sb7.append(v2Var.fa().getBoolean("local_run_score", true));
        sb7.append("\nremote CPU: ");
        sb7.append(v2Var.fa().getFloat("cpu_score", 0.0f));
        sb7.append("\nremote GPU: ");
        sb7.append(v2Var.fa().getFloat("gpu_score", 0.0f));
        sb7.append("\nlocal CPU: ");
        sb7.append(v2Var.fa().getFloat("local_cpu_score", 0.0f));
        sb7.append("\nlocal GPU: ");
        sb7.append(v2Var.fa().getFloat("lcoal_gpu_score", 0.0f));
        sb7.append('\n');
        sb6.append(sb7.toString());
        String string = sb6.toString();
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(this.f338656d);
        r1Var.g(string);
        r1Var.a(true);
        r1Var.o();
        return oh5.f0.f319900a;
    }
}

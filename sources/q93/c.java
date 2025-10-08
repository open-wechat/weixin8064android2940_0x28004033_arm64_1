package q93;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.multitask.ui.uic.MultiTaskUIC;
import com.tencent.mm.sdk.platformtools.m2;
import d05.z;
import kotlin.jvm.internal.o;
import wq4.yf4;

/* loaded from: classes9.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f333984d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MultiTaskInfo f333985e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ yf4 f333986f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f333987g;

    public c(i iVar, MultiTaskInfo multiTaskInfo, yf4 yf4Var, View view) {
        this.f333984d = iVar;
        this.f333985e = multiTaskInfo;
        this.f333986f = yf4Var;
        this.f333987g = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i iVar = this.f333984d;
        MultiTaskInfo multiTaskInfo = this.f333985e;
        h93.h hVarC = iVar.c(multiTaskInfo);
        if (hVarC != null) {
            AppCompatActivity activity = iVar.f333976d;
            o.g(activity, "activity");
            ((MultiTaskUIC) z.f207384a.a(activity).a(MultiTaskUIC.class)).I3(multiTaskInfo);
            Long lValueOf = Long.valueOf(System.currentTimeMillis());
            yf4 yf4Var = this.f333986f;
            yf4Var.set(8, lValueOf);
            AppCompatActivity activity2 = iVar.f333976d;
            o.g(activity2, "activity");
            hVarC.C3(this.f333987g, multiTaskInfo, yf4Var, ((MultiTaskUIC) z.f207384a.a(activity2).a(MultiTaskUIC.class)).J3());
            m2.j("MicroMsg.MultiTask.MinusScreenPanel", "onAnimationCancel,onGridItemClick, id:%s", multiTaskInfo.field_id);
        }
    }
}

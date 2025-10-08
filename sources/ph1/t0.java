package ph1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.MmAoaManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.v1;

/* loaded from: classes7.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f327278d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jh1.j0 f327279e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ih1.d f327280f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(z0 z0Var, jh1.j0 j0Var, ih1.d dVar) {
        super(0);
        this.f327278d = z0Var;
        this.f327279e = j0Var;
        this.f327280f = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f327278d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jh1.f0 task = (jh1.f0) this.f327279e;
        kotlin.jvm.internal.o.g(task, "task");
        ih1.d device = this.f327280f;
        kotlin.jvm.internal.o.g(device, "device");
        m2.j("BackupUIUtils", "show bottom sheet switch to usb, pkgId=" + task.f279950i + ", isRestore=" + (task instanceof jh1.c1), null);
        v1 v1Var = new v1(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f44815dq3, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.s8y)).setText(context.getString(R.string.mfs));
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.cyy);
        imageView.setImageResource(R.drawable.bu9);
        imageView.setOnClickListener(new nh1.j(v1Var));
        Button button = (Button) viewInflate.findViewById(R.id.riz);
        button.setOnClickListener(new nh1.l(device, v1Var));
        MmAoaManager mmAoaManager = MmAoaManager.f87130a;
        oh5.l lVarA = mmAoaManager.a();
        button.setEnabled(lVarA.f319907d != null && ((Boolean) lVarA.f319908e).booleanValue());
        nh1.o oVar = new nh1.o(button);
        v1Var.f198628s = new nh1.m(oVar);
        mmAoaManager.e(oVar);
        v1Var.k(viewInflate);
        v1Var.q();
        return oh5.f0.f319900a;
    }
}

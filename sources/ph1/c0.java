package ph1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.v1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class c0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z0 f327165d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jh1.f0 f327166e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ih1.d f327167f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(z0 z0Var, jh1.f0 f0Var, ih1.d dVar) {
        super(0);
        this.f327165d = z0Var;
        this.f327166e = f0Var;
        this.f327167f = dVar;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f327165d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jh1.f0 task = this.f327166e;
        kotlin.jvm.internal.o.g(task, "task");
        ih1.d device = this.f327167f;
        kotlin.jvm.internal.o.g(device, "device");
        boolean z16 = task instanceof jh1.c1;
        m2.j("BackupUIUtils", "show connection switch bottom dialog, pkgId=" + task.f279950i + " isRestore=" + z16, null);
        String str = z16 ? v1.f87495b : v1.f87494a;
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(context);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f44814dq2, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.f43863sa2)).setText(context.getString(R.string.mfm, yg1.l.f436611a.a(context)));
        ((TextView) viewInflate.findViewById(R.id.rrz)).setText(R.string.mfj);
        ((TextView) viewInflate.findViewById(R.id.s8u)).setText(context.getString(R.string.mfk, str));
        ((ImageView) viewInflate.findViewById(R.id.ril)).setOnClickListener(new nh1.p(v1Var));
        ((TextView) viewInflate.findViewById(R.id.s7n)).setOnClickListener(new nh1.v(v1Var, device, task));
        v1Var.k(viewInflate);
        v1Var.q();
        return oh5.f0.f319900a;
    }
}

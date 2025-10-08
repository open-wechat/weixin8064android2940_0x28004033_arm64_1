package nh1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.component.DialogActionBar;
import com.tencent.mm.ui.widget.dialog.d2;
import com.tencent.mm.ui.widget.dialog.v1;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.g0;

/* loaded from: classes7.dex */
public final class e extends d2 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1 f311457e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f311458f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g0 f311459g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f311460h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.a f311461i;

    public e(v1 v1Var, f0 f0Var, g0 g0Var, long j16, di5.a aVar) {
        this.f311457e = v1Var;
        this.f311458f = f0Var;
        this.f311459g = g0Var;
        this.f311460h = j16;
        this.f311461i = aVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dpz, (ViewGroup) null);
        viewInflate.setLayoutParams(new FrameLayout.LayoutParams(-1, this.f311457e.B.getHeight()));
        ((DialogActionBar) viewInflate.findViewById(R.id.r4w)).setCancelBack(new c(this));
        ((Button) viewInflate.findViewById(R.id.r4x)).setOnClickListener(new d(this.f311458f, this.f311459g, this.f311460h, this.f311457e));
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public void b() {
        this.f311461i.invoke();
    }
}

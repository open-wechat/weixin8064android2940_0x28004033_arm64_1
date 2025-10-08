package nh1;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.MmAoaManager;
import com.tencent.mm.ui.widget.dialog.d2;
import com.tencent.mm.ui.widget.dialog.v1;
import jh1.f0;

/* loaded from: classes7.dex */
public final class u extends d2 {

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.plugin.backup.roambackup.k f311495e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ih1.d f311496f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f0 f311497g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ v1 f311498h;

    public u(ih1.d dVar, f0 f0Var, v1 v1Var) {
        this.f311496f = dVar;
        this.f311497g = f0Var;
        this.f311498h = v1Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.f44815dq3, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.s8y)).setText(R.string.mfj);
        Button button = (Button) viewInflate.findViewById(R.id.riz);
        button.setOnClickListener(new q(this.f311496f, this.f311497g, this, this.f311498h));
        MmAoaManager mmAoaManager = MmAoaManager.f87130a;
        oh5.l lVarA = mmAoaManager.a();
        button.setEnabled(lVarA.f319907d != null && ((Boolean) lVarA.f319908e).booleanValue());
        s sVar = new s(button);
        this.f311495e = sVar;
        mmAoaManager.e(sVar);
        ((ImageView) viewInflate.findViewById(R.id.cyy)).setOnClickListener(new t(this));
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.widget.dialog.d2
    public void b() {
        MmAoaManager mmAoaManager = MmAoaManager.f87130a;
        com.tencent.mm.plugin.backup.roambackup.k kVar = this.f311495e;
        if (kVar != null) {
            mmAoaManager.g(kVar);
        } else {
            kotlin.jvm.internal.o.o("accessoryListener");
            throw null;
        }
    }
}

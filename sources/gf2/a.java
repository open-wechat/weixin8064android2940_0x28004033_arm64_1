package gf2;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.f;
import com.tencent.mm.ui.widget.dialog.i1;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;
import tw4.g4;
import wq4.nn0;

/* loaded from: classes2.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f237970d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g4 f237971e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e f237972f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(i1 i1Var, g4 g4Var, e eVar) {
        super(1);
        this.f237970d = i1Var;
        this.f237971e = g4Var;
        this.f237972f = eVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        f fVar = (f) obj;
        if (fVar == null) {
            return null;
        }
        if (fVar.b()) {
            nn0 nn0Var = (nn0) fVar.f66523d;
            if (nn0Var.f405822h == 2 && nn0Var.f405823i != 1) {
                i1 i1Var = this.f237970d;
                if (i1Var.i()) {
                    this.f237971e.l(20009, this.f237972f.f441035d.getResources().getString(R.string.f47803m44), R.raw.vip_filled_new, false);
                    i1Var.j();
                }
            }
        }
        return f0.f319900a;
    }
}

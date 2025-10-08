package bk2;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.a3;
import md2.j4;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class i0 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f16721d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f16722e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f16723f;

    public i0(com.tencent.mm.ui.widget.dialog.i1 i1Var, q0 q0Var, Context context) {
        this.f16721d = i1Var;
        this.f16722e = q0Var;
        this.f16723f = context;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        this.f16721d.o(null);
        g4Var.clear();
        q0 q0Var = this.f16722e;
        Context context = this.f16723f;
        q0Var.getClass();
        j4 j4Var = j4.f304079a;
        FinderObject finderObject = ((zd2.v0) q0Var.P0(zd2.v0.class)).f444180m;
        if (((finderObject != null ? finderObject.getPermissionFlag() : 0) & 1) == 0) {
            g4Var.h(1, a3.f181964e.getString(R.string.dyd), R.raw.finder_icons_filled_share, context.getResources().getColor(R.color.f35342m));
            g4Var.h(2, a3.f181964e.getString(R.string.dye), R.raw.bottomsheet_icon_moment, 0);
        }
    }
}

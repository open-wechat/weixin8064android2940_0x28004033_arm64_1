package qi2;

import android.app.Activity;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import b32.s1;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.FinderCollapsibleTextView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.Map;
import wq4.ag2;
import wq4.al2;
import wq4.om2;

/* loaded from: classes2.dex */
public final class j0 extends UIComponent {
    public final di5.a A;
    public final ViewOutlineProvider B;
    public final z12.g C;
    public final i0 D;

    /* renamed from: d */
    public m f337346d;

    /* renamed from: e */
    public ImageView f337347e;

    /* renamed from: f */
    public TextView f337348f;

    /* renamed from: g */
    public TextView f337349g;

    /* renamed from: h */
    public TextView f337350h;

    /* renamed from: i */
    public TextView f337351i;

    /* renamed from: m */
    public FinderCollapsibleTextView f337352m;

    /* renamed from: n */
    public View f337353n;

    /* renamed from: o */
    public TextView f337354o;

    /* renamed from: p */
    public TextView f337355p;

    /* renamed from: q */
    public View f337356q;

    /* renamed from: r */
    public TextView f337357r;

    /* renamed from: s */
    public AppBarLayout f337358s;

    /* renamed from: t */
    public FrameLayout f337359t;

    /* renamed from: u */
    public View f337360u;

    /* renamed from: v */
    public View f337361v;

    /* renamed from: w */
    public View f337362w;

    /* renamed from: x */
    public boolean f337363x;

    /* renamed from: y */
    public View f337364y;

    /* renamed from: z */
    public FinderContact f337365z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.A = new c0(this);
        this.B = new u();
        this.C = new t(this, getActivity());
        this.D = new i0(this, getActivity());
    }

    public static final Map B3(j0 j0Var) {
        Activity context = j0Var.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        int intExtra = j0Var.getIntent().getIntExtra("collection_ref_comment_scene", 0);
        if (al2VarJ3 == null) {
            return null;
        }
        oh5.l[] lVarArr = new oh5.l[5];
        lVarArr[0] = new oh5.l("finder_tab_context_id", al2VarJ3.getString(2));
        lVarArr[1] = new oh5.l("finder_context_id", al2VarJ3.getString(1));
        lVarArr[2] = new oh5.l("comment_scene", Integer.valueOf(al2VarJ3.getInteger(5)));
        lVarArr[3] = new oh5.l("ref_commentscene", Integer.valueOf(intExtra));
        m mVar = j0Var.f337346d;
        lVarArr[4] = new oh5.l("collection_id", ah0.v.t(mVar != null ? mVar.m() : 0L));
        return ph5.c1.j(lVarArr);
    }

    public static final om2 C3(j0 j0Var) {
        m mVar = j0Var.f337346d;
        if (mVar == null) {
            return null;
        }
        int a16 = 0;
        int intExtra = j0Var.getIntent().getIntExtra("collection_ref_comment_scene", 0);
        om2 om2Var = new om2();
        om2Var.set(0, Long.valueOf(mVar.m()));
        om2Var.set(1, mVar.k());
        om2Var.set(2, mVar.e());
        om2Var.set(3, mVar.c());
        om2Var.set(4, Integer.valueOf(mVar.f()));
        om2Var.set(6, Integer.valueOf(mVar.n()));
        om2Var.set(7, Integer.valueOf(mVar.i()));
        om2Var.set(8, mVar.o());
        if (intExtra >= 0) {
            a16 = intExtra;
        } else {
            Activity context = j0Var.getContext();
            MMFinderUI mMFinderUI = context instanceof MMFinderUI ? (MMFinderUI) context : null;
            if (mMFinderUI != null) {
                a16 = mMFinderUI.getA();
            }
        }
        om2Var.set(13, Integer.valueOf(a16));
        return om2Var;
    }

    public final z12.g D3() {
        ag2 ag2Var;
        b32.g gVar = b32.h.f11556a;
        m mVar = this.f337346d;
        s1 s1VarG = null;
        s1 s1VarB = gVar.b(mVar != null ? mVar.o() : null);
        boolean z16 = true;
        if (s1VarB == null) {
            FinderContact finderContact = this.f337365z;
            if (finderContact != null) {
                String username = finderContact.getUsername();
                if (username == null) {
                    username = "";
                }
                s1VarG = b32.d.g(finderContact, gVar.b(username), true);
            }
            s1VarB = s1VarG;
        }
        m mVar2 = this.f337346d;
        boolean z17 = (((mVar2 == null || (ag2Var = mVar2.f337394d) == null) ? 0 : ag2Var.getInteger(3)) & 1) == 1;
        if (!((s1VarB == null || b32.d.f(s1VarB)) ? false : true) && !z17) {
            z16 = false;
        }
        return z16 ? this.D : this.C;
    }

    /* JADX WARN: Removed duplicated region for block: B:405:0x05e6  */
    @Override // com.tencent.mm.ui.component.UIComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r30) {
        /*
            Method dump skipped, instructions count: 1903
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qi2.j0.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.D.getClass();
        this.C.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.A = new c0(this);
        this.B = new u();
        this.C = new t(this, getActivity());
        this.D = new i0(this, getActivity());
    }
}

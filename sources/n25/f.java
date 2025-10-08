package n25;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.oj;
import pa0.f2;
import vj.j8;

/* loaded from: classes7.dex */
public final class f implements yw0.n {

    /* renamed from: a, reason: collision with root package name */
    public hl.i0 f308441a;

    /* renamed from: b, reason: collision with root package name */
    public MvvmView f308442b;

    /* renamed from: c, reason: collision with root package name */
    public tx4.a f308443c;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.i0 i0Var = this.f308441a;
        View view = i0Var != null ? i0Var.f262668a : null;
        if (view == null) {
            hl.i0 i0VarA = hl.i0.a(context);
            this.f308441a = i0VarA;
            c(null, this.f308443c);
            view = i0VarA.f262668a;
        }
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        view.setScaleX(0.7f);
        view.setScaleY(0.7f);
        return view;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        tx4.a aVar = (tx4.a) pVar;
        tx4.a aVar2 = this.f308443c;
        this.f308443c = aVar;
        c(aVar2, aVar);
    }

    public final void c(tx4.a aVar, tx4.a aVar2) {
        bn4.b bVar;
        int iAa;
        String strT;
        hl.i0 i0Var = this.f308441a;
        qn4.c cVarK = aVar2 != null ? aVar2.k() : null;
        if (aVar2 == null || i0Var == null || cVarK == null) {
            return;
        }
        Context context = i0Var.f262668a.getContext();
        sn0.f0 f0Var = sn0.g0.U0;
        int i16 = aVar2.f25376d;
        i8 i8VarN = f0Var.n(aVar2.getString(i16 + 1), aVar2.getLong(i16 + 0));
        bn4.b bVar2 = new bn4.b();
        if (i8VarN == null || i8VarN.getMsgId() <= 0) {
            qn4.c cVarK2 = aVar2.k();
            if (cVarK2 == null || (bVar = cVarK2.m()) == null) {
                bVar = new bn4.b();
            }
            bVar2 = bVar;
        } else {
            String strJ = i8VarN.j();
            kotlin.jvm.internal.o.f(strJ, "getContent(...)");
            bVar2.fromXml(strJ);
        }
        ju0.h hVar = new ju0.h();
        String string = bVar2.getString(bVar2.f437858d + 2);
        kotlin.jvm.internal.o.g(string, "<set-?>");
        hVar.f284183d = string;
        int i17 = bVar2.f17155e + 8;
        bn4.a aVar3 = (bn4.a) bVar2.getCustom(i17);
        String strE0 = x8.e0(aVar3 != null ? aVar3.getLong(aVar3.f437857d + 0) : 0L);
        String str = "";
        if (strE0 == null) {
            strE0 = "";
        }
        hVar.f284184e = strE0;
        hVar.f284185f = R.drawable.d17;
        bn4.a aVar4 = (bn4.a) bVar2.getCustom(i17);
        if (aVar4 != null && (strT = aVar4.t()) != null) {
            str = strT;
        }
        bn4.a aVar5 = (bn4.a) bVar2.getCustom(i17);
        if (x8.G0(aVar5 != null ? aVar5.t() : null)) {
            iAa = oj.C() ? R.raw.app_attach_file_icon_photo_dark : R.raw.app_attach_file_icon_photo;
        } else {
            bn4.a aVar6 = (bn4.a) bVar2.getCustom(i17);
            if (x8.F0(aVar6 != null ? aVar6.t() : null)) {
                iAa = R.raw.app_attach_file_icon_video;
            } else if (((f2) ((j8) bv4.n0.c(j8.class))).da(str)) {
                iAa = oj.C() ? R.raw.ting_file_voice_icon_dark : R.raw.ting_file_voice_icon_light;
            } else {
                bs.a0 a0Var = (bs.a0) bv4.n0.c(bs.a0.class);
                bn4.a aVar7 = (bn4.a) bVar2.getCustom(i17);
                iAa = ((as.s) a0Var).aa(aVar7 != null ? aVar7.t() : null);
            }
        }
        hVar.f284187h = iAa;
        if (!aVar2.getBoolean(i16 + 6)) {
            hVar.f284201y = new e(aVar2, context, str);
        }
        MvvmView mvvmView = this.f308442b;
        if (mvvmView != null) {
            mvvmView.setViewModel(hVar);
            return;
        }
        bv4.m mVarC = bv4.n0.c(yw0.r.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        zw0.n nVarAa = ((yw0.t) ((yw0.r) mVarC)).aa();
        kotlin.jvm.internal.o.d(context);
        this.f308442b = ((xz4.a) nVarAa).f(context);
        i0Var.b().addView(this.f308442b, -1, -1);
        MvvmView mvvmView2 = this.f308442b;
        if (mvvmView2 == null) {
            return;
        }
        mvvmView2.setViewModel(hVar);
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f308443c;
    }
}

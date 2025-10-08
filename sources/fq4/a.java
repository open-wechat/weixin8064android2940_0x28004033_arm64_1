package fq4;

import android.content.Context;
import android.widget.FrameLayout;
import as.s;
import bs.a0;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import kotlin.jvm.internal.o;
import pa0.f2;
import vj.j8;
import yw0.r;
import yw0.t;
import zw0.n;

/* loaded from: classes7.dex */
public final class a extends j {
    @Override // fq4.j
    public void n(FrameLayout containerView, g73.d dVar, int i16, int i17) {
        MvvmView mvvmView;
        int iAa;
        String strT;
        o.g(containerView, "containerView");
        if (dVar == null || (mvvmView = (MvvmView) containerView.findViewById(R.id.tsl)) == null) {
            return;
        }
        bn4.b bVar = new bn4.b();
        bVar.fromXml(dVar.getString(dVar.f236587d + 13));
        ju0.h hVar = new ju0.h();
        String string = bVar.getString(bVar.f437858d + 2);
        o.g(string, "<set-?>");
        hVar.f284183d = string;
        int i18 = bVar.f17155e + 8;
        bn4.a aVar = (bn4.a) bVar.getCustom(i18);
        String strE0 = x8.e0(aVar != null ? aVar.getLong(aVar.f437857d + 0) : 0L);
        String str = "";
        if (strE0 == null) {
            strE0 = "";
        }
        hVar.f284184e = strE0;
        hVar.f284185f = R.drawable.d36;
        bn4.a aVar2 = (bn4.a) bVar.getCustom(i18);
        if (aVar2 != null && (strT = aVar2.t()) != null) {
            str = strT;
        }
        bn4.a aVar3 = (bn4.a) bVar.getCustom(i18);
        if (x8.G0(aVar3 != null ? aVar3.t() : null)) {
            iAa = oj.C() ? R.raw.app_attach_file_icon_photo_dark : R.raw.app_attach_file_icon_photo;
        } else {
            bn4.a aVar4 = (bn4.a) bVar.getCustom(i18);
            if (x8.F0(aVar4 != null ? aVar4.t() : null)) {
                iAa = R.raw.app_attach_file_icon_video;
            } else if (((f2) ((j8) n0.c(j8.class))).da(str)) {
                iAa = oj.C() ? R.raw.ting_file_voice_icon_dark : R.raw.ting_file_voice_icon_light;
            } else {
                a0 a0Var = (a0) n0.c(a0.class);
                bn4.a aVar5 = (bn4.a) bVar.getCustom(i18);
                iAa = ((s) a0Var).aa(aVar5 != null ? aVar5.t() : null);
            }
        }
        hVar.f284187h = iAa;
        mvvmView.setViewModel(hVar);
    }

    @Override // fq4.j
    public void o(FrameLayout containerView, int i16) {
        o.g(containerView, "containerView");
        n nVarAa = ((t) ((r) n0.c(r.class))).aa();
        Context context = containerView.getContext();
        o.f(context, "getContext(...)");
        MvvmView mvvmViewF = ((xz4.a) nVarAa).f(context);
        mvvmViewF.setId(R.id.tsl);
        containerView.addView(mvvmViewF, -2, -2);
    }
}

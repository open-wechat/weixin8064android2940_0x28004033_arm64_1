package com.tencent.mm.ui.chatting.gallery;

import android.content.res.Resources;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class k5 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189068d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f189069e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189070f;

    public k5(ImageGalleryUI imageGalleryUI, com.tencent.mm.storage.i8 i8Var, ArrayList arrayList) {
        this.f189070f = imageGalleryUI;
        this.f189068d = i8Var;
        this.f189069e = arrayList;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) throws Resources.NotFoundException {
        int i16;
        g4Var.clear();
        if (nt0.s9.e(this.f189068d)) {
            return;
        }
        boolean zX = nt0.s9.x(this.f189068d);
        int i17 = R.color.f35342m;
        if (!zX && !nt0.s9.B(this.f189068d)) {
            g4Var.h(0, this.f189070f.getString(R.string.i29), R.raw.icons_filled_share, this.f189070f.getResources().getColor(R.color.f35342m));
            this.f189069e.add(1);
            if (this.f189068d.P2() && com.tencent.mm.pluginsdk.ui.tools.z8.l()) {
                g4Var.h(10, this.f189070f.getString(R.string.hra), R.raw.bottomsheet_icon_moment, 0);
            }
        }
        oq4.l.g("favorite");
        if (!nt0.s9.z(this.f189068d)) {
            if (n0.O(this.f189068d)) {
                aw0.t2 t2VarG = aw0.b3.g(this.f189068d.I0());
                if (t2VarG != null && ((i16 = t2VarG.f9972i) == 199 || i16 == 199 || aw0.b3.x(t2VarG))) {
                    g4Var.h(2, this.f189070f.getString(R.string.hjg), R.raw.bottomsheet_icon_fav, 0);
                    this.f189069e.add(2);
                }
            } else {
                g4Var.h(2, this.f189070f.getString(R.string.hjg), R.raw.bottomsheet_icon_fav, 0);
                this.f189069e.add(2);
            }
        }
        ((mh4.t0) bv4.n0.c(mh4.t0.class)).getClass();
        if (n0.M(this.f189068d) || n0.L(this.f189068d)) {
            ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
            if (!mh4.l2.l() && this.f189068d != null) {
                ImageGalleryUI imageGalleryUI = this.f189070f;
                int i18 = ImageGalleryUI.f188615m4;
                boolean z16 = TextUtils.isEmpty(imageGalleryUI.z7()) && ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).ma(1, 2);
                if (z16) {
                    String strGa = ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).ga(1, 2);
                    int iFa = ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).fa(1, 2);
                    sb0.e eVar = (sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class));
                    eVar.getClass();
                    Resources resources = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources();
                    int iFa2 = eVar.fa(1, 2);
                    if (iFa2 != R.raw.icons_filled_image_recognize_logo) {
                        i17 = iFa2 == R.raw.icons_filled_search_logo ? R.color.f35373ac : R.color.f35393an;
                    }
                    g4Var.h(14, strGa, iFa, resources.getColor(i17));
                } else {
                    g4Var.h(11, this.f189070f.getString(R.string.f46845b44), R.raw.icons_filled_search_logo, this.f189070f.getResources().getColor(R.color.f35373ac));
                }
                this.f189069e.add(3);
                ((rd5.t0) rd5.t0.f344539d).g(new j5(this, z16));
            }
        }
        if ((!n0.M(this.f189068d) || this.f189070f.Z2) && ((!n0.O(this.f189068d) || this.f189070f.f188618a3) && (!n0.L(this.f189068d) || this.f189070f.f188618a3))) {
            return;
        }
        ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
        exDeviceHaveBindNetworkDeviceEvent.f51489g.f212577a = this.f189068d.getMsgId();
        exDeviceHaveBindNetworkDeviceEvent.f51489g.f212578b = this.f189068d.V0();
        exDeviceHaveBindNetworkDeviceEvent.e();
        if (exDeviceHaveBindNetworkDeviceEvent.f51490h.f212685a) {
            g4Var.h(4, this.f189070f.getString(R.string.b4w), R.raw.bottomsheet_icon_other_mode, 0);
        }
    }
}

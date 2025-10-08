package v32;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.xe;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.FinderVideoBanner;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import jm2.m1;
import sf2.f1;
import wq4.al2;
import xm2.o9;

/* loaded from: classes2.dex */
public final class l extends u42.c implements v42.e {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public View M3() {
        s0 s0Var = this.f369882d.f369890i;
        if (s0Var != null) {
            return s0Var.n(R.id.efr);
        }
        return null;
    }

    public o9 N3() {
        s0 s0Var = this.f369882d.f369890i;
        View viewN = s0Var != null ? s0Var.n(R.id.fs3) : null;
        FinderVideoBanner finderVideoBanner = viewN instanceof FinderVideoBanner ? (FinderVideoBanner) viewN : null;
        FinderVideoLayout mediaView = finderVideoBanner != null ? finderVideoBanner.getMediaView() : null;
        if (mediaView != null) {
            return mediaView.getVideoView();
        }
        return null;
    }

    public boolean O3(FinderObject feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
        r rVar = this.f369882d.f369891m;
        if ((rVar instanceof xe ? (xe) rVar : null) != null) {
            return ((Boolean) m1.f281151h.k(feed).f319907d).booleanValue();
        }
        return false;
    }

    public View P3() {
        s0 s0Var = this.f369882d.f369890i;
        if (s0Var != null) {
            return s0Var.n(R.id.a_x);
        }
        return null;
    }

    public al2 Q3() {
        Context context;
        s0 s0Var = this.f369882d.f369890i;
        if (s0Var == null || (context = s0Var.f20431e) == null) {
            return null;
        }
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if (jzVar != null) {
            return jzVar.J3();
        }
        return null;
    }

    public View R3() {
        s0 s0Var = this.f369882d.f369890i;
        if (s0Var != null) {
            return s0Var.n(R.id.m44);
        }
        return null;
    }

    public View S3() {
        s0 s0Var = this.f369882d.f369890i;
        if (s0Var != null) {
            return s0Var.n(R.id.msw);
        }
        return null;
    }

    public void T3(String clickShareType, s0 holder, f1 item, View it, int i16) {
        kotlin.jvm.internal.o.g(clickShareType, "clickShareType");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(it, "it");
        r rVar = this.f369882d.f369891m;
        xe xeVar = rVar instanceof xe ? (xe) rVar : null;
        if (xeVar != null) {
            String str = xe.f99248x0;
            xe.f99248x0 = clickShareType;
            xeVar.h0(holder, item, it, i16);
        }
    }
}

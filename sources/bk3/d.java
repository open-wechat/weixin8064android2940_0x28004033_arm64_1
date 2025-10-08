package bk3;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.List;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import ph5.p0;
import pp2.f5;

/* loaded from: classes12.dex */
public abstract class d extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final di5.p f16828e;

    /* renamed from: f, reason: collision with root package name */
    public final pj3.b f16829f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f16830g;

    /* renamed from: h, reason: collision with root package name */
    public final String f16831h = "MicroMsg.AbsMusicPickerListItemConvert";

    public d(di5.p pVar, pj3.b bVar, boolean z16) {
        this.f16828e = pVar;
        this.f16829f = bVar;
        this.f16830g = z16;
    }

    public static void n(d dVar, View view, u musicState, List list, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: makeItemContentDescription");
        }
        if ((i16 & 4) != 0) {
            list = p0.f327427d;
        }
        dVar.getClass();
        kotlin.jvm.internal.o.g(musicState, "musicState");
        if (view != null) {
            view.setContentDescription((kotlin.jvm.internal.o.b(musicState, x.f16861a) ? is4.a.r(a3.f181960a, R.string.g6m) : "") + x8.c1(list, ","));
        }
    }

    @Override // c75.r
    public int e() {
        return R.layout.dbs;
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0151  */
    @Override // c75.r
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r21, bk3.g r22, int r23, int r24, boolean r25, java.util.List r26) {
        /*
            Method dump skipped, instructions count: 567
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: bk3.d.h(c75.s0, bk3.g, int, int, boolean, java.util.List):void");
    }

    public void p(TextView textView, ArrayList singers) {
        kotlin.jvm.internal.o.g(textView, "textView");
        kotlin.jvm.internal.o.g(singers, "singers");
        textView.setText(x8.c1(singers, ","));
    }

    public void q(TextView textView, boolean z16) {
        kotlin.jvm.internal.o.g(textView, "textView");
        textView.setTextColor(is4.a.d(a3.f181960a, R.color.FG_1));
    }

    public void r(TextView textView, boolean z16) {
        kotlin.jvm.internal.o.g(textView, "textView");
        textView.setTextColor(is4.a.d(a3.f181960a, R.color.FG_1));
    }

    public final void s(String str, ImageView imageView) {
        kotlin.jvm.internal.o.g(imageView, "imageView");
        if (x8.K0(str)) {
            imageView.setImageDrawable(is4.a.i(a3.f181960a, R.drawable.cld));
            return;
        }
        p1 p1Var = p1.f319052a;
        fj0.d dVarE = p1Var.e();
        ((f5) n0.c(f5.class)).getClass();
        dVarE.c(new z3(str, f40.f119622f), imageView, p1Var.h(o1.f319035q));
    }

    public final void t(int i16, View backgroundView, MMPAGView pagView, u musicState) {
        kotlin.jvm.internal.o.g(backgroundView, "backgroundView");
        kotlin.jvm.internal.o.g(pagView, "pagView");
        kotlin.jvm.internal.o.g(musicState, "musicState");
        m2.j(this.f16831h, "setPagViewState listenId:" + i16 + " state:" + musicState, null);
        if (kotlin.jvm.internal.o.b(musicState, v.f16859a) ? true : kotlin.jvm.internal.o.b(musicState, w.f16860a) ? true : musicState instanceof t) {
            if (pagView.f()) {
                pagView.n();
            }
            if (pagView.getVisibility() == 0) {
                pagView.setVisibility(8);
            }
            backgroundView.setBackground(backgroundView.getContext().getResources().getDrawable(R.color.a9e));
            return;
        }
        if (kotlin.jvm.internal.o.b(musicState, x.f16861a)) {
            if (!pagView.f()) {
                pagView.g();
            }
            if (pagView.getVisibility() == 8) {
                pagView.setVisibility(0);
            }
            backgroundView.setBackground(backgroundView.getContext().getResources().getDrawable(R.color.UN_BW_0_Alpha_0_5));
        }
    }

    public void u(TextView textView, String str) {
        kotlin.jvm.internal.o.g(textView, "textView");
        textView.setText(str);
    }

    public void v(TextView textView, boolean z16) {
        kotlin.jvm.internal.o.g(textView, "textView");
        textView.setTextColor(is4.a.d(a3.f181960a, R.color.FG_0));
    }
}

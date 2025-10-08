package w02;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.fa;
import com.tencent.mm.plugin.fav.ui.r2;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.ui.gk;
import pp2.f5;
import pp2.w7;
import vz1.d2;
import wq4.sm2;
import wq4.tl0;
import wq4.um2;
import wq4.vl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public final class q extends c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(fa imageServer) {
        super(imageServer);
        kotlin.jvm.internal.o.g(imageServer, "imageServer");
        is4.a.h(imageServer.f95260a, R.dimen.f36585eu);
    }

    @Override // w02.c
    public Integer c(zk0 zk0Var) {
        return Integer.valueOf(R.raw.icons_outlined_finder_icon);
    }

    @Override // w02.c
    public View d(View view, ViewGroup viewGroup, d2 d2Var) throws Resources.NotFoundException {
        p pVar;
        View viewInflate;
        um2 um2Var;
        Context context = viewGroup != null ? viewGroup.getContext() : null;
        if (view == null) {
            pVar = new p(this);
            viewInflate = View.inflate(context, R.layout.abe, null);
            a(viewInflate, pVar, d2Var);
            View viewFindViewById = viewInflate.findViewById(R.id.dvj);
            kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            pVar.f388211m = (ImageView) viewFindViewById;
            View viewFindViewById2 = viewInflate.findViewById(R.id.dvr);
            kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            pVar.f388209k = (TextView) viewFindViewById2;
            View viewFindViewById3 = viewInflate.findViewById(R.id.dvk);
            kotlin.jvm.internal.o.e(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
            pVar.f388210l = (TextView) viewFindViewById3;
            View viewFindViewById4 = viewInflate.findViewById(R.id.f41090ei5);
            kotlin.jvm.internal.o.e(viewFindViewById4, "null cannot be cast to non-null type android.widget.ImageView");
            pVar.f388212n = (ImageView) viewFindViewById4;
            View viewFindViewById5 = viewInflate.findViewById(R.id.dvq);
            kotlin.jvm.internal.o.e(viewFindViewById5, "null cannot be cast to non-null type android.widget.ImageView");
            pVar.f388213o = (ImageView) viewFindViewById5;
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.fav.ui.listitem.FavFinderListItem.FavFinderHolder");
            pVar = (p) tag;
            viewInflate = view;
        }
        f(pVar, d2Var);
        c.j(pVar.f388211m, d2Var);
        TextView textView = pVar.f388209k;
        if (textView != null) {
            textView.setText("");
        }
        TextView textView2 = pVar.f388210l;
        if (textView2 != null) {
            textView2.setText("");
        }
        tl0 tl0Var = d2Var.field_favProto;
        if (tl0Var != null && (um2Var = tl0Var.M) != null) {
            String string = um2Var.getString(15);
            boolean z16 = true;
            String string2 = string == null || string.length() == 0 ? um2Var.getString(2) : um2Var.getString(15);
            TextView textView3 = pVar.f388167c;
            if (textView3 != null) {
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                kotlin.jvm.internal.o.d(context);
                ((w90.e) xVar).getClass();
                textView3.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string2));
            }
            if (um2Var.getInteger(5) != 1) {
                String string3 = um2Var.getString(4);
                if (string3 != null && string3.length() != 0) {
                    z16 = false;
                }
                if (z16) {
                    TextView textView4 = pVar.f388210l;
                    if (textView4 != null) {
                        textView4.setText(context.getResources().getString(R.string.f47154cd3, string2));
                    }
                } else {
                    TextView textView5 = pVar.f388210l;
                    if (textView5 != null) {
                        x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
                        String string4 = um2Var.getString(4);
                        ((w90.e) xVar2).getClass();
                        textView5.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, string4));
                    }
                }
            }
            ImageView imageView = pVar.f388213o;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            int integer = um2Var.getInteger(5);
            if (integer == 2) {
                ImageView imageView2 = pVar.f388212n;
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                ImageView imageView3 = pVar.f388212n;
                if (imageView3 != null) {
                    imageView3.setImageDrawable(gk.e(context, R.raw.icons_filled_album, is4.a.d(context, R.color.f35393an)));
                }
            } else if (integer != 4) {
                ImageView imageView4 = pVar.f388212n;
                if (imageView4 != null) {
                    imageView4.setVisibility(8);
                }
            } else {
                ImageView imageView5 = pVar.f388213o;
                if (imageView5 != null) {
                    imageView5.setVisibility(0);
                }
            }
            if (um2Var.getList(7) != null && !um2Var.getList(7).isEmpty()) {
                sm2 sm2Var = (sm2) um2Var.getList(7).get(0);
                ((f5) bv4.n0.c(f5.class)).getClass();
                w7.c(b32.l.f11570a, sm2Var.getString(2), pVar.f388211m, null, 4, null);
            }
        }
        return viewInflate;
    }

    @Override // w02.c
    public void e(View view, vl0 vl0Var) {
        tl0 tl0Var;
        um2 um2Var;
        if (i9.SessionChannels.k(view != null ? view.getContext() : null, null)) {
            Object tag = view != null ? view.getTag() : null;
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.fav.ui.listitem.FavFinderListItem.FavFinderHolder");
            d2 d2Var = ((p) tag).f388165a;
            if (d2Var == null || (tl0Var = d2Var.field_favProto) == null || (um2Var = tl0Var.M) == null) {
                return;
            }
            r2 r2Var = r2.f95705a;
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            r2Var.a(context, um2Var);
        }
    }
}

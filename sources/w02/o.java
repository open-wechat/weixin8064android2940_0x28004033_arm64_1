package w02;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import b32.a1;
import b32.s1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fav.ui.fa;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.pa;
import dz0.w6;
import pp2.f5;
import pp2.w7;
import vz1.d2;
import wq4.om2;
import wq4.tl0;
import wq4.vl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public final class o extends c {

    /* renamed from: f, reason: collision with root package name */
    public final String f388207f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(fa imageServer) {
        super(imageServer);
        kotlin.jvm.internal.o.g(imageServer, "imageServer");
        this.f388207f = "FavFinderCollectionLiteItem";
    }

    @Override // w02.c
    public Integer c(zk0 zk0Var) {
        return Integer.valueOf(R.raw.icons_outlined_finder_icon);
    }

    @Override // w02.c
    public View d(View view, ViewGroup viewGroup, d2 d2Var) throws Resources.NotFoundException {
        View viewInflate;
        n nVar;
        tl0 tl0Var;
        om2 om2Var;
        s1 s1VarSa;
        Resources resources;
        FinderContact finderContact = null;
        Context context = viewGroup != null ? viewGroup.getContext() : null;
        if (view == null) {
            nVar = new n(this);
            viewInflate = View.inflate(context, R.layout.e1v, null);
            a(viewInflate, nVar, d2Var);
            View viewFindViewById = viewInflate.findViewById(R.id.dvj);
            kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
            nVar.f388204m = (ImageView) viewFindViewById;
            View viewFindViewById2 = viewInflate.findViewById(R.id.dvr);
            kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
            nVar.f388202k = (TextView) viewFindViewById2;
            View viewFindViewById3 = viewInflate.findViewById(R.id.dvk);
            kotlin.jvm.internal.o.e(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
            nVar.f388203l = (TextView) viewFindViewById3;
        } else {
            Object tag = view.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.fav.ui.listitem.FavFinderCollectionLiteItem.FavFinderCollectionHolder");
            n nVar2 = (n) tag;
            viewInflate = view;
            nVar = nVar2;
        }
        f(nVar, d2Var);
        c.j(nVar.f388204m, d2Var);
        TextView textView = nVar.f388202k;
        if (textView != null) {
            textView.setText("");
        }
        TextView textView2 = nVar.f388203l;
        if (textView2 != null) {
            textView2.setText("");
        }
        boolean z16 = true;
        if ((d2Var.field_type == 34) && (tl0Var = d2Var.field_favProto) != null && (om2Var = tl0Var.Q) != null) {
            m2.j(this.f388207f, "sourceId=" + d2Var.field_sourceId + ",finderCollectionItem=" + om2Var.toJSON(), null);
            String string = om2Var.getString(1);
            String string2 = string == null || string.length() == 0 ? om2Var.getString(2) : om2Var.getString(1);
            if (string2 != null && string2.length() != 0) {
                z16 = false;
            }
            if (z16) {
                TextView textView3 = nVar.f388202k;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
            } else {
                TextView textView4 = nVar.f388202k;
                if (textView4 != null) {
                    textView4.setText(string2);
                }
                TextView textView5 = nVar.f388202k;
                if (textView5 != null) {
                    textView5.setVisibility(0);
                }
            }
            if (om2Var.getInteger(4) > 0) {
                TextView textView6 = nVar.f388203l;
                if (textView6 != null) {
                    textView6.setText((context == null || (resources = context.getResources()) == null) ? null : resources.getString(R.string.nd7, Integer.valueOf(om2Var.getInteger(4))));
                }
                TextView textView7 = nVar.f388203l;
                if (textView7 != null) {
                    textView7.setTextColor(textView7.getResources().getColor(R.color.FG_2));
                    textView7.setTextSize(0, is4.a.f(context, R.dimen.f36443b3));
                }
                TextView textView8 = nVar.f388203l;
                if (textView8 != null) {
                    textView8.setVisibility(0);
                }
            } else {
                TextView textView9 = nVar.f388203l;
                if (textView9 != null) {
                    textView9.setVisibility(8);
                }
            }
            ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
            String string3 = om2Var.getString(8);
            if (string3 != null && (s1VarSa = ((dz0.d2) ((pa) bv4.n0.c(pa.class))).sa(string3)) != null) {
                finderContact = b32.d.i(s1VarSa);
            }
            if (finderContact == null) {
                finderContact = new FinderContact();
                finderContact.setNickname(om2Var.getString(9));
                finderContact.setHeadUrl(om2Var.getString(10));
                FinderAuthInfo finderAuthInfo = new FinderAuthInfo();
                finderAuthInfo.setAuthIconUrl(om2Var.getString(11));
                finderAuthInfo.setAuthIconType(om2Var.getInteger(12));
                finderContact.setAuthInfo(finderAuthInfo);
            }
            String nickname = finderContact.getNickname();
            TextView textView10 = nVar.f388167c;
            if (textView10 != null) {
                x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                if (context == null) {
                    context = a3.f181960a;
                }
                ((w90.e) xVar).getClass();
                textView10.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, nickname));
            }
            ((f5) bv4.n0.c(f5.class)).getClass();
            w7.c(b32.l.f11570a, om2Var.getString(3), nVar.f388204m, null, 4, null);
        }
        return viewInflate;
    }

    @Override // w02.c
    public void e(View view, vl0 vl0Var) {
        tl0 tl0Var;
        om2 om2Var;
        if (i9.SessionChannels.k(view != null ? view.getContext() : null, null)) {
            Object tag = view != null ? view.getTag() : null;
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.fav.ui.listitem.FavFinderCollectionLiteItem.FavFinderCollectionHolder");
            d2 d2Var = ((n) tag).f388165a;
            if (!(d2Var != null && d2Var.field_type == 34) || d2Var == null || (tl0Var = d2Var.field_favProto) == null || (om2Var = tl0Var.Q) == null) {
                return;
            }
            Context context = view.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            m2.j("MicroMsg.Fav.FavFinderLogic", "goFinderCollection topicId " + ah0.v.t(om2Var.getLong(0)) + '}', null);
            ((f5) bv4.n0.c(f5.class)).getClass();
            a1.f11528a.l(context, om2Var, 43);
        }
    }
}

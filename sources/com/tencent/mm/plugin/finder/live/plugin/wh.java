package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import java.util.ArrayList;
import java.util.Collections;
import wq4.al2;

/* loaded from: classes3.dex */
public final class wh extends i {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f108871p;

    /* renamed from: q, reason: collision with root package name */
    public pp2.xa f108872q;

    /* JADX WARN: Illegal instructions before constructor call */
    public wh(ViewGroup root, aj0.c statusMonitor, al2 al2Var, int i16, kotlin.jvm.internal.i iVar) {
        al2Var = (i16 & 4) != 0 ? null : al2Var;
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        super(root, statusMonitor, al2Var);
        this.f108871p = statusMonitor;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(status, "status");
        if (lh.f107329a[status.ordinal()] == 1) {
            if (!((zd2.d) S0().a(zd2.d.class)).f443676f) {
                b32.s1 s1VarB = b32.h.f11556a.b(U0().f422690d.f64545m);
                s1(s1VarB != null ? s1VarB.getAvatarUrl() : null, s1VarB != null ? s1VarB.G0() : "", s1VarB != null ? s1VarB.field_authInfo : null, ((zd2.v0) S0().a(zd2.v0.class)).K1, new vh(s1VarB, this));
            } else {
                String string = this.f3734d.getContext().getResources().getString(R.string.dfh, ((zd2.d) S0().a(zd2.d.class)).f443678h);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                s1(null, string, null, ((zd2.d) S0().a(zd2.d.class)).f443679i, new uh(this));
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    public final void s1(String str, String str2, FinderAuthInfo finderAuthInfo, int i16, di5.a aVar) {
        int iIntValue;
        sh shVar = new sh(this);
        boolean zV0 = v0();
        ViewGroup viewGroup = this.f3734d;
        if (zV0) {
            viewGroup.findViewById(R.id.i4f).getLayoutParams().width = viewGroup.getContext().getResources().getDimensionPixelSize(R.dimen.f37263y5);
        }
        ((ImageView) viewGroup.findViewById(R.id.i4d)).setImageDrawable(viewGroup.getContext().getResources().getDrawable(R.drawable.bhp));
        if (str == null || str.length() == 0) {
            View viewFindViewById = viewGroup.findViewById(R.id.i4d);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveFollowGuidePlugin", "showGuide", "(Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/protocal/protobuf/FinderAuthInfo;ILkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveFollowGuidePlugin", "showGuide", "(Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/protocal/protobuf/FinderAuthInfo;ILkotlin/jvm/functions/Function0;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        } else {
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarA = p1Var.a();
            oe2.w wVar = new oe2.w(str, null, 2, null);
            View viewFindViewById2 = viewGroup.findViewById(R.id.i4d);
            kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
            dVarA.c(wVar, (ImageView) viewFindViewById2, p1Var.h(oe2.o1.f319029h));
        }
        TextView textView = (TextView) viewGroup.findViewById(R.id.i4h);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = viewGroup.getContext();
        float textSize = ((TextView) viewGroup.findViewById(R.id.i4h)).getTextSize();
        ((w90.e) xVar).getClass();
        textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str2, textSize));
        ImageView imageView = (ImageView) viewGroup.findViewById(R.id.i4j);
        if (finderAuthInfo != null) {
            iIntValue = Integer.valueOf(finderAuthInfo.getAuthIconType() > 0 ? 0 : 8).intValue();
        } else {
            Integer num = 8;
            iIntValue = num.intValue();
        }
        imageView.setVisibility(iIntValue);
        if (imageView.getVisibility() == 0) {
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.g1.f11555a.b(imageView, finderAuthInfo, 0);
        }
        TextView textView2 = (TextView) viewGroup.findViewById(R.id.i4e);
        textView2.setText(viewGroup.getContext().getResources().getString(R.string.f47310cy4, com.tencent.mm.plugin.finder.assist.w2.o(i16, false)));
        textView2.setVisibility(i16 > 0 ? 0 : 8);
        ((TextView) viewGroup.findViewById(R.id.i4g)).setOnClickListener(new nh(aVar));
        viewGroup.findViewById(R.id.i4i).setOnClickListener(new oh(shVar));
        View viewFindViewById3 = viewGroup.findViewById(R.id.f40426bz2);
        viewFindViewById3.post(new ph(viewFindViewById3));
        viewFindViewById3.setOnClickListener(new qh(this));
        viewGroup.setOnClickListener(new rh(this));
        K0(0);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa.w4((pp2.qa) mVarC, yc2.r1.f434429g, null, null, null, null, null, false, 126, null);
        bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        pp2.qa.w4((pp2.qa) mVarC2, yc2.r1.f434431h, null, null, null, null, null, false, 126, null);
        bv4.m mVarC3 = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
        pp2.qa.w4((pp2.qa) mVarC3, yc2.r1.f434433i, null, null, null, null, null, false, 126, null);
    }
}

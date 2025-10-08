package wd2;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderLiveScrollSquareStatusEvent;
import com.tencent.mm.autogen.events.FinderLiveSquareStatusEvent;
import com.tencent.mm.plugin.finder.live.plugin.dl0;
import dl.ub;
import dl.xb;
import java.util.HashMap;
import pp2.qa;
import wq4.v22;

/* loaded from: classes3.dex */
public final class b extends dl0 {

    /* renamed from: e, reason: collision with root package name */
    public final String f390798e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(View root) {
        super(root);
        kotlin.jvm.internal.o.g(root, "root");
        this.f390798e = "FinderLiveEndSquareHolderPlugin";
    }

    public final sf2.s2 X() {
        Context context = this.f106398d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (context instanceof AppCompatActivity) {
            return ((u5) zVar.a((AppCompatActivity) context).a(u5.class)).f391123e;
        }
        throw new IllegalStateException("Check failed.".toString());
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.dl0
    public void a() {
        String strT = ah0.v.t(X().f355588m.getLong(0));
        com.tencent.mm.sdk.platformtools.m2.j(this.f390798e, "report enter square", null);
        HashMap map = new HashMap();
        map.put("liveid", strT);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.q1 q1Var = yc2.q1.M2;
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        String str = strC;
        yc2.m1 m1Var = yc2.m1.f434097d;
        qa.j5(qaVar, q1Var, map, str, "temp_30", null, null, false, 112, null);
        FinderLiveScrollSquareStatusEvent finderLiveScrollSquareStatusEvent = new FinderLiveScrollSquareStatusEvent();
        ub ubVar = finderLiveScrollSquareStatusEvent.f51636g;
        ubVar.f214231a = 6L;
        ubVar.f214232b = true;
        ubVar.f214233c = strT;
        finderLiveScrollSquareStatusEvent.e();
        FinderLiveSquareStatusEvent finderLiveSquareStatusEvent = new FinderLiveSquareStatusEvent();
        xb xbVar = finderLiveSquareStatusEvent.f51639g;
        xbVar.f214568a = 4L;
        xbVar.f214569b = 0;
        v22 v22Var = X().f355596u;
        xbVar.f214570c = v22Var != null ? v22Var.getByteString(2) : null;
        finderLiveSquareStatusEvent.e();
        this.f106398d.post(new a(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.dl0
    public void b(com.tencent.mm.plugin.finder.live.viewmodel.d3 data) {
        kotlin.jvm.internal.o.g(data, "data");
        View view = this.f106398d;
        ImageView imageView = (ImageView) view.findViewById(R.id.s76);
        view.findViewById(R.id.s7b);
        Bitmap bitmap = data.f110573c;
        if (bitmap != null) {
            imageView.setImageBitmap(bitmap);
        }
    }
}

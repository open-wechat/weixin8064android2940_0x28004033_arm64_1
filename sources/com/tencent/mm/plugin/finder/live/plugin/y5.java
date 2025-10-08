package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import wq4.db1;

/* loaded from: classes3.dex */
public final class y5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ b6 f109086d;

    /* renamed from: e */
    public final /* synthetic */ qd2.w f109087e;

    public y5(b6 b6Var, qd2.w wVar) {
        this.f109086d = b6Var;
        this.f109087e = wVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorInviteMicBubble$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b6 b6Var = this.f109086d;
        boolean zS3 = ((zd2.x0) b6Var.f106056e.a(zd2.x0.class)).S3();
        qd2.w wVar = this.f109087e;
        if (zS3) {
            db1 db1Var = wVar.f335644v;
            b6Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j(b6Var.f106060i, "requestAudioMic pos: " + db1Var.getInteger(1), null);
            md2.k4 k4Var = md2.k4.f304092a;
            tb2.e eVar = b6Var.f106056e;
            Context context = b6Var.f106055d;
            String string = context.getString(R.string.ec6);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = context.getString(R.string.ec4);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            if (k4Var.D(context, eVar, string, string2, new a6(b6Var, db1Var))) {
                b6Var.a();
            } else {
                b6Var.b(db1Var);
            }
        } else {
            db1 db1Var2 = wVar.f335644v;
            b6Var.getClass();
            aj0.b bVar = aj0.b.G3;
            Bundle bundle = new Bundle();
            bundle.putInt("PARAM_FINDER_LIVE_LINK_MIC_POSITION", db1Var2.getInteger(1));
            com.tencent.mm.protobuf.g byteString = db1Var2.getByteString(3);
            bundle.putByteArray("PARAM_FINDER_LIVE_LINK_MIC_BUFFER", byteString != null ? byteString.f181696a : null);
            bundle.putBoolean("PARAM_FINDER_LIVE_LINK_MIC_CAN_AUTO_LINK", true);
            bundle.putInt("PARAM_FINDER_LIVE_LINK_MIC_SOURCE", 4);
            b6Var.f106057f.statusChange(bVar, bundle);
            b6Var.a();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorInviteMicBubble$refreshView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

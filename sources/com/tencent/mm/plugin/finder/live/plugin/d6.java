package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.AssetManager;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.view.MMPAGView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class d6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n6 f106340d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f106341e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d6(n6 n6Var, boolean z16) {
        super(0);
        this.f106340d = n6Var;
        this.f106341e = z16;
    }

    @Override // di5.a
    public Object invoke() {
        n6 n6Var = this.f106340d;
        boolean z16 = this.f106341e;
        n6Var.C = z16;
        TextView textView = n6Var.f107520r;
        ImageView imageView = n6Var.f107519q;
        MMPAGView mMPAGView = n6Var.f107521s;
        if (z16) {
            imageView.setVisibility(4);
            textView.setVisibility(8);
            View view = n6Var.f107523u;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLikePlugin$changeApplaudMode$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorLikePlugin$changeApplaudMode$1", "invoke", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            mMPAGView.setVisibility(0);
            if (!mMPAGView.f()) {
                s65.k2 k2Var = s65.k2.f352543a;
                s65.i2[] i2VarArr = s65.i2.f352507d;
                mMPAGView.o(x52.nl.f420402a.a(s65.x5.f352712z));
                AssetManager assets = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getAssets();
                kotlin.jvm.internal.o.f(assets, "getAssets(...)");
                mMPAGView.k(assets, n6Var.f107528z);
                mMPAGView.setProgress(0.0d);
                mMPAGView.d();
                mMPAGView.setRepeatCount(0);
                mMPAGView.g();
            }
            ah0.v.T(10000L, new c6(n6Var));
        } else {
            imageView.setVisibility(0);
            textView.setVisibility(0);
            mMPAGView.setVisibility(8);
            mMPAGView.n();
            n6Var.B = System.currentTimeMillis();
        }
        return oh5.f0.f319900a;
    }
}

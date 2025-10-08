package jb2;

import android.content.res.AssetManager;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.MMPAGView;
import java.util.List;
import kotlin.jvm.internal.o;
import ld2.t;
import s65.i2;
import s65.k2;
import s65.x5;
import x52.nl;
import xd2.z;

/* loaded from: classes3.dex */
public final class c extends r {
    @Override // c75.r
    public int e() {
        return R.layout.aus;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        d item = (d) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.hiw);
        t tVar = t.f297797a;
        o.d(textView);
        z zVar = item.f279032d;
        String str = zVar.f422787d;
        if (str == null) {
            str = "";
        }
        textView.setText(tVar.f(textView, str, 6));
        if (!zVar.f422789f) {
            MMPAGView mMPAGView = (MMPAGView) holder.n(R.id.hjy);
            mMPAGView.setVisibility(4);
            mMPAGView.n();
            ((WeImageView) holder.n(R.id.hjx)).setVisibility(0);
            return;
        }
        MMPAGView mMPAGView2 = (MMPAGView) holder.n(R.id.hjy);
        if (!mMPAGView2.f()) {
            mMPAGView2.g();
        }
        mMPAGView2.setVisibility(0);
        ((WeImageView) holder.n(R.id.hjx)).setVisibility(8);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
        MMPAGView mMPAGView = (MMPAGView) holder.n(R.id.hjy);
        k2 k2Var = k2.f352543a;
        i2[] i2VarArr = i2.f352507d;
        mMPAGView.o(nl.f420402a.a(x5.f352706x));
        AssetManager assets = mMPAGView.getContext().getAssets();
        o.f(assets, "getAssets(...)");
        mMPAGView.k(assets, "finder_live_link_mic_wave.pag");
        mMPAGView.setRepeatCount(-1);
    }
}

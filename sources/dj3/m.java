package dj3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.ui.ad;
import di5.p;
import ii3.h1;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes12.dex */
public final class m extends c2 {

    /* renamed from: f */
    public String f211960f;

    /* renamed from: o */
    public p f211966o;

    /* renamed from: d */
    public final ArrayList f211958d = new ArrayList();

    /* renamed from: e */
    public int f211959e = -1;

    /* renamed from: g */
    public int f211961g = R.drawable.fn;

    /* renamed from: h */
    public int f211962h = R.raw.finder_bgm_gif_first_page;

    /* renamed from: i */
    public int f211963i = R.color.a75;

    /* renamed from: m */
    public int f211964m = R.color.a7b;

    /* renamed from: n */
    public int f211965n = R.color.a77;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f211958d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        AudioCacheInfo audioCacheInfoV = v(i16);
        if (audioCacheInfoV != null) {
            return audioCacheInfoV.f146503o;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        int i17;
        f holder = (f) h3Var;
        o.g(holder, "holder");
        AudioCacheInfo audioCacheInfoV = v(holder.getOldPosition());
        h1 h1Var = h1.f270361b;
        h1Var.f(audioCacheInfoV);
        AudioCacheInfo audioCacheInfoV2 = v(i16);
        o.d(audioCacheInfoV2);
        if (!audioCacheInfoV2.f146501m && ((i17 = audioCacheInfoV2.f146503o) == 1 || i17 == 3)) {
            Context context = holder.itemView.getContext();
            o.f(context, "getContext(...)");
            h1Var.b(context, audioCacheInfoV2, new l(audioCacheInfoV2));
        }
        holder.h(i16, audioCacheInfoV2);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        if (i16 == 2) {
            View viewInflate = ad.b(parent.getContext()).inflate(R.layout.cwt, parent, false);
            o.f(viewInflate, "inflate(...)");
            return new i(this, viewInflate);
        }
        if (i16 == 3) {
            View viewInflate2 = ad.b(parent.getContext()).inflate(R.layout.cwv, parent, false);
            o.f(viewInflate2, "inflate(...)");
            return new k(this, viewInflate2);
        }
        if (i16 == 4) {
            View viewInflate3 = ad.b(parent.getContext()).inflate(R.layout.cws, parent, false);
            o.f(viewInflate3, "inflate(...)");
            return new g(this, viewInflate3);
        }
        if (i16 == 5) {
            View viewInflate4 = ad.b(parent.getContext()).inflate(R.layout.cwu, parent, false);
            o.f(viewInflate4, "inflate(...)");
            return new j(this, viewInflate4);
        }
        View viewInflate5 = ad.b(parent.getContext()).inflate(R.layout.cwr, parent, false);
        o.f(viewInflate5, "inflate(...)");
        return new h(this, viewInflate5);
    }

    public final AudioCacheInfo v(int i16) {
        return (AudioCacheInfo) n0.Y(this.f211958d, i16);
    }

    public final void w(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        if (num != null && num.intValue() != 0) {
            this.f211961g = num.intValue();
        }
        if (num2 != null && num2.intValue() != 0) {
            this.f211962h = num2.intValue();
        }
        if (num3 != null && num3.intValue() != 0) {
            this.f211963i = num3.intValue();
        }
        if (num4 != null && num4.intValue() != 0) {
            this.f211964m = num4.intValue();
        }
        if (num5 == null || num5.intValue() == 0) {
            return;
        }
        this.f211965n = num5.intValue();
    }

    public final void x(Integer num) {
        if (num == null) {
            notifyItemChanged(this.f211959e);
            this.f211959e = -1;
            notifyItemChanged(-1);
        } else {
            notifyItemChanged(this.f211959e);
            int iIntValue = num.intValue();
            this.f211959e = iIntValue;
            notifyItemChanged(iIntValue);
        }
    }

    public final void y(List audios) {
        o.g(audios, "audios");
        ArrayList arrayList = this.f211958d;
        arrayList.clear();
        arrayList.addAll(audios);
        this.f211959e = -1;
        notifyDataSetChanged();
    }
}

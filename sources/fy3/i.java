package fy3;

import android.view.View;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAlbumThumbStateIconView;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.MMRoundCornerImageView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes4.dex */
public class i extends h {

    /* renamed from: l */
    public MMNeat7extView f234160l;

    /* renamed from: m */
    public MMRoundCornerImageView f234161m;

    /* renamed from: n */
    public WeImageView f234162n;

    /* renamed from: o */
    public TextView f234163o;

    /* renamed from: p */
    public TextView f234164p;

    /* renamed from: q */
    public View f234165q;

    /* renamed from: r */
    public SnsAlbumThumbStateIconView f234166r;

    /* renamed from: s */
    public WeImageView f234167s;

    /* renamed from: t */
    public View f234168t;

    /* renamed from: u */
    public final /* synthetic */ e f234169u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(e eVar) {
        super(eVar);
        this.f234169u = eVar;
    }

    @Override // fy3.h
    public void a() {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter$MusicMVViewHolder");
        super.a();
        this.f234160l.setVisibility(8);
        this.f234163o.setVisibility(8);
        this.f234164p.setVisibility(8);
        this.f234166r.setVisibility(8);
        this.f234167s.setVisibility(8);
        MMRoundCornerImageView mMRoundCornerImageView = this.f234161m;
        e eVar = this.f234169u;
        e.a(eVar, mMRoundCornerImageView, is4.a.f(eVar.f234102d, R.dimen.df));
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter$MusicMVViewHolder");
    }
}

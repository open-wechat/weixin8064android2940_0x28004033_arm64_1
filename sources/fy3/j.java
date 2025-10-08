package fy3;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.TagImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAlbumThumbStateIconView;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes4.dex */
public class j extends h {

    /* renamed from: l */
    public MMNeat7extView f234172l;

    /* renamed from: m */
    public TagImageView f234173m;

    /* renamed from: n */
    public TextView f234174n;

    /* renamed from: o */
    public ImageView f234175o;

    /* renamed from: p */
    public TextView f234176p;

    /* renamed from: q */
    public TextView f234177q;

    /* renamed from: r */
    public View f234178r;

    /* renamed from: s */
    public SnsAlbumThumbStateIconView f234179s;

    /* renamed from: t */
    public WeImageView f234180t;

    /* renamed from: u */
    public View f234181u;

    /* renamed from: v */
    public final /* synthetic */ e f234182v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(e eVar) {
        super(eVar);
        this.f234182v = eVar;
    }

    @Override // fy3.h
    public void a() {
        SnsMethodCalculate.markStartTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter$NormalViewHolder");
        super.a();
        this.f234172l.setVisibility(8);
        this.f234173m.setVisibility(8);
        TextView textView = this.f234174n;
        if (textView != null) {
            textView.setVisibility(8);
        }
        this.f234175o.setVisibility(8);
        this.f234176p.setVisibility(8);
        this.f234177q.setVisibility(8);
        this.f234179s.setVisibility(8);
        TagImageView tagImageView = this.f234173m;
        e eVar = this.f234182v;
        e.a(eVar, tagImageView, is4.a.f(eVar.f234102d, R.dimen.df));
        SnsMethodCalculate.markEndTimeMs(APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "com.tencent.mm.plugin.sns.ui.adapter.SnsSelfBaseAdapter$NormalViewHolder");
    }
}

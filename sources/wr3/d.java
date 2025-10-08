package wr3;

import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.plugin.sns.storage.ADXml;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.vs;
import com.tencent.mm.plugin.sns.ui.widget.SnsAvatarImageView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import mx3.t0;
import nt0.x7;
import qu3.c2;
import rt.z;
import vr3.r;
import wk5.i0;

/* loaded from: classes4.dex */
public final class d extends e {

    /* renamed from: b */
    public final vr3.n f416797b;

    /* renamed from: c */
    public final r f416798c;

    /* renamed from: d */
    public final vr3.p f416799d;

    public d(vr3.n mViewHolder, r mDataProvider, vr3.p mActionProvider) {
        kotlin.jvm.internal.o.g(mViewHolder, "mViewHolder");
        kotlin.jvm.internal.o.g(mDataProvider, "mDataProvider");
        kotlin.jvm.internal.o.g(mActionProvider, "mActionProvider");
        this.f416797b = mViewHolder;
        this.f416798c = mDataProvider;
        this.f416799d = mActionProvider;
    }

    @Override // wr3.e
    public String a() {
        SnsMethodCalculate.markStartTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.improve.base.elements.AvatarElement");
        SnsMethodCalculate.markEndTimeMs(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "com.tencent.mm.plugin.sns.ad.improve.base.elements.AvatarElement");
        return "AdItemElement.AvatarElement";
    }

    @Override // wr3.e
    public void b() {
        SnsMethodCalculate.markStartTimeMs("setupListener", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AvatarElement");
        vr3.n nVar = this.f416797b;
        nVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getAvatarImage", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        SnsAvatarImageView snsAvatarImageView = nVar.f385664b;
        SnsMethodCalculate.markEndTimeMs("getAvatarImage", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        if (snsAvatarImageView != null) {
            ur3.a aVar = (ur3.a) this.f416799d;
            aVar.getClass();
            SnsMethodCalculate.markStartTimeMs("getAvatarClickListener", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseActionProvider");
            com.tencent.mm.plugin.sns.ui.listener.i iVar = aVar.f375254a.f160248f;
            View.OnClickListener onClickListener = iVar != null ? iVar.f159804l : null;
            SnsMethodCalculate.markEndTimeMs("getAvatarClickListener", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseActionProvider");
            snsAvatarImageView.setOnClickListener(onClickListener);
        }
        SnsMethodCalculate.markEndTimeMs("setupListener", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AvatarElement");
    }

    @Override // wr3.e
    public void e() {
        SnsMethodCalculate.markStartTimeMs("updateOnAdChanged", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AvatarElement");
        vr3.n nVar = this.f416797b;
        nVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getAvatarImage", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        SnsAvatarImageView snsAvatarImageView = nVar.f385664b;
        SnsMethodCalculate.markEndTimeMs("getAvatarImage", "com.tencent.mm.plugin.sns.ad.improve.base.BaseAdItemHolder");
        if (snsAvatarImageView == null) {
            SnsMethodCalculate.markEndTimeMs("updateOnAdChanged", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AvatarElement");
            return;
        }
        ur3.b bVar = (ur3.b) this.f416798c;
        String strL = bVar.l();
        snsAvatarImageView.f196866i = bVar.c();
        snsAvatarImageView.setTag(strL);
        SnsMethodCalculate.markStartTimeMs("enableShowDebugLabel", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        boolean z16 = b04.a.f10579c;
        SnsMethodCalculate.markEndTimeMs("enableShowDebugLabel", "com.tencent.mm.plugin.sns.ui.item.improve.config.TimelineItemConfig");
        if (z16) {
            snsAvatarImageView.setBackgroundColor(is4.a.d(snsAvatarImageView.getContext(), R.color.a7));
        }
        ADXml aDXmlB = bVar.b();
        StringBuilder sb6 = new StringBuilder("updateOnAdChanged, userName=");
        sb6.append(strL);
        sb6.append(", localId=");
        sb6.append(bVar.c());
        sb6.append(", usePreferedInfo=");
        sb6.append(aDXmlB != null ? Boolean.valueOf(aDXmlB.usePreferedInfo) : null);
        m2.j("AdItemElement.AvatarElement", sb6.toString(), null);
        if (aDXmlB != null && aDXmlB.usePreferedInfo) {
            snsAvatarImageView.setImageResource(R.drawable.bhm);
            String str = aDXmlB.preferAvatar;
            if (str == null || str.length() == 0) {
                m2.e("AdItemElement.AvatarElement", "usePreferedInfo==true but preferAvatar==null", null);
            } else {
                m2.j("AdItemElement.AvatarElement", "use preferAvatar", null);
                String strL2 = t0.l("adId", aDXmlB.preferAvatar);
                snsAvatarImageView.setTag(R.id.nae, aDXmlB.preferAvatar);
                if (w6.k(strL2)) {
                    c2.c(snsAvatarImageView, strL2, 1);
                } else {
                    c2.a(snsAvatarImageView, aDXmlB.preferAvatar, 1);
                }
            }
        } else if (i0.l(strL, "@ad", false)) {
            snsAvatarImageView.setImageResource(R.drawable.bhm);
        } else {
            bVar.getClass();
            SnsMethodCalculate.markStartTimeMs("isNeedGetContact", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
            vs vsVar = bVar.f375256b;
            boolean z17 = vsVar != null ? vsVar.f160872z : false;
            SnsMethodCalculate.markEndTimeMs("isNeedGetContact", "com.tencent.mm.plugin.sns.ad.improve.adapter.list.BaseDataProvider");
            if (z17) {
                m2.j("AdItemElement.AvatarElement", "need getContact, username=".concat(strL), null);
                snsAvatarImageView.setImageResource(R.drawable.bhm);
                ((nt0.w6) x7.a()).a(strL, "", new c(this));
            } else {
                ((w) ((z) n0.c(z.class))).aa(snsAvatarImageView, strL);
            }
        }
        SnsMethodCalculate.markEndTimeMs("updateOnAdChanged", "com.tencent.mm.plugin.sns.ad.improve.base.elements.AvatarElement");
    }
}

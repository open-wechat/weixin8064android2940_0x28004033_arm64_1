package ry3;

import android.content.res.Configuration;
import android.view.View;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.f9;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;

/* loaded from: classes4.dex */
public abstract class v {

    /* renamed from: d */
    public TimeLineObject f350791d;

    /* renamed from: e */
    public SnsInfo f350792e;

    /* renamed from: f */
    public View f350793f;

    /* renamed from: g */
    public View f350794g;

    /* renamed from: h */
    public f9 f350795h;

    /* renamed from: i */
    public View f350796i;

    /* renamed from: m */
    public View f350797m;

    /* renamed from: n */
    public com.tencent.mm.plugin.sns.ui.listener.i f350798n;

    /* renamed from: o */
    public boolean f350799o = false;

    public abstract void d(View view, View view2);

    public void e(Configuration configuration) {
        SnsMethodCalculate.markStartTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.detail.item.BaseAdDetailItem");
        SnsMethodCalculate.markEndTimeMs("onConfigurationChanged", "com.tencent.mm.plugin.sns.ui.detail.item.BaseAdDetailItem");
    }

    public void g() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.detail.item.BaseAdDetailItem");
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.detail.item.BaseAdDetailItem");
    }

    public void h() {
        SnsMethodCalculate.markStartTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ui.detail.item.BaseAdDetailItem");
        SnsMethodCalculate.markEndTimeMs("onScrollIdle", "com.tencent.mm.plugin.sns.ui.detail.item.BaseAdDetailItem");
    }

    public void i() {
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.detail.item.BaseAdDetailItem");
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.detail.item.BaseAdDetailItem");
    }

    public abstract void j();

    public SnsInfo k(SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("resetSnsInfoLikeFlag", "com.tencent.mm.plugin.sns.ui.detail.item.BaseAdDetailItem");
        SnsMethodCalculate.markEndTimeMs("resetSnsInfoLikeFlag", "com.tencent.mm.plugin.sns.ui.detail.item.BaseAdDetailItem");
        return snsInfo;
    }
}

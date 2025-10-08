package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.widget.BaseAdapter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class k extends BaseAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final Context f159631d;

    /* renamed from: e, reason: collision with root package name */
    public final pw3.i f159632e;

    /* renamed from: f, reason: collision with root package name */
    public final String f159633f;

    /* renamed from: g, reason: collision with root package name */
    public int f159634g = 0;

    public k(Context context, pw3.i iVar) {
        this.f159632e = null;
        this.f159633f = null;
        this.f159631d = context;
        this.f159632e = iVar;
        this.f159633f = com.tencent.mm.sdk.platformtools.k2.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        SnsMethodCalculate.markStartTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.AdUnLikeReasonAdapter");
        int i16 = this.f159634g;
        pw3.i iVar = this.f159632e;
        if (i16 == 1) {
            int size = iVar.f331485a.f331473b.adUnlikeInfo.a().size();
            SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.AdUnLikeReasonAdapter");
            return size;
        }
        com.tencent.mm.plugin.sns.storage.l lVar = iVar.f331485a.f331472a.adFeedbackInfo;
        int size2 = (lVar != null ? ((LinkedList) lVar.f156313a).size() : 0) + 1;
        SnsMethodCalculate.markEndTimeMs("getCount", "com.tencent.mm.plugin.sns.ui.AdUnLikeReasonAdapter");
        return size2;
    }

    @Override // android.widget.Adapter
    public Object getItem(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.AdUnLikeReasonAdapter");
        Object obj = this.f159632e.f331485a.f331473b.adUnlikeInfo.a().get(i16);
        SnsMethodCalculate.markEndTimeMs("getItem", "com.tencent.mm.plugin.sns.ui.AdUnLikeReasonAdapter");
        return obj;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        SnsMethodCalculate.markStartTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.AdUnLikeReasonAdapter");
        long j16 = i16;
        SnsMethodCalculate.markEndTimeMs("getItemId", "com.tencent.mm.plugin.sns.ui.AdUnLikeReasonAdapter");
        return j16;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00d2  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r21, android.view.View r22, android.view.ViewGroup r23) {
        /*
            Method dump skipped, instructions count: 352
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.k.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}

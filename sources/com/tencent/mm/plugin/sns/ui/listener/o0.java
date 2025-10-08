package com.tencent.mm.plugin.sns.ui.listener;

import android.text.TextUtils;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class o0 extends h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159837d;

    public o0(i iVar) {
        this.f159837d = iVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public void a(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        SnsMethodCalculate.markStartTimeMs("onMMCreateContextMenu", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$37");
        if (view != null && (view.getTag() instanceof TimeLineObject)) {
            oq4.l.g("favorite");
            contextMenu.add(0, 25, 0, i.s(this.f159837d).getString(R.string.hjg));
        }
        SnsMethodCalculate.markEndTimeMs("onMMCreateContextMenu", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$37");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public boolean b(View view) {
        SnsMethodCalculate.markStartTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$37");
        if (view.getTag() == null || !(view.getTag() instanceof TimeLineObject)) {
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$37");
            return false;
        }
        TimeLineObject timeLineObject = (TimeLineObject) view.getTag();
        m2.j("MicroMsg.TimelineOnCreateContextMenuListener", "finderMediaMenuListener onbindOnSelectedView : %s", timeLineObject.Id);
        if (TextUtils.isEmpty(timeLineObject.Id)) {
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$37");
            return false;
        }
        SnsInfo snsInfoK1 = l4.ic().K1(timeLineObject.Id);
        if (snsInfoK1 != null) {
            this.f159837d.f159803k.c(view, snsInfoK1.getLocalid(), timeLineObject);
        }
        SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$37");
        return true;
    }
}

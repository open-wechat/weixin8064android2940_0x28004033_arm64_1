package com.tencent.mm.plugin.sns.ui.listener;

import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.f9;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.VideoSightView;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.storage.w6;
import wq4.q84;

/* loaded from: classes4.dex */
public class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q84 f159786d;

    /* renamed from: e */
    public final /* synthetic */ f9 f159787e;

    /* renamed from: f */
    public final /* synthetic */ SnsInfo f159788f;

    /* renamed from: g */
    public final /* synthetic */ TimeLineObject f159789g;

    /* renamed from: h */
    public final /* synthetic */ boolean f159790h;

    /* renamed from: i */
    public final /* synthetic */ i0 f159791i;

    public h0(i0 i0Var, q84 q84Var, f9 f9Var, SnsInfo snsInfo, TimeLineObject timeLineObject, boolean z16) {
        this.f159791i = i0Var;
        this.f159786d = q84Var;
        this.f159787e = f9Var;
        this.f159788f = snsInfo;
        this.f159789g = timeLineObject;
        this.f159790h = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        f9 f9Var;
        VideoSightView videoSightView;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$30$1");
        if (l4.Na().F(this.f159786d) && (videoSightView = (f9Var = this.f159787e).f158534e) != null) {
            videoSightView.c(null, false, 0);
            i1 i1VarNa = l4.Na();
            SnsInfo snsInfo = this.f159788f;
            q84 q84Var = this.f159786d;
            VideoSightView videoSightView2 = f9Var.f158534e;
            i0 i0Var = this.f159791i;
            int iHashCode = i.s(i0Var.f159820d).hashCode();
            int i16 = f9Var.f158532c;
            w6 w6VarC = w6.c();
            w6VarC.f183871b = this.f159789g.CreateTime;
            i1VarNa.l0(snsInfo, q84Var, videoSightView2, -1, iHashCode, i16, w6VarC, this.f159790h);
            f9Var.f158534e.start();
            f9Var.f158538i.setVisibility(0);
            f9Var.f158539j.setVisibility(8);
            f9Var.f158538i.setImageDrawable(is4.a.i(i.s(i0Var.f159820d), R.raw.shortvideo_play_btn));
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$30$1");
    }
}

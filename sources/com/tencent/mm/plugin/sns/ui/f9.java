package com.tencent.mm.plugin.sns.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView;
import com.tencent.mm.pluginsdk.ui.tools.VideoSightView;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.ui.widget.MMPinProgressBtn;

/* loaded from: classes4.dex */
public class f9 {

    /* renamed from: a */
    public TimeLineObject f158530a;

    /* renamed from: b */
    public String f158531b;

    /* renamed from: c */
    public int f158532c;

    /* renamed from: d */
    public View f158533d;

    /* renamed from: e */
    public VideoSightView f158534e;

    /* renamed from: f */
    public ImageView f158535f;

    /* renamed from: g */
    public SnsAdTimelineVideoView f158536g;

    /* renamed from: h */
    public View f158537h;

    /* renamed from: i */
    public ImageView f158538i;

    /* renamed from: j */
    public MMPinProgressBtn f158539j;

    /* renamed from: k */
    public TextView f158540k;

    /* renamed from: l */
    public TextView f158541l;

    /* renamed from: m */
    public ImageView f158542m;

    /* renamed from: n */
    public boolean f158543n = false;

    /* renamed from: o */
    public int f158544o = 2;

    /* renamed from: p */
    public qw f158545p;

    public void a(TimeLineObject timeLineObject, int i16, String str, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("bindObj", "com.tencent.mm.plugin.sns.ui.SightViewTag");
        this.f158530a = timeLineObject;
        this.f158532c = i16;
        this.f158531b = str;
        this.f158543n = z16;
        SnsMethodCalculate.markEndTimeMs("bindObj", "com.tencent.mm.plugin.sns.ui.SightViewTag");
    }
}

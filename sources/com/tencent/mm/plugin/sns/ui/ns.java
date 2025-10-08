package com.tencent.mm.plugin.sns.ui;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import wq4.q84;

/* loaded from: classes4.dex */
public class ns implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ LayoutInflater f160043d;

    /* renamed from: e */
    public final /* synthetic */ TimeLineObject f160044e;

    /* renamed from: f */
    public final /* synthetic */ SnsInfo f160045f;

    /* renamed from: g */
    public final /* synthetic */ long f160046g;

    /* renamed from: h */
    public final /* synthetic */ SnsTimeLineUI f160047h;

    public ns(SnsTimeLineUI snsTimeLineUI, LayoutInflater layoutInflater, TimeLineObject timeLineObject, SnsInfo snsInfo, long j16) {
        this.f160047h = snsTimeLineUI;
        this.f160043d = layoutInflater;
        this.f160044e = timeLineObject;
        this.f160045f = snsInfo;
        this.f160046g = j16;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        String string;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$74");
        SnsTimeLineUI snsTimeLineUI = this.f160047h;
        View viewInflate = this.f160043d.inflate(R.layout.cs3, (ViewGroup) SnsTimeLineUI.c7(snsTimeLineUI), false);
        SnsTimeLineUI.c7(snsTimeLineUI).addView(viewInflate);
        if (SnsTimeLineUI.c7(snsTimeLineUI).getChildCount() > 0) {
            SnsTimeLineUI.c7(snsTimeLineUI).setVisibility(0);
        }
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.n_s);
        TextView textView = (TextView) viewInflate.findViewById(R.id.n_t);
        if (textView == null) {
            SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$74");
            return;
        }
        TimeLineObject timeLineObject = this.f160044e;
        if (timeLineObject.ContentObj.f408750h.size() > 0) {
            q84 q84Var = (q84) timeLineObject.ContentObj.f408750h.get(0);
            com.tencent.mm.plugin.sns.model.i1 i1VarNa = com.tencent.mm.plugin.sns.model.l4.Na();
            int iHashCode = snsTimeLineUI.hashCode();
            com.tencent.mm.storage.w6 w6VarD = com.tencent.mm.storage.w6.d();
            w6VarD.f183871b = timeLineObject.CreateTime;
            i1VarNa.g0(q84Var, imageView, iHashCode, w6VarD);
        }
        if (SnsInfo.isPhotoType(timeLineObject.ContentObj.f408747e)) {
            textView.setText(R.string.jdg);
            string = snsTimeLineUI.getString(R.string.jdh);
        } else if (timeLineObject.ContentObj.f408747e == 15) {
            textView.setText(R.string.jes);
            string = snsTimeLineUI.getString(R.string.jet);
        } else {
            string = "";
        }
        viewInflate.setOnClickListener(new ms(this, string));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI$74");
    }
}

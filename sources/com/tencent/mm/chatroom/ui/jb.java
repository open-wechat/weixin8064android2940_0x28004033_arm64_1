package com.tencent.mm.chatroom.ui;

import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes9.dex */
public class jb implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f61324d;

    /* renamed from: e */
    public final /* synthetic */ mb f61325e;

    public jb(mb mbVar, String str) {
        this.f61325e = mbVar;
        this.f61324d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str;
        mb mbVar = this.f61325e;
        mbVar.notifyDataSetChanged();
        List list = mbVar.f61393h;
        if (list == null || list.size() != 0) {
            mbVar.f61396n.f61048e.setVisibility(0);
            mbVar.f61396n.f61056p.setVisibility(8);
            str = "1";
        } else {
            mbVar.f61396n.f61048e.setVisibility(8);
            SelectServiceNotifySenderUI selectServiceNotifySenderUI = mbVar.f61396n;
            TextView textView = selectServiceNotifySenderUI.f61056p;
            String string = selectServiceNotifySenderUI.getString(R.string.icq);
            String string2 = mbVar.f61396n.getString(R.string.icp);
            String str2 = this.f61324d;
            textView.setText(es2.q.e(string, string2, fs2.i.e(str2, str2, false, false)).f233078a);
            mbVar.f61396n.f61056p.setVisibility(0);
            str = "0";
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23903, 8, Long.valueOf(com.tencent.mm.sdk.platformtools.x8.i1()), str, 2, mbVar.f61396n.f61055o);
    }
}

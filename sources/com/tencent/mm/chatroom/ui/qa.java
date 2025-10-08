package com.tencent.mm.chatroom.ui;

import android.widget.ListAdapter;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class qa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f61491d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f61492e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SelectMemberUI f61493f;

    public qa(SelectMemberUI selectMemberUI, String str, int i16) {
        this.f61493f = selectMemberUI;
        this.f61491d = str;
        this.f61492e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f61491d;
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(str);
        SelectMemberUI selectMemberUI = this.f61493f;
        if (zK0) {
            selectMemberUI.f61031e.setAdapter((ListAdapter) selectMemberUI.f61037n);
            selectMemberUI.f61045v.setVisibility(8);
            return;
        }
        selectMemberUI.f61031e.setAdapter((ListAdapter) selectMemberUI.f61036m);
        if (this.f61492e > 0) {
            selectMemberUI.f61045v.setVisibility(8);
        } else {
            selectMemberUI.f61045v.setText(es2.q.e(selectMemberUI.getString(R.string.icq), selectMemberUI.getString(R.string.icp), fs2.i.e(str, str, false, false)).f233078a);
            selectMemberUI.f61045v.setVisibility(0);
        }
    }
}

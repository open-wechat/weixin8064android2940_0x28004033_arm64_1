package com.tencent.mm.plugin.record.ui;

import android.view.View;
import android.widget.ListView;

/* loaded from: classes4.dex */
public class j0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordMsgBaseUI f146200d;

    public j0(RecordMsgBaseUI recordMsgBaseUI) {
        this.f146200d = recordMsgBaseUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view;
        int iB;
        RecordMsgBaseUI recordMsgBaseUI = this.f146200d;
        ListView listView = recordMsgBaseUI.f146047n;
        View childAt = listView.getChildAt(listView.getLastVisiblePosition());
        if (childAt == null || (view = recordMsgBaseUI.f146052s) == null || view.getVisibility() != 0) {
            return;
        }
        int bottom = childAt.getBottom();
        int bottom2 = recordMsgBaseUI.f146047n.getBottom();
        int iB2 = is4.a.b(recordMsgBaseUI.getContext(), 64);
        int i16 = bottom2 - bottom;
        if (i16 <= 0 || (iB = i16 + is4.a.b(recordMsgBaseUI.getContext(), 15)) <= iB2) {
            return;
        }
        recordMsgBaseUI.f146052s.setPadding(0, iB, 0, 0);
    }
}

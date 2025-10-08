package com.tencent.mm.plugin.announcement;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class l implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ChatroomNoticeUI f70362d;

    public l(ChatroomNoticeUI chatroomNoticeUI) {
        this.f70362d = chatroomNoticeUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f70362d.finish();
    }
}

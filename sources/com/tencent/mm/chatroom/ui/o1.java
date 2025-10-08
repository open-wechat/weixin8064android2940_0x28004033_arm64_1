package com.tencent.mm.chatroom.ui;

import android.app.ProgressDialog;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class o1 implements ns4.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f61427a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DelChatroomMemberUI f61428b;

    public o1(DelChatroomMemberUI delChatroomMemberUI, String str) {
        this.f61428b = delChatroomMemberUI;
        this.f61427a = str;
    }

    @Override // ns4.c, ns4.b
    /* renamed from: b */
    public void a(int i16, int i17, String str, ns4.c cVar) {
        DelChatroomMemberUI delChatroomMemberUI = this.f61428b;
        ProgressDialog progressDialog = delChatroomMemberUI.f60812s;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        if (i16 == 0 && i17 == 0) {
            return;
        }
        if (i17 == -2024) {
            tl.a aVarB = tl.a.b(str);
            if (aVarB != null) {
                aVarB.c(delChatroomMemberUI, null, null);
                return;
            }
            tw4.e1.D(delChatroomMemberUI.getContext(), delChatroomMemberUI.getString(R.string.i4k), null, delChatroomMemberUI.getString(R.string.i4l), false, new m1(this));
        } else {
            tw4.e1.D(delChatroomMemberUI, delChatroomMemberUI.getString(R.string.i4u), null, delChatroomMemberUI.getString(R.string.f46478x1), false, new n1(this));
        }
        if (delChatroomMemberUI.f60808o == 1) {
            DelChatroomMemberUI.L6(delChatroomMemberUI, delChatroomMemberUI.f60813t, delChatroomMemberUI.f60809p, delChatroomMemberUI.f60805i, delChatroomMemberUI.f60802f.getCount(), 1, 3, this.f61427a);
        }
    }
}

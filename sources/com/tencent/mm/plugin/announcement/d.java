package com.tencent.mm.plugin.announcement;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.t1;
import java.util.regex.Pattern;
import r53.r3;
import tw4.e1;

/* loaded from: classes7.dex */
public class d implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70346a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChatroomNoticeUI f70347b;

    public d(ChatroomNoticeUI chatroomNoticeUI, int i16) {
        this.f70347b = chatroomNoticeUI;
        this.f70346a = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        ChatroomNoticeUI chatroomNoticeUI = this.f70347b;
        if (chatroomNoticeUI.Z) {
            chatroomNoticeUI.W = e1.P(chatroomNoticeUI.getContext(), chatroomNoticeUI.getString(R.string.f46545yv), chatroomNoticeUI.getString(R.string.i67), true, true, new c(this));
            chatroomNoticeUI.f91079h.d(chatroomNoticeUI);
            String strO = vp1.d.q().o();
            rj.j jVar = com.tencent.mm.plugin.component.editor.t1.f91212a;
            String strK = com.tencent.mm.plugin.component.editor.t1.k(Pattern.compile("<object[^>]*>", 2).matcher(strO).replaceAll("#WNNoteNode#<ThisisNoteNodeObj>#WNNoteNode#"));
            if (!x8.K0(strK) && strK.length() != 0) {
                strK = Pattern.compile("\\s*|\t|\r|\n").matcher(strK).replaceAll("");
            }
            if (x8.K0(strK)) {
                chatroomNoticeUI.T6("", "", true);
            } else {
                chatroomNoticeUI.F = new com.tencent.mm.plugin.component.editor.e1(chatroomNoticeUI);
                if (chatroomNoticeUI.B.size() <= 0) {
                    chatroomNoticeUI.F.run();
                    chatroomNoticeUI.F = null;
                }
            }
            r3 r3Var = (r3) n0.c(r3.class);
            String str2 = chatroomNoticeUI.L;
            int i16 = this.f70346a;
            ((hm.h0) r3Var).da(str2, 1, i16, 2);
            chatroomNoticeUI.j7(i16 != 6 ? 8 : 6);
        }
    }
}

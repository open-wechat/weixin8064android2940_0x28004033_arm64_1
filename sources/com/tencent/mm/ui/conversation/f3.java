package com.tencent.mm.ui.conversation;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.ui.nk;

/* loaded from: classes9.dex */
public class f3 implements Runnable {

    /* renamed from: d */
    public int f194778d = 0;

    /* renamed from: e */
    public final /* synthetic */ int f194779e;

    /* renamed from: f */
    public final /* synthetic */ ConversationListView f194780f;

    public f3(ConversationListView conversationListView, int i16) {
        this.f194780f = conversationListView;
        this.f194779e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        ConversationListView conversationListView = this.f194780f;
        View view = conversationListView.C;
        if (view == null) {
            return;
        }
        if (view.getTop() != 0) {
            conversationListView.E = conversationListView.C.getTop();
        }
        int i16 = conversationListView.E;
        int i17 = this.f194779e;
        if (i16 <= 0) {
            int i18 = this.f194778d;
            if (i18 <= 2) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "initActionBarView try again tryCount: %d", Integer.valueOf(i18));
                conversationListView.post(this);
            } else {
                int[] iArr = new int[2];
                conversationListView.C.getLocationOnScreen(iArr);
                int i19 = iArr[1];
                int[] iArr2 = new int[2];
                conversationListView.getLocationOnScreen(iArr2);
                int i26 = iArr2[1];
                ViewGroup.LayoutParams layoutParams = conversationListView.getLayoutParams();
                int i27 = layoutParams instanceof RelativeLayout.LayoutParams ? ((RelativeLayout.LayoutParams) layoutParams).topMargin : 0;
                String str = Build.MANUFACTURER;
                boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                if (str == null) {
                    str = "";
                }
                String lowerCase = str.toLowerCase();
                boolean z17 = lowerCase.contains("vivo") && Build.VERSION.SDK_INT == 28;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "initActionBarView actionBarTopOnScreen: %d, listTopOnScreen: %d, listTopMargin: %d, manufacturer: %s, isVivoAbove28: %b", Integer.valueOf(i19), Integer.valueOf(i26), Integer.valueOf(i27), lowerCase, Boolean.valueOf(z17));
                if (i26 - i27 == i19 && z17) {
                    conversationListView.E = 0;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ConversationListView", "initActionBarView set top to 0", null);
                    conversationListView.u(0, i17);
                    conversationListView.t(0, true);
                } else {
                    int iH = nk.h(conversationListView.getContext());
                    conversationListView.E = iH;
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ConversationListView", "initActionBarView get default status bar height: %d", Integer.valueOf(iH));
                    conversationListView.u(conversationListView.E, i17);
                    conversationListView.t(conversationListView.E, false);
                }
            }
        } else {
            conversationListView.u(i16, i17);
            conversationListView.t(conversationListView.E, false);
        }
        this.f194778d++;
    }
}

package com.tencent.mm.chatroom.ui;

import android.view.View;
import android.widget.AbsListView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class a1 implements AbsListView.OnScrollListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61083d;

    public a1(ChatroomInfoUI chatroomInfoUI) {
        this.f61083d = chatroomInfoUI;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i18));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/ChatroomInfoUI$9", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V", this, array);
        int i19 = i16 + i17;
        boolean z16 = ChatroomInfoUI.Y;
        ChatroomInfoUI chatroomInfoUI = this.f61083d;
        View viewFindViewById = chatroomInfoUI.getListView().findViewById(R.id.slj);
        if (viewFindViewById == null) {
            ContactListExpandPreference contactListExpandPreference = chatroomInfoUI.f60775t;
            if (contactListExpandPreference != null) {
                if (i19 <= ((xp4.t1) contactListExpandPreference.L).f426117d.size()) {
                    chatroomInfoUI.h7();
                } else {
                    chatroomInfoUI.c7();
                }
            }
        } else if (i19 > chatroomInfoUI.getListView().getPositionForView(viewFindViewById)) {
            int[] iArr = new int[2];
            viewFindViewById.getLocationOnScreen(iArr);
            if ((iArr[1] + viewFindViewById.getHeight()) - nk.h(chatroomInfoUI) <= is4.a.k(chatroomInfoUI)) {
                chatroomInfoUI.c7();
            } else {
                chatroomInfoUI.h7();
            }
        } else {
            chatroomInfoUI.c7();
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/ChatroomInfoUI$9", "android/widget/AbsListView$OnScrollListener", "onScroll", "(Landroid/widget/AbsListView;III)V");
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(absListView);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/ChatroomInfoUI$9", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V", this, array);
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/ChatroomInfoUI$9", "android/widget/AbsListView$OnScrollListener", "onScrollStateChanged", "(Landroid/widget/AbsListView;I)V");
    }
}

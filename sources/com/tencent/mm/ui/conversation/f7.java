package com.tencent.mm.ui.conversation;

import android.app.Activity;
import android.widget.TextView;

/* loaded from: classes7.dex */
public class f7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MainUI f194794d;

    public f7(MainUI mainUI) {
        this.f194794d = mainUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        MainUI mainUI = this.f194794d;
        q qVar = mainUI.f194441w;
        Activity context = mainUI.getContext();
        MainUI mainUI2 = this.f194794d;
        ConversationListView conversationListView = mainUI2.f194433o;
        TextView textView = mainUI2.f194438t;
        qVar.f195106s = false;
        qVar.f195102o = context;
        qVar.f195103p = conversationListView;
        qVar.f195104q = textView;
        ((rd5.t0) rd5.t0.f344539d).g(new l(qVar, context));
    }
}

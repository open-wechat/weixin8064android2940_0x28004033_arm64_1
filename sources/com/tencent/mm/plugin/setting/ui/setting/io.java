package com.tencent.mm.plugin.setting.ui.setting;

import com.tencent.mm.autogen.events.PostSnsTagMemberOptionEvent;
import com.tencent.mm.autogen.events.SnsPermissionNotifyEvent;
import dl.hw;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class io implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashSet f151677d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f151678e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ UnfamiliarContactDetailUI f151679f;

    public io(UnfamiliarContactDetailUI unfamiliarContactDetailUI, HashSet hashSet, int i16) {
        this.f151679f = unfamiliarContactDetailUI;
        this.f151677d = hashSet;
        this.f151678e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        UnfamiliarContactDetailUI unfamiliarContactDetailUI;
        LinkedList linkedList = new LinkedList();
        Iterator it = this.f151677d.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            unfamiliarContactDetailUI = this.f151679f;
            if (!zHasNext) {
                break;
            }
            xo xoVarV = unfamiliarContactDetailUI.f151358r.v(((Integer) it.next()).intValue());
            String strH1 = xoVarV.f152204c.h1();
            int i16 = this.f151678e;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UnfamiliarContactUI", "username:%s index:%s", strH1, Integer.valueOf(i16));
            if (i16 == 0) {
                SnsPermissionNotifyEvent snsPermissionNotifyEvent = new SnsPermissionNotifyEvent();
                hw hwVar = snsPermissionNotifyEvent.f52167g;
                hwVar.getClass();
                hwVar.f213091a = true;
                hwVar.f213092b = xoVarV.f152204c.h1();
                snsPermissionNotifyEvent.e();
                linkedList.add(xoVarV.f152204c.h1());
            } else if (i16 == 1) {
                com.tencent.mm.storage.d3 d3Var = xoVarV.f152204c;
                d3Var.setType(d3Var.getType() | 256);
                SnsPermissionNotifyEvent snsPermissionNotifyEvent2 = new SnsPermissionNotifyEvent();
                hw hwVar2 = snsPermissionNotifyEvent2.f52167g;
                hwVar2.getClass();
                hwVar2.f213091a = false;
                hwVar2.f213092b = xoVarV.f152204c.h1();
                snsPermissionNotifyEvent2.e();
                nt0.b2.o0(xoVarV.f152204c);
            }
        }
        if (linkedList.size() <= 0) {
            unfamiliarContactDetailUI.runOnUiThread(new ho(this));
            return;
        }
        PostSnsTagMemberOptionEvent postSnsTagMemberOptionEvent = new PostSnsTagMemberOptionEvent();
        dl.qo qoVar = postSnsTagMemberOptionEvent.f51969g;
        qoVar.f213939e = linkedList;
        qoVar.f213935a = 1;
        qoVar.f213936b = 5L;
        postSnsTagMemberOptionEvent.e();
    }
}

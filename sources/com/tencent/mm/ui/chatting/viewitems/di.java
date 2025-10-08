package com.tencent.mm.ui.chatting.viewitems;

import android.os.Bundle;
import android.view.View;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes7.dex */
public class di implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ rn0.q0 f190817d;

    /* renamed from: e */
    public final /* synthetic */ int f190818e;

    /* renamed from: f */
    public final /* synthetic */ long f190819f;

    /* renamed from: g */
    public final /* synthetic */ String f190820g;

    /* renamed from: h */
    public final /* synthetic */ long f190821h;

    /* renamed from: i */
    public final /* synthetic */ yh f190822i;

    public di(yh yhVar, rn0.q0 q0Var, int i16, long j16, String str, long j17) {
        this.f190822i = yhVar;
        this.f190817d = q0Var;
        this.f190818e = i16;
        this.f190819f = j16;
        this.f190820g = str;
        this.f190821h = j17;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Map mapW = rn0.q.w(this.f190817d.M);
        yh yhVar = this.f190822i;
        if (mapW != null) {
            String str = "";
            int i16 = this.f190818e;
            if (i16 != 0) {
                str = i16 + "";
            }
            if (((com.tencent.mm.plugin.finder.service.o4) ((pp2.ca) bv4.n0.c(pp2.ca.class))).aa(yhVar.f193126s.g(), ".msg.appmsg.mmreader.category.item" + str, mapW, ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(27, 2, 25, null))) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemBizFrom", "biz enter finder logic", null);
                ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        }
        int intExtra = yhVar.f193126s.f315264l.getIntExtra("KOpenArticleSceneFromScene", 10000);
        Bundle bundle = new Bundle();
        bundle.putInt("biz_video_scene", 0);
        bundle.putInt(com.tencent.mm.ui.l2.f195891a, intExtra);
        bundle.putInt("geta8key_scene", 7);
        bundle.putString("geta8key_username", yhVar.f193126s.v());
        al1.a.a(yhVar.f193126s.g(), this.f190819f, this.f190820g, this.f190821h, this.f190818e, bundle);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemBiz$ChattingItemBizFrom$14", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}

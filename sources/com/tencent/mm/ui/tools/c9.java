package com.tencent.mm.ui.tools;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class c9 implements tw4.o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f197069d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ShowImageUI f197070e;

    public c9(ShowImageUI showImageUI, ArrayList arrayList) {
        this.f197070e = showImageUI;
        this.f197069d = arrayList;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        ShowImageUI showImageUI = this.f197070e;
        g4Var.g(2, showImageUI.getString(R.string.i89), R.raw.icons_outlined_download);
        this.f197069d.add(4);
        ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
        long longExtra = showImageUI.getIntent().getLongExtra("key_message_id", -1L);
        dl.d6 d6Var = exDeviceHaveBindNetworkDeviceEvent.f51489g;
        d6Var.f212577a = longExtra;
        d6Var.f212578b = showImageUI.getIntent().getStringExtra("key_message_talker");
        exDeviceHaveBindNetworkDeviceEvent.e();
        if (exDeviceHaveBindNetworkDeviceEvent.f51490h.f212685a) {
            g4Var.g(4, showImageUI.getString(R.string.b3x), R.raw.icons_filled_open);
        }
    }
}

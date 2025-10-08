package com.tencent.mm.ui.chatting.gallery;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class x3 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImageGalleryUI f189520a;

    public x3(ImageGalleryUI imageGalleryUI) {
        this.f189520a = imageGalleryUI;
    }

    @Override // tq1.a
    public Map b(String str) {
        HashMap map = new HashMap();
        map.put("clk_play_status", Integer.valueOf(this.f189520a.p8() ? 2 : 1));
        return map;
    }
}

package com.tencent.mm.ui.chatting.adapter;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f186803d;

    public r(s sVar) {
        this.f186803d = sVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        s sVar = this.f186803d;
        try {
            if (!sVar.f186804d.f186810a.endsWith("hd")) {
                sVar.f186804d.f186810a = sVar.f186804d.f186810a + "hd";
            }
            RecyclerView recyclerView = sVar.f186806f.f186741e;
            if (recyclerView != null) {
                h3 h3VarO0 = recyclerView.o0(sVar.f186805e);
                if (h3VarO0 instanceof z) {
                    vu0.a.b().h(sVar.f186804d.f186810a, ((z) h3VarO0).f186819d, sVar.f186806f.f186744h);
                }
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.MediaHistoryGalleryAdapter", "load hd thumb image failed : " + th6.getMessage(), null);
        }
    }
}

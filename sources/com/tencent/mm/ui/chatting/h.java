package com.tencent.mm.ui.chatting;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class h extends androidx.recyclerview.widget.m2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppAttachNewDownloadUI f189576d;

    public h(AppAttachNewDownloadUI appAttachNewDownloadUI) {
        this.f189576d = appAttachNewDownloadUI;
    }

    @Override // androidx.recyclerview.widget.m2
    public void e(Rect rect, View view, RecyclerView recyclerView, androidx.recyclerview.widget.e3 e3Var) {
        rect.right = (int) this.f189576d.getResources().getDimension(R.dimen.f36550dv);
    }
}

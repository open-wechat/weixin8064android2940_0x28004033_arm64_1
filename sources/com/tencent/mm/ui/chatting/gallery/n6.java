package com.tencent.mm.ui.chatting.gallery;

import android.content.pm.PackageManager;
import android.content.res.Resources;
import java.io.IOException;

/* loaded from: classes3.dex */
public class n6 implements tw4.b8 {

    /* renamed from: a */
    public final /* synthetic */ o6 f189194a;

    public n6(o6 o6Var) {
        this.f189194a = o6Var;
    }

    @Override // tw4.b8
    public void a() throws Resources.NotFoundException, PackageManager.NameNotFoundException, IOException {
        o6 o6Var = this.f189194a;
        ImageGalleryUI imageGalleryUI = o6Var.f189219f;
        n0 n0Var = imageGalleryUI.f188641h;
        if (n0Var != null) {
            if (n0Var.f189155w.a(imageGalleryUI.A7()) != null) {
                return;
            }
        }
        ImageGalleryUI.S6(o6Var.f189219f);
    }
}

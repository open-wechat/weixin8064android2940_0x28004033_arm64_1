package ux;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes7.dex */
public final class c0 implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f376527a;

    public c0(t tVar) {
        this.f376527a = tVar;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        StringBuilder sb6 = new StringBuilder("loadImageInternal, load bitmap finish, url:");
        sb6.append(str);
        sb6.append(", status:");
        sb6.append(bVar != null ? Integer.valueOf(bVar.f439712a) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", sb6.toString(), null);
        Bitmap bitmap = bVar != null ? bVar.f439715d : null;
        if (str == null) {
            str = "";
        }
        ((b0) this.f376527a).a(bitmap, str);
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftMsgService", "loadImageInternal, start load:" + str, null);
    }
}

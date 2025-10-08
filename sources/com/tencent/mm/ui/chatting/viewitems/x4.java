package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class x4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f193012d;

    /* renamed from: e */
    public final /* synthetic */ String f193013e;

    /* renamed from: f */
    public final /* synthetic */ y4 f193014f;

    /* renamed from: g */
    public final /* synthetic */ boolean f193015g;

    /* renamed from: h */
    public final /* synthetic */ View f193016h;

    public x4(String str, String str2, y4 y4Var, boolean z16, View view) {
        this.f193012d = str;
        this.f193013e = str2;
        this.f193014f = y4Var;
        this.f193015g = z16;
        this.f193016h = view;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j(this.f193012d, "get background url: %s", this.f193013e);
        int height = this.f193014f.clickArea.getHeight();
        int width = this.f193014f.clickArea.getWidth();
        Bitmap bitmapE = vu0.a.b().e(this.f193013e);
        if (bitmapE != null) {
            this.f193016h.setBackground(new BitmapDrawable(com.tencent.mm.sdk.platformtools.a3.f181964e, com.tencent.mm.sdk.platformtools.x.n(com.tencent.mm.sdk.platformtools.x.f0(bitmapE, width, height, false), true ^ this.f193015g ? R.drawable.bgs : R.drawable.bzy)));
            return;
        }
        wu0.f fVar = new wu0.f();
        fVar.f417286g = py2.a.b();
        fVar.f417281b = true;
        fVar.f417280a = true;
        fVar.f417298s = false;
        fVar.f417289j = width;
        fVar.f417290k = height;
        wu0.g gVarA = fVar.a();
        this.f193016h.setTag(R.id.nvv, this.f193013e);
        vu0.a.b().k(this.f193013e, null, gVarA, null, new w4(this, height, width));
    }
}

package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.MotionEvent;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.tools.FileSelectorUI;
import com.tencent.mm.ui.og;
import java.util.HashMap;

/* loaded from: classes13.dex */
public final class kb implements com.tencent.xweb.o1 {

    /* renamed from: a */
    public final /* synthetic */ mb f189684a;

    public kb(mb mbVar) {
        this.f189684a = mbVar;
    }

    @Override // com.tencent.xweb.o1
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScreenProfileReadyUI", "xfile on user cancel finish", null);
    }

    @Override // com.tencent.xweb.o1
    public void b(String str, HashMap map) {
    }

    @Override // com.tencent.xweb.o1
    public void c() {
    }

    @Override // com.tencent.xweb.o1
    public void d(int i16, Bitmap thumbnail) {
        kotlin.jvm.internal.o.g(thumbnail, "thumbnail");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScreenProfileReadyUI", "xfile onThumbnailLoad " + i16, null);
    }

    @Override // com.tencent.xweb.o1
    public void e(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScreenProfileReadyUI", "xfile onPageCountUpdate " + i16, null);
        mb mbVar = this.f189684a;
        og profilePluginUi = mbVar.getProfilePluginUi();
        if (profilePluginUi != null) {
            profilePluginUi.f196294j = i16;
        }
        og profilePluginUi2 = mbVar.getProfilePluginUi();
        if (profilePluginUi2 != null) {
            profilePluginUi2.b();
        }
    }

    @Override // com.tencent.xweb.o1
    public void f(int i16, int i17, int i18) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ScreenProfileReadyUI", "xfile onPageChange " + i16 + " and pageWidth " + i17 + " and pageHeight " + i18, null);
        mb mbVar = this.f189684a;
        og profilePluginUi = mbVar.getProfilePluginUi();
        if (profilePluginUi != null) {
            profilePluginUi.f196292h = i16;
        }
        og profilePluginUi2 = mbVar.getProfilePluginUi();
        if (profilePluginUi2 != null) {
            profilePluginUi2.b();
        }
        if (mbVar.f189763m) {
            return;
        }
        mbVar.getClass();
        if (((float) i17) / ((float) i18) >= 1.3333334f) {
            com.tencent.mm.pluginsdk.ui.tools.o1 o1Var = FileSelectorUI.E;
            Context context = mbVar.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            if (o1Var.a(context) != 0) {
                Context context2 = mbVar.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                if (o1Var.a(context2) != 180) {
                    return;
                }
            }
            mbVar.f189763m = true;
            og ogVar = mbVar.f189762i;
            if (ogVar != null) {
                int i19 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
                Context context3 = ogVar.f196285a;
                com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context3);
                b4Var.f198353c = context3.getResources().getString(R.string.h2r);
                b4Var.b(R.drawable.bdu);
                ogVar.f196295k = b4Var.c();
            }
        }
    }

    @Override // com.tencent.xweb.o1
    public void g(int i16, float f16, int i17, int i18, int i19, int i26) {
    }

    @Override // com.tencent.xweb.o1
    public void h(MotionEvent motionEvent) {
    }

    @Override // com.tencent.xweb.o1
    public void i() {
    }

    @Override // com.tencent.xweb.o1
    public void onDoubleTap(MotionEvent motionEvent) {
    }
}

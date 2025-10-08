package aw2;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.autogen.events.GameMsgDownloadImgEvent;
import com.tencent.mm.plugin.report.service.g0;
import dl.te;

/* loaded from: classes9.dex */
public class i implements xu0.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ float f10107a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ GameMsgDownloadImgEvent f10108b;

    public i(float f16, GameMsgDownloadImgEvent gameMsgDownloadImgEvent) {
        this.f10107a = f16;
        this.f10108b = gameMsgDownloadImgEvent;
    }

    @Override // xu0.h
    public void a(String str, View view, yu0.b bVar) {
        GameMsgDownloadImgEvent gameMsgDownloadImgEvent = this.f10108b;
        te teVar = gameMsgDownloadImgEvent.f51712g;
        teVar.f214156a = 2;
        teVar.f214157b = str;
        gameMsgDownloadImgEvent.e();
        if (bVar == null) {
            return;
        }
        int i16 = bVar.f439713b;
        if (bVar.f439712a != 0 || bVar.f439715d == null) {
            if (i16 == 2) {
                g0.INSTANCE.idkeyStat(858L, 14L, 1L, false);
            }
        } else if (i16 == 2) {
            g0.INSTANCE.idkeyStat(858L, 13L, 1L, false);
        }
    }

    @Override // xu0.h
    public Bitmap b(String str, View view, yu0.b bVar) {
        Bitmap bitmap = bVar.f439715d;
        if (bitmap == null || bitmap.isRecycled()) {
            return null;
        }
        float f16 = this.f10107a;
        if (f16 <= 0.0f) {
            return null;
        }
        Bitmap bitmapO0 = com.tencent.mm.sdk.platformtools.x.o0(bVar.f439715d, true, r1.getWidth() * f16);
        if (bitmapO0 != null) {
            return bitmapO0;
        }
        return null;
    }

    @Override // xu0.h
    public void c(String str, View view) {
    }
}

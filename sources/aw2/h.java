package aw2;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.autogen.events.GameMsgDownloadImgEvent;
import dl.te;

/* loaded from: classes9.dex */
public class h implements xu0.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GameMsgDownloadImgEvent f10106a;

    public h(GameMsgDownloadImgEvent gameMsgDownloadImgEvent) {
        this.f10106a = gameMsgDownloadImgEvent;
    }

    @Override // xu0.k
    public void a(String str, View view, Bitmap bitmap, Object... objArr) {
        GameMsgDownloadImgEvent gameMsgDownloadImgEvent = this.f10106a;
        te teVar = gameMsgDownloadImgEvent.f51712g;
        teVar.f214156a = 2;
        teVar.f214157b = str;
        gameMsgDownloadImgEvent.e();
    }
}

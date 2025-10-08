package b45;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.chatting.ChattingUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f12195d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f12196e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f12197f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f12198g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f12199h;

    public m0(com.tencent.mm.ui.widget.dialog.r3 r3Var, AppCompatActivity appCompatActivity, boolean z16, String str, int i16) {
        this.f12195d = r3Var;
        this.f12196e = appCompatActivity;
        this.f12197f = z16;
        this.f12198g = str;
        this.f12199h = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f12195d.dismiss();
        AppCompatActivity appCompatActivity = this.f12196e;
        appCompatActivity.finish();
        if (this.f12197f) {
            Intent intent = new Intent(appCompatActivity, (Class<?>) ChattingUI.class);
            intent.addFlags(67108864);
            intent.putExtra("Chat_User", this.f12198g);
            intent.putExtra("scene_from", this.f12199h);
            AppCompatActivity appCompatActivity2 = this.f12196e;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(appCompatActivity2, arrayList.toArray(), "com/tencent/mm/ui/transmit/ImgRetransmitLogic$Companion$processImageShareFromSystemGallery$1$2", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            appCompatActivity2.startActivity((Intent) arrayList.get(0));
            ie0.a.f(appCompatActivity2, "com/tencent/mm/ui/transmit/ImgRetransmitLogic$Companion$processImageShareFromSystemGallery$1$2", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
    }
}

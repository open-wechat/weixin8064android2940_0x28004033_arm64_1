package qt2;

import android.content.Intent;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;

/* loaded from: classes10.dex */
public class t3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f340041d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f340042e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f340043f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f340044g;

    public t3(ImagePreviewUI imagePreviewUI, Intent intent, boolean z16, boolean z17) {
        this.f340044g = imagePreviewUI;
        this.f340041d = intent;
        this.f340042e = z16;
        this.f340043f = z17;
    }

    @Override // java.lang.Runnable
    public void run() throws ClassNotFoundException {
        int i16 = ImagePreviewUI.S1;
        this.f340044g.M6(this.f340041d, this.f340042e, this.f340043f);
    }

    public String toString() {
        return super.toString() + "|addTextOptionMenu";
    }
}

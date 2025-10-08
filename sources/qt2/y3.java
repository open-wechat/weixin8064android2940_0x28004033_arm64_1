package qt2;

import android.content.Intent;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;

/* loaded from: classes10.dex */
public class y3 implements ft2.n0 {

    /* renamed from: a */
    public final /* synthetic */ Intent f340098a;

    /* renamed from: b */
    public final /* synthetic */ String f340099b;

    /* renamed from: c */
    public final /* synthetic */ ImagePreviewUI f340100c;

    public y3(ImagePreviewUI imagePreviewUI, Intent intent, String str) {
        this.f340100c = imagePreviewUI;
        this.f340098a = intent;
        this.f340099b = str;
    }

    @Override // ft2.n0
    public String a() {
        return st2.a0.d(this.f340099b, null, -1);
    }

    @Override // ft2.n0
    public void b(String str) {
        new com.tencent.mm.sdk.platformtools.q3(this.f340100c.getMainLooper()).post(new x3(this, str));
        ft2.p0.g().g(this);
    }

    public String toString() {
        return "fileKey:" + this.f340099b + " this: " + super.toString();
    }
}

package qt2;

import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class v3 implements ft2.n0 {

    /* renamed from: a */
    public final /* synthetic */ ArrayList f340064a;

    /* renamed from: b */
    public final /* synthetic */ String f340065b;

    /* renamed from: c */
    public final /* synthetic */ ImagePreviewUI f340066c;

    public v3(ImagePreviewUI imagePreviewUI, ArrayList arrayList, String str) {
        this.f340066c = imagePreviewUI;
        this.f340064a = arrayList;
        this.f340065b = str;
    }

    @Override // ft2.n0
    public String a() {
        return st2.a0.d(this.f340065b, null, -1);
    }

    @Override // ft2.n0
    public void b(String str) {
        ((rd5.t0) rd5.t0.f344539d).B(new u3(this, str));
        ft2.p0.g().g(this);
    }

    public String toString() {
        return "fileKey:" + this.f340065b + " this: " + super.toString();
    }
}

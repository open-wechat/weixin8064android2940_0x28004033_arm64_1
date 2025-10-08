package qt2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class w3 implements et2.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f340076a;

    public w3(ImagePreviewUI imagePreviewUI) {
        this.f340076a = imagePreviewUI;
    }

    @Override // et2.o
    public boolean a() {
        return false;
    }

    @Override // et2.o
    public void b(int i16) {
        this.f340076a.m7(i16);
    }

    @Override // et2.o
    public ArrayList c() {
        return this.f340076a.f130183o;
    }

    @Override // et2.o
    public boolean d() {
        return false;
    }

    @Override // et2.o
    public AppCompatActivity getActivity() {
        return this.f340076a;
    }
}
